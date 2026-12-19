package com.advanced.cardreservation.controllers;

import com.advanced.cardreservation.core.FxmlResources;
import com.advanced.cardreservation.core.MasterController;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;

/**
 * القشرة الرئيسية: قائمة جانبية حديثة ومنطقة محتوى تُستبدل فيها الفورمات.
 * <p>
 * يحتوي على القائمة الجانبية ومنطقة المحتوى التي تُستبدل فيها الفورمات المختلفة
 * (اللوحة، الحجوزات، المصارف، إلخ). يعمل كنقطة تنقل مركزية داخل النافذة الرئيسية.
 * يُنشئ JavaFX مثيلاً افتراضياً من هذا المتحكم عند تحميل ملف FXML.
 * </p>
 */
public class MainShellController extends MasterController {

    /**
     * ينشئ متحكم الهيكل الرئيسي؛ تستخدمه JavaFX عند تحميل ملف FXML.
     */
    public MainShellController() { }

    @FXML private StackPane contentArea;

    /**
     * يُرجع حاوية المحتوى الرئيسية التي تُحمَّل داخلها الشاشات.
     *
     * @return لوحة المحتوى المستخدمة كمنطقة تبديل الشاشات
     */
    public Pane getContentArea() {
        return contentArea;
    }

    /**
     * يُرجع عنوان النافذة/القشرة الرئيسية.
     *
     * @return عنوان التطبيق الرئيسي
     */
    @Override
    public String getTitle() {
        return "إدارة حجوزات البطاقات";
    }

    /**
     * ينفّذ تحديث القشرة الرئيسية.
     * <p>
     * لا توجد بيانات خاصة بالقشرة نفسها، لذا لا يتم تنفيذ منطق تحميل إضافي.
     * </p>
     */
    @Override
    protected void refresh() {
        // لا توجد بيانات للقشرة نفسها.
    }

    /**
     * يعرض شاشة لوحة المعلومات في منطقة المحتوى.
     */
    @FXML
    private void showDashboard() {
        goTo(FxmlResources.DASHBOARD, DashboardController.class);
    }

    /**
     * يعرض فورم إدخال الحجوزات في منطقة المحتوى.
     */
    @FXML
    private void showReservations() {
        goTo(FxmlResources.RESERVATION_ENTRY, ReservationEntryController.class);
    }

    /**
     * يعرض فورم إدارة أنواع الحجوزات.
     */
    @FXML
    private void showTypes() {
        goTo(FxmlResources.RESERVATION_TYPE_ENTRY, ReservationTypeEntryController.class);
    }

    /**
     * يعرض فورم إدارة حالات المعاملة.
     */
    @FXML
    private void showStatuses() {
        goTo(FxmlResources.STATUS_ENTRY, StatusEntryController.class);
    }

    /**
     * يعرض فورم إدارة المحيلين.
     */
    @FXML
    private void showReferrers() {
        goTo(FxmlResources.REFERRER_ENTRY, ReferrerEntryController.class);
    }

    /**
     * يعرض فورم إدارة الزبائن.
     */
    @FXML
    private void showCustomers() {
        goTo(FxmlResources.CUSTOMER_ENTRY, CustomerEntryController.class);
    }

    /**
     * يعرض فورم إدارة أنواع الحصص.
     */
    @FXML
    private void showQuotaTypes() {
        goTo(FxmlResources.QUOTA_TYPE_ENTRY, QuotaTypeEntryController.class);
    }

    /**
     * يعرض فورم إدارة حسابات الزبائن المصرفية.
     */
    @FXML
    private void showCustomerBankAccounts() {
        goTo(FxmlResources.CUSTOMER_BANK_ACCOUNT_ENTRY, CustomerBankAccountEntryController.class);
    }

    /**
     * يعرض فورم إدارة المصارف.
     */
    @FXML
    private void showBanks() {
        goTo(FxmlResources.BANK_ENTRY, BankEntryController.class);
    }

    /**
     * يُنهي تشغيل التطبيق.
     */
    @FXML
    private void exit() {
        Platform.exit();
    }

    /**
     * يعرض نافذة معلومات حول التطبيق.
     */
    @FXML
    private void about() {
        info("إدارة حجوزات البطاقات للاغراض الشخصية\n"
                + "Master Form + فورم عرض موحّد + SQL Server");
    }
}
