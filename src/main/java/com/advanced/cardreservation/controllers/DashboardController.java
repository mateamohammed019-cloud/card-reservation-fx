package com.advanced.cardreservation.controllers;

import com.advanced.cardreservation.core.FxmlResources;
import com.advanced.cardreservation.core.MasterController;
import com.advanced.cardreservation.models.DashboardRow;
import com.advanced.cardreservation.models.DashboardSummary;
import com.advanced.cardreservation.repositories.DashboardRepository;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;

import java.text.DecimalFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/** الشاشة الرئيسية: مؤشرات مهمة عن المعاملات والمصارف والمحيلين. */
public class DashboardController extends MasterController {

    @FXML private Label totalTransactionsLabel;
    @FXML private Label purchasedLabel;
    @FXML private Label reservedUsdLabel;
    @FXML private Label shippingLabel;
    @FXML private Label banksLabel;
    @FXML private Label referrersLabel;
    @FXML private Label lastUpdateLabel;
    @FXML private TableView<DashboardRow> typeTable;
    @FXML private TableView<DashboardRow> statusTable;
    @FXML private TableView<DashboardRow> banksTable;
    @FXML private Button newReservationButton;

    private final ObservableList<DashboardRow> typeData = FXCollections.observableArrayList();
    private final ObservableList<DashboardRow> statusData = FXCollections.observableArrayList();
    private final ObservableList<DashboardRow> bankData = FXCollections.observableArrayList();
    private final DashboardRepository repository = new DashboardRepository();

    private static final DecimalFormat INTEGER = new DecimalFormat("#,##0");
    private static final DecimalFormat MONEY = new DecimalFormat("#,##0.00");
    private static final DateTimeFormatter TIME = DateTimeFormatter.ofPattern("HH:mm:ss");

    @FXML
    private void initialize() {
        setupTable(typeTable, "نوع الحجز|label|220", "عدد المعاملات|value|140");
        setupTable(statusTable, "حالة المعاملة|label|220", "عدد المعاملات|value|140");
        setupTable(banksTable, "المصرف|label|260", "المحجوز ($)|value|170", "عدد الحجوزات|extra|140");
        typeTable.setItems(typeData);
        statusTable.setItems(statusData);
        banksTable.setItems(bankData);
    }

    @Override
    protected String getTitle() {
        return "الشاشة الرئيسية";
    }

    @Override
    protected void refresh() {
        try {
            DashboardSummary summary = repository.summary();
            totalTransactionsLabel.setText(INTEGER.format(summary.getTotalTransactions()));
            purchasedLabel.setText(INTEGER.format(summary.getPurchasedCount()));
            reservedUsdLabel.setText("$" + MONEY.format(summary.getTotalReservedUsd()));
            shippingLabel.setText("$" + MONEY.format(summary.getTotalShippingCost()));
            banksLabel.setText(INTEGER.format(summary.getBanksCount()));
            referrersLabel.setText(INTEGER.format(summary.getReferrersCount()));

            typeData.setAll(repository.byType());
            statusData.setAll(repository.byStatus());
            bankData.setAll(repository.topBanks());
            lastUpdateLabel.setText("آخر تحديث: " + LocalDateTime.now().format(TIME));
        } catch (Exception exception) {
            handle(exception);
        }
    }

    @FXML
    private void showReservations() {
        goTo(FxmlResources.RESERVATION_ENTRY, ReservationEntryController.class);
    }

    @FXML
    private void newReservation() {
        goTo(FxmlResources.RESERVATION_ENTRY, ReservationEntryController.class);
    }

    @FXML
    private void showBanks() {
        goTo(FxmlResources.BANK_ENTRY, BankEntryController.class);
    }
}
