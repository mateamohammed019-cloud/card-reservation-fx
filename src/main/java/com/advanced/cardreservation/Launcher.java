package com.advanced.cardreservation;

import javafx.application.Application;

/**
 * نقطة إقلاع بديلة لتشغيل تطبيق JavaFX من بيئة التطوير.
 * <p>
 * يُستخدم هذا الصنف عند تشغيل التطبيق من IDE في حالات يكون فيها JavaFX
 * على classpath بدلاً من module path. يظل {@link CardReservationApp}
 * هو كلاس التطبيق الحقيقي الذي تُدار عبره دورة حياة JavaFX.
 * </p>
 */
public final class Launcher {

    /**
     * يشغل تطبيق JavaFX باستخدام كلاس التطبيق الحقيقي.
     *
     * @param args وسائط سطر الأوامر التي تُمرر إلى وقت تشغيل JavaFX
     */
    public static void main(String[] args) {
        Application.launch(CardReservationApp.class, args);
    }

    private Launcher() {
    }
}
