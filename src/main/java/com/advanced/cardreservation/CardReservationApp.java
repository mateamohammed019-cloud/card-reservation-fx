package com.advanced.cardreservation;

import com.advanced.cardreservation.core.NavigationManager;
import javafx.application.Application;
import javafx.stage.Stage;

/**
 * تطبيق JavaFX الحقيقي لنظام حجز البطاقات.
 * <p>
 * هذا الصنف يرث {@link Application} ويُستخدم كنقطة تشغيل فعلية للتطبيق،
 * بينما يعمل {@link MainApp} و{@link Launcher} كنقاط إقلاع بديلة تستدعيه
 * عبر {@link Application#launch(Class, String...)}.
 * يعتمد تشغيل JavaFX على مُنشئ هذا الصنف الافتراضي غير المعرف صراحةً
 * لإنشاء مثيل التطبيق قبل استدعاء {@link #start(javafx.stage.Stage)}.
 * </p>
 */
public class CardReservationApp extends Application {

    /**
     * ينشئ تطبيق JavaFX؛ يستدعيه المشغّل عند بدء التشغيل.
     */
    public CardReservationApp() {
    }

    /**
     * يبدأ دورة حياة JavaFX ويعرض الواجهة الرئيسية للتطبيق.
     *
     * @param stage المرحلة الرئيسية التي يوفرها وقت تشغيل JavaFX
     * @throws Exception إذا فشل تحميل أو عرض واجهة التطبيق
     */
    @Override
    public void start(Stage stage) throws Exception {
        NavigationManager navigator = new NavigationManager(stage);
        navigator.showShell();
    }
}
