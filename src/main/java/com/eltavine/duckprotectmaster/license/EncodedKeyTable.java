package com.eltavine.duckprotectmaster.license;

public abstract class EncodedKeyTable extends EncodedClassNameSource {
    static {
        System.getProperty("java.vm.version", "unknown");
    }

    public String getEncodedKey(int ba) {
        switch (ba) {
            case 0:
                return "]R\u0010Q\u001eXTXV\u0018z\u0001\u000f\u0000UE^XETMZ\u0002\nWK|SZQ\u0001E\u000fUB\u0007\u001b\u000e\u0000X";
            case 1:
                return "XV@PJ]Y^V\u001c*WZQZMSV\u0015\u0005\u001b\t\u0002\bT\u001a|\u0004\f\\\u0005\u0010_\u0002\u0015PLU\u0000^";
            case 2:
                return "Y\u0000\u0013Y\u0019\u000eV\u000fR\u0018{\u0001\tW\u0001@S\u0002\u0017\u0005N]\u0004\b\u0005LyV]\u0001Q\u0015[UC\u0002\u001b\tRY";
            case 3:
                return "\\TCQ\u001cXX\u000b\u0004\u0018\u007fR\u000fP\u0006G^\u0002\u0014\u0007M_\u0003\nT\u0016+\u0000XV\u0005\u0015_QEP\u001c\nRY";
            default:
                return "\f\u0005\u0014RIYX\nSL*\u0004Z\u0004RC\t\u0007\u0015R\u001d\\U[^\u001a)[[\\QB\t\u0002\u0017R\u001aX\u0002^";
        }
    }
}
