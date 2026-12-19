package com.advanced.cardreservation.core;

/**
 * مسارات موارد الواجهة موحّدة في مكان واحد.
 * <p>
 * يجمع هذا الصنف ثوابت ملفات FXML وملف التنسيق CSS لتفادي تكرار المسارات
 * داخل المتحكمات وضمان سهولة تغييرها من مكان مركزي.
 * </p>
 */
public final class FxmlResources {

    /** مسار ملف التنسيق (CSS) الخاص بالتطبيق. */
    public static final String CSS = "/css/application.css";

    /** مسار ملف FXML للقشرة الرئيسية التي تحتوي منطقة المحتوى. */
    public static final String SHELL = "/fxml/MainShell.fxml";
    /** مسار ملف FXML لشاشة لوحة البداية (Dashboard). */
    public static final String DASHBOARD = "/fxml/Dashboard.fxml";

    /* فورم العرض الموحّد لكل الكيانات */
    /** مسار ملف FXML لفورم العرض الموحّد المستخدم لعرض قوائم الكيانات. */
    public static final String DISPLAY_FORM = "/fxml/DisplayForm.fxml";

    /* فورمات الإدخال: الأزرار موروثة من MasterController */
    /** مسار ملف FXML لفورم إدخال الحجوزات. */
    public static final String RESERVATION_ENTRY = "/fxml/ReservationEntry.fxml";
    /** مسار ملف FXML لفورم إدخال أنواع الحجوزات. */
    public static final String RESERVATION_TYPE_ENTRY = "/fxml/ReservationTypeEntry.fxml";
    /** مسار ملف FXML لفورم إدخال حالات المعاملات. */
    public static final String STATUS_ENTRY = "/fxml/TransactionStatusEntry.fxml";
    /** مسار ملف FXML لفورم إدخال المعرّفين. */
    public static final String REFERRER_ENTRY = "/fxml/ReferrerEntry.fxml";
    /** مسار ملف FXML لفورم إدخال العملاء. */
    public static final String CUSTOMER_ENTRY = "/fxml/CustomerEntry.fxml";
    /** مسار ملف FXML لفورم إدخال أنواع الكوتا. */
    public static final String QUOTA_TYPE_ENTRY = "/fxml/QuotaTypeEntry.fxml";
    /** مسار ملف FXML لفورم إدخال حسابات البنوك الخاصة بالعملاء. */
    public static final String CUSTOMER_BANK_ACCOUNT_ENTRY = "/fxml/CustomerBankAccountEntry.fxml";
    /** مسار ملف FXML لفورم إدخال البنوك. */
    public static final String BANK_ENTRY = "/fxml/BankEntry.fxml";

    private FxmlResources() {
    }
}
