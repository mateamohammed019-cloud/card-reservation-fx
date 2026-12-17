package com.advanced.cardreservation.core;

/** مسارات موارد الواجهة موحّدة في مكان واحد. */
public final class FxmlResources {

    public static final String CSS = "/css/application.css";

    public static final String SHELL = "/fxml/MainShell.fxml";
    public static final String DASHBOARD = "/fxml/Dashboard.fxml";

    /* فورم العرض الموحّد لكل الكيانات */
    public static final String DISPLAY_FORM = "/fxml/DisplayForm.fxml";

    /* فورمات الإدخال: الأزرار موروثة من MasterController */
    public static final String RESERVATION_ENTRY = "/fxml/ReservationEntry.fxml";
    public static final String RESERVATION_TYPE_ENTRY = "/fxml/ReservationTypeEntry.fxml";
    public static final String STATUS_ENTRY = "/fxml/TransactionStatusEntry.fxml";
    public static final String REFERRER_ENTRY = "/fxml/ReferrerEntry.fxml";
    public static final String CUSTOMER_ENTRY = "/fxml/CustomerEntry.fxml";
    public static final String QUOTA_TYPE_ENTRY = "/fxml/QuotaTypeEntry.fxml";
    public static final String CUSTOMER_BANK_ACCOUNT_ENTRY = "/fxml/CustomerBankAccountEntry.fxml";
    public static final String BANK_ENTRY = "/fxml/BankEntry.fxml";

    private FxmlResources() {
    }
}
