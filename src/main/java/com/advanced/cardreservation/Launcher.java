package com.advanced.cardreservation;

import javafx.application.Application;

/**
 * نقطة إقلاع بديلة تعمل من الـ IDE حتى لو كانت مكتبات JavaFX على الـ classpath.
 * MainApp يظل كلاس التطبيق الحقيقي.
 */
public final class Launcher {

    public static void main(String[] args) {
        Application.launch(CardReservationApp.class, args);
    }

    private Launcher() {
    }
}
