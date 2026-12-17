"""Check release artifacts and optionally run the matching APKs on a dedicated test device."""
import argparse
from pathlib import Path
import subprocess
import tempfile
import time
import uuid
from zipfile import ZipFile

ROOT = Path(__file__).resolve().parent
APP = ROOT / 'app/build'
OUTPUTS = APP / 'outputs'


def check_artifacts(api):
    variant = f'api{api}Release'
    apk = OUTPUTS / f'apk/api{api}/release/app-api{api}-release.apk'
    bundle = OUTPUTS / f'bundle/{variant}/app-api{api}-release.aab'
    with ZipFile(apk) as archive, ZipFile(bundle) as aab:
        assert archive.read('classes.dex') == aab.read('base/dex/classes.dex'), variant
    rules = (OUTPUTS / f'mapping/{variant}/configuration.txt').read_text()
    mapping = (OUTPUTS / f'mapping/{variant}/mapping.txt').read_text()
    assert f'# min_api: {api}\n' in mapping
    for owner in ('dev.duck.model.BaseGreeting', 'dev.duck.sample.JavaGreeting', 'dev.duck.sample.KotlinGreeting'):
        assert f'-keepclassmembers,allowobfuscation class {owner} ' in rules, owner
    with ZipFile(ROOT / 'model/build/outputs/aar/model-release.aar') as aar:
        assert b'dev.duck.model.BaseGreeting' in aar.read('proguard.txt')
    report = (APP / f'intermediates/duckprotect/{variant}/classes.txt').read_text()
    for reason, name in [('coroutine', 'MainActivity$onCreate$1'), ('compose', 'MainActivityKt'),
                         ('generated', 'Message$$serializer'), ('process', 'KotlinGreeting'), ('process', 'JavaGreeting')]:
        assert f'{reason} dev/duck/sample/{name}.class' in report, name
    print(f'{variant} APK, AAB, mapping and consumer rules passed')
    return apk, bundle


def run_device(serial, api, release, bundle, bundletool):
    def adb(*args):
        return subprocess.check_output(['adb', '-s', serial, *args], text=True, timeout=120)

    def start(label):
        marker = uuid.uuid4().hex
        adb('shell', 'am', 'start', '-W', '-S', '-n', 'dev.duck.sample/.MainActivity', '--es', 'runId', marker)
        for _ in range(30):
            logs = adb('logcat', '-d', '-s', 'DuckSample:I', 'AndroidRuntime:E')
            if f'PASS {marker} ' in logs:
                print(f'{serial} minSdk {api} {label} passed')
                return
            time.sleep(0.5)
        raise RuntimeError(f'{serial} {label} failed\n{logs[-3000:]}')

    actual = int(adb('shell', 'getprop', 'ro.build.version.sdk').strip())
    if actual < api:
        raise ValueError(f'Device API {actual} is below minSdk {api}')
    debug = OUTPUTS / f'apk/api{api}/debug/app-api{api}-debug.apk'
    for apk in (debug, release):
        result = adb('install', '-r', str(apk))
        if 'Success' not in result:
            raise RuntimeError(result)
        start(apk.name)
    if bundletool:
        tool = ['java', '-jar', bundletool]
        with tempfile.TemporaryDirectory() as temp:
            apks = Path(temp) / 'sample.apks'
            subprocess.run(tool + ['validate', f'--bundle={bundle}'], check=True)
            subprocess.run(tool + ['build-apks', f'--bundle={bundle}', f'--output={apks}',
                                   '--connected-device', f'--device-id={serial}'], check=True)
            subprocess.run(tool + ['install-apks', f'--apks={apks}', f'--device-id={serial}'], check=True)
            start(bundle.name)


if __name__ == '__main__':
    parser = argparse.ArgumentParser()
    parser.add_argument('--api', type=int, choices=[21, 26, 34])
    parser.add_argument('--serial', help='adb serial of the test device')
    parser.add_argument('--bundletool', help='path to bundletool-all.jar')
    args = parser.parse_args()
    if args.bundletool and not args.serial:
        parser.error('--bundletool requires --serial')
    for sdk in ([args.api] if args.api else [21, 26, 34]):
        paths = check_artifacts(sdk)
        if args.serial:
            run_device(args.serial, sdk, *paths, args.bundletool)
