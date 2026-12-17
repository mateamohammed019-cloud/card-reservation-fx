package com.advanced.cardreservation.controllers;

import com.advanced.cardreservation.core.FxmlResources;
import com.advanced.cardreservation.core.MasterController;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;

/** القشرة الرئيسية: قائمة جانبية حديثة ومنطقة محتوى تُستبدل فيها الفورمات. */
public class MainShellController extends MasterController {

    @FXML private StackPane contentArea;

    public Pane getContentArea() {
        return contentArea;
    }

    @Override
    public String getTitle() {
        return "إدارة حجوزات البطاقات";
    }

    @Override
    protected void refresh() {
        // لا توجد بيانات للقشرة نفسها.
    }

    @FXML
    private void showDashboard() {
        goTo(FxmlResources.DASHBOARD, DashboardController.class);
    }

    @FXML
    private void showReservations() {
        goTo(FxmlResources.RESERVATION_ENTRY, ReservationEntryController.class);
    }

    @FXML
    private void showTypes() {
        goTo(FxmlResources.RESERVATION_TYPE_ENTRY, ReservationTypeEntryController.class);
    }

    @FXML
    private void showStatuses() {
        goTo(FxmlResources.STATUS_ENTRY, StatusEntryController.class);
    }

    @FXML
    private void showReferrers() {
        goTo(FxmlResources.REFERRER_ENTRY, ReferrerEntryController.class);
    }

    @FXML
    private void showCustomers() {
        goTo(FxmlResources.CUSTOMER_ENTRY, CustomerEntryController.class);
    }

    @FXML
    private void showQuotaTypes() {
        goTo(FxmlResources.QUOTA_TYPE_ENTRY, QuotaTypeEntryController.class);
    }

    @FXML
    private void showCustomerBankAccounts() {
        goTo(FxmlResources.CUSTOMER_BANK_ACCOUNT_ENTRY, CustomerBankAccountEntryController.class);
    }

    @FXML
    private void showBanks() {
        goTo(FxmlResources.BANK_ENTRY, BankEntryController.class);
    }

    @FXML
    private void exit() {
        Platform.exit();
    }

    @FXML
    private void about() {
        info("إدارة حجوزات البطاقات للاغراض الشخصية\n"
                + "Master Form + فورم عرض موحّد + SQL Server");
    }
}
