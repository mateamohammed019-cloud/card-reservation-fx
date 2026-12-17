package com.advanced.cardreservation;

import com.advanced.cardreservation.core.NavigationManager;
import javafx.application.Application;
import javafx.stage.Stage;

/**
 * كلاس التطبيق الحقيقي (يرث Application).
 * MainApp وLauncher كلاهما مجرد نقطة إقلاع تستدعي هذا الكلاس.
 */
public class CardReservationApp extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        NavigationManager navigator = new NavigationManager(stage);
        navigator.showShell();
    }
}
