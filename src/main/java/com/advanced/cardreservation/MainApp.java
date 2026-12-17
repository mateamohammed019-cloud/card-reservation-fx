package com.advanced.cardreservation;

import javafx.application.Application;

/**
 * نقطة الدخول الرئيسية.
 * ملاحظة: هذا الكلاس لا يرث Application عمداً، ليعمل من الـ IDE حتى لو كانت
 * مكتبات JavaFX على classpath بدل module path.
 */
public final class MainApp {

    public static void main(String[] args) {
        Application.launch(CardReservationApp.class, args);
    }

    private MainApp() {
    }
}
