package com.eltavine.duckprotectmaster.ui.wizard;

import com.eltavine.duckprotectmaster.GuiResources;
import com.eltavine.duckprotectmaster.UserPreferences;
import com.eltavine.duckprotectmaster.archive.InputFileLocation;
import com.eltavine.duckprotectmaster.archive.SourceArchive;
import com.eltavine.duckprotectmaster.classfile.hierarchy.DuckProtectClasspath;
import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.ui.OperationStatusCallback;
import com.eltavine.duckprotectmaster.ui.DuckProtectMainWindow;
import com.eltavine.duckprotectmaster.ui.dialog.ClasspathDialog;
import com.eltavine.duckprotectmaster.ui.dialog.HelperDialogMarker;
import com.eltavine.duckprotectmaster.util.ObservableHolder;

import java.io.IOException;
import java.util.Set;

public class OpenDialogHelper implements HelperDialogMarker {
    public static String helperTitle = "Open Dialog Helper";
    public boolean classesChanged;
    public InputFileLocation[] openedLocations;
    public DuckProtectMainWindow mainWindow;
    public UserPreferences userPreferences;

    public void finishHelper() {
        this.mainWindow.setEnabled(true);
        this.mainWindow.toFront();
        this.mainWindow.setBusy(false);
    }

    public static void accessOnClasspathResult(OpenDialogHelper openDialogHelper, Integer integer) {
        openDialogHelper.onClasspathResult(integer);
    }

    public void showOpenClassesDialog() {
        OpenClassesDialogCallback openClassesDialogCallback = new OpenClassesDialogCallback(this);
        this.mainWindow.setEnabled(false);
        new WizardOpenClassesDialog(
                this.mainWindow,
                helperTitle + " - Open Classes",
                "OK",
                true,
                this.userPreferences.getOpenClassesDirectory(),
                this.userPreferences.isOpenNestedArchives(),
                null,
                openClassesDialogCallback
        );
    }

    public void showInitialOpenClassesDialog() {
        this.showOpenClassesDialog();
    }

    public static void accessOnClassesSelected(
            OpenDialogHelper openDialogHelper,
            InputFileLocation[] inputFileLocations,
            SourceArchive[] sourceArchives1,
            InputFileLocation[] inputFileLocations1,
            InputFileLocation[] inputFileLocations2,
            ObservableHolder observableHolder,
            Boolean boolean1,
            Set set1,
            int ba
    ) throws DuckProtectException, IOException {
        openDialogHelper.onClassesSelected(inputFileLocations, sourceArchives1, inputFileLocations1, inputFileLocations2, observableHolder, boolean1, set1, ba);
    }

    public OpenDialogHelper(DuckProtectMainWindow duckprotectMainWindow, UserPreferences userPreferences1) {
        this.mainWindow = duckprotectMainWindow;
        this.userPreferences = userPreferences1;
        duckprotectMainWindow.setEnabled(false);
        duckprotectMainWindow.setBusy(true);
        this.showClasspathDialog(duckprotectMainWindow.getClasspath());
    }

    public void onClasspathResult(int ba) {
        if (ba == 1) {
            if (this.openedLocations == null) {
                this.showInitialOpenClassesDialog();
            } else {
                this.showOpenClassesDialog();
            }
        }
    }

    public void onClassesSelected(
            InputFileLocation[] inputFileLocations,
            SourceArchive[] sourceArchives1,
            InputFileLocation[] inputFileLocations1,
            InputFileLocation[] inputFileLocations2,
            ObservableHolder observableHolder,
            Boolean boolean1,
            Set set1,
            int ba
    ) throws DuckProtectException, IOException {
        if (inputFileLocations != null) {
            this.openedLocations = inputFileLocations;
            this.classesChanged = true;
        }

        String string = (String) observableHolder.getValue();
        if (string != null) {
            this.userPreferences.setOpenClassesDirectory(string);
        }

        if (ba == 1) {
            this.mainWindow
                    .openChosenClasses(
                            this.openedLocations, sourceArchives1, inputFileLocations1, inputFileLocations2, observableHolder, boolean1, set1, (OperationStatusCallback) null
                    );
        } else {
            DuckProtectClasspath duckprotectClasspath = this.mainWindow.getClasspath();
            if (duckprotectClasspath == null) {
                this.showDefaultClasspathDialog();
            } else {
                this.showClasspathDialog(duckprotectClasspath);
            }
        }
    }

    public void showDefaultClasspathDialog() {
        this.showClasspathDialog(this.mainWindow.getClasspath());
    }

    public static UserPreferences accessGetUserPreferences(OpenDialogHelper openDialogHelper) {
        return openDialogHelper.userPreferences;
    }

    public void showClasspathDialog(DuckProtectClasspath duckprotectClasspath) {
        OpenHelperClasspathCallback openHelperClasspathCallback = new OpenHelperClasspathCallback(this);
        new ClasspathDialog(
                this.mainWindow,
                helperTitle + " - Classpath",
                duckprotectClasspath,
                GuiResources.getTooltipText("CLASSPATH_MSG"),
                "Next",
                GuiResources.getTooltipText("OK_PROCEED"),
                this.userPreferences,
                openHelperClasspathCallback
        );
    }
}
