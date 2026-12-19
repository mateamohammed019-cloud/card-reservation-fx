package com.advanced.cardreservation.core;

import com.advanced.cardreservation.controllers.MainShellController;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.lang.reflect.Constructor;

/**
 * مسؤول عن تحميل ملفات FXML واستبدال محتوى النافذة الرئيسية.
 * لا يعرف أي شيء عن قاعدة البيانات؛ كل فورم يتعامل مع مستودعه الخاص.
 */
public final class NavigationManager {

    private final Stage stage;
    private Pane contentArea;

    /**
     * ينشئ مدير التنقل ويربطه بالنافذة الرئيسية للتطبيق.
     *
     * @param stage النافذة الرئيسية ({@link Stage}) التي يُعرض فيها محتوى الشاشات
     */
    public NavigationManager(Stage stage) {
        this.stage = stage;
    }

    /**
     * يعيد النافذة الرئيسية المرتبطة بمدير التنقل.
     *
     * @return كائن {@link Stage} الخاص بالنافذة الرئيسية
     */
    public Stage getStage() {
        return stage;
    }

    /**
     * يحمّل القشرة الرئيسية للتطبيق ثم يعرض لوحة البداية (Dashboard) داخلها.
     *
     * @throws Exception إذا تعذّر تحميل ملفات FXML أو تهيئة المشهد الرئيسي
     */
    public void showShell() throws Exception {
        MainShellController shell = new MainShellController();
        Parent root = load(FxmlResources.SHELL, shell);

        Scene scene = new Scene(root, 1200, 740);
        scene.getStylesheets().add(FxmlResources.CSS);
        stage.setScene(scene);
        stage.setTitle(shell.getTitle());

        shell.attach(this);
        contentArea = shell.getContentArea();
        stage.show();

        goTo(FxmlResources.DASHBOARD,
                com.advanced.cardreservation.controllers.DashboardController.class);
    }

    /**
     * يفتح فورماً داخل منطقة المحتوى في القشرة الرئيسية ويعيد المتحكم بعد تهيئته.
     *
     * @param <T>            نوع المتحكم المطلوب ويجب أن يرث من {@link MasterController}
     * @param fxmlResource   مسار ملف FXML الخاص بالفورم المطلوب عرضه
     * @param controllerType نوع المتحكم الذي سيتم إنشاؤه وربطه بملف FXML
     * @param params         معاملات إضافية تُمرَّر إلى المتحكم بعد تحميل الفورم
     * @return المتحكم الذي تم إنشاؤه وتحميله وعرضه
     */
    public <T extends MasterController> T goTo(String fxmlResource, Class<T> controllerType, Object... params) {
        if (contentArea == null) {
            throw new IllegalStateException("لم يتم تحميل القشرة الرئيسية بعد.");
        }
        try {
            T controller = newController(controllerType);
            Parent view = load(fxmlResource, controller);
            controller.attach(this, params);
            contentArea.getChildren().setAll(view);
            stage.setTitle(controller.getTitle() + "  |  إدارة حجوزات البطاقات");
            return controller;
        } catch (Exception exception) {
            exception.printStackTrace();
            new Alert(Alert.AlertType.ERROR,
                    "تعذّر فتح الشاشة: " + exception.getMessage(), ButtonType.OK).showAndWait();
            throw new IllegalStateException("فشل تحميل " + fxmlResource, exception);
        }
    }

    private Parent load(String resource, MasterController controller) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource(resource));
        if (loader.getLocation() == null) {
            throw new IllegalArgumentException("ملف FXML غير موجود: " + resource);
        }
        loader.setController(controller);
        return loader.load();
    }

    private <T> T newController(Class<T> type) throws Exception {
        Constructor<T> constructor = type.getDeclaredConstructor();
        constructor.setAccessible(true);
        return constructor.newInstance();
    }
}
