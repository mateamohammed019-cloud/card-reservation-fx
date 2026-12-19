package com.advanced.cardreservation;

import javafx.application.Application;

/**
 * نقطة الدخول الرئيسية لتشغيل تطبيق حجز البطاقات.
 * <p>
 * لا يرث هذا الصنف {@link Application} عمداً حتى يعمل التشغيل من IDE
 * بشكل أفضل عندما تكون مكتبات JavaFX على classpath بدلاً من module path.
 * يتم تفويض بدء التطبيق إلى {@link CardReservationApp}.
 * </p>
 */
public final class MainApp {

    /**
     * يشغل تطبيق JavaFX ويمرر وسائط التشغيل إلى كلاس التطبيق الحقيقي.
     *
     * @param args وسائط سطر الأوامر التي تُمرر إلى وقت تشغيل JavaFX
     */
    public static void main(String[] args) {
        Application.launch(CardReservationApp.class, args);
    }

    private MainApp() {
    }
}
