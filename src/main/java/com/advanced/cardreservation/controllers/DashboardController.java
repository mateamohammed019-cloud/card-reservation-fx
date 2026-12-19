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

/**
 * الشاشة الرئيسية: مؤشرات مهمة عن المعاملات والمصارف والمحيلين.
 * <p>
 * يعرض مؤشرات ملخصة عن الحجوزات والمعاملات والمصارف والمحيلين، ويقدّم
 * اختصارات سريعة للانتقال إلى أهم فورمات الإدخال. يُنشئ JavaFX مثيلاً افتراضياً
 * من هذا المتحكم عند تحميل ملف FXML.
 * </p>
 */
public class DashboardController extends MasterController {

    /**
     * ينشئ متحكم لوحة التحكم؛ تستخدمه JavaFX عند تحميل ملف FXML.
     */
    public DashboardController() { }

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

    /**
     * يهيّئ جداول لوحة المعلومات بعد تحميل ملف FXML ويربطها بمصادر البيانات.
     */
    @FXML
    private void initialize() {
        setupTable(typeTable, "نوع الحجز|label|220", "عدد المعاملات|value|140");
        setupTable(statusTable, "حالة المعاملة|label|220", "عدد المعاملات|value|140");
        setupTable(banksTable, "المصرف|label|260", "المحجوز ($)|value|170", "عدد الحجوزات|extra|140");
        typeTable.setItems(typeData);
        statusTable.setItems(statusData);
        banksTable.setItems(bankData);
    }

    /**
     * يُرجع عنوان الشاشة الرئيسية.
     *
     * @return عنوان لوحة المعلومات
     */
    @Override
    protected String getTitle() {
        return "الشاشة الرئيسية";
    }

    /**
     * يحدّث مؤشرات وجداول لوحة المعلومات من قاعدة البيانات.
     * <p>
     * يجلب الملخص العام وتوزيعات الحجوزات حسب النوع والحالة والمصارف، ثم يعرض
     * وقت آخر تحديث.
     * </p>
     */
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

    /**
     * ينتقل إلى فورم إدخال الحجوزات لعرض وإدارة الحجوزات.
     */
    @FXML
    private void showReservations() {
        goTo(FxmlResources.RESERVATION_ENTRY, ReservationEntryController.class);
    }

    /**
     * يفتح فورم إدخال الحجوزات لإنشاء حجز جديد.
     */
    @FXML
    private void newReservation() {
        goTo(FxmlResources.RESERVATION_ENTRY, ReservationEntryController.class);
    }

    /**
     * ينتقل إلى فورم إدخال/إدارة المصارف.
     */
    @FXML
    private void showBanks() {
        goTo(FxmlResources.BANK_ENTRY, BankEntryController.class);
    }
}
