package com.advanced.cardreservation.controllers;

import com.advanced.cardreservation.core.FxmlResources;
import com.advanced.cardreservation.core.MasterController;
import com.advanced.cardreservation.core.MasterListController;
import com.advanced.cardreservation.models.CustomerBankAccount;
import com.advanced.cardreservation.models.QuotaType;
import com.advanced.cardreservation.models.Referrer;
import com.advanced.cardreservation.models.Reservation;
import com.advanced.cardreservation.models.ReservationType;
import com.advanced.cardreservation.models.TransactionStatus;
import com.advanced.cardreservation.repositories.CustomerBankAccountRepository;
import com.advanced.cardreservation.repositories.QuotaTypeRepository;
import com.advanced.cardreservation.repositories.ReferrerRepository;
import com.advanced.cardreservation.repositories.ReservationRepository;
import com.advanced.cardreservation.repositories.ReservationTypeRepository;
import com.advanced.cardreservation.repositories.TransactionStatusRepository;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import java.math.BigDecimal;

import java.util.ArrayList;
import java.util.List;

/**
 * فورم إدخال الحجز؛ الأزرار الستة موروثة من MasterController.
 * <p>
 * يدير إنشاء وتعديل وحذف حجوزات البطاقات، بما في ذلك ربط الحجز بالحساب المصرفي
 * للزبون ونوع الحصة ونوع الحجز وحالة المعاملة والمحيل، بالإضافة إلى القيم المالية
 * والتواريخ. يرث الأزرار والسلوك المشترك من {@link MasterController}.
 * يُنشئ JavaFX مثيلاً افتراضياً من هذا المتحكم عند تحميل ملف FXML.
 * </p>
 */
public class ReservationEntryController extends MasterController {

    /**
     * ينشئ متحكم إدخال الحجز؛ تستخدمه JavaFX عند تحميل ملف FXML.
     */
    public ReservationEntryController() { }

    @FXML private TextField cardNumberField;
    @FXML private ComboBox<CustomerBankAccount> accountCombo;
    @FXML private ComboBox<QuotaType> quotaTypeCombo;
    @FXML private TextField notesField;
    @FXML private TextField buyPriceField;
    @FXML private TextField sellPriceField;
    @FXML private TextField shippingCostField;
    @FXML private TextField reservedUsdField;
    @FXML private DatePicker issueDatePicker;
    @FXML private DatePicker expiryDatePicker;
    @FXML private ComboBox<ReservationType> typeCombo;
    @FXML private ComboBox<Referrer> referrerCombo;
    @FXML private ComboBox<TransactionStatus> statusCombo;

    private final ReservationRepository repository = new ReservationRepository();
    private final ReservationTypeRepository typeRepository = new ReservationTypeRepository();
    private final TransactionStatusRepository statusRepository = new TransactionStatusRepository();
    private final ReferrerRepository referrerRepository = new ReferrerRepository();
    private final CustomerBankAccountRepository accountRepository = new CustomerBankAccountRepository();
    private final QuotaTypeRepository quotaTypeRepository = new QuotaTypeRepository();
    private Reservation editing = new Reservation();

    /**
     * يُرجع عنوان الفورم بحسب وضع الإضافة أو التعديل.
     *
     * @return عنوان فورم الحجز
     */
    @Override
    protected String getTitle() {
        return editing.isNew() ? "حجز جديد" : "تعديل حجز";
    }

    /**
     * يهيّئ القوائم المرجعية ويستقبل الحجز المطلوب تعديله إن وُجد.
     *
     * @param params معاملات اختيارية؛ أول عنصر قد يكون {@link Reservation} للتعديل
     */
    @Override
    protected void onAttach(Object... params) {
        loadLookups();
        if (params.length > 0 && params[0] instanceof Reservation) {
            editing = (Reservation) params[0];
        }
    }

    private void loadLookups() {
        List<CustomerBankAccount> accounts = new ArrayList<>();
        accounts.add(new CustomerBankAccount());
        accounts.addAll(accountRepository.findAll());
        setComboItems(accountCombo, accounts);
        accountCombo.getSelectionModel().selectFirst();

        List<QuotaType> quotaTypes = new ArrayList<>();
        QuotaType noQuota = new QuotaType();
        noQuota.setDisplayName("— اختر نوع الحصة —");
        quotaTypes.add(noQuota);
        quotaTypes.addAll(quotaTypeRepository.findAll());
        setComboItems(quotaTypeCombo, quotaTypes);
        quotaTypeCombo.getSelectionModel().selectFirst();

        List<ReservationType> types = new ArrayList<>();
        types.add(new ReservationType(null, "— اختر النوع —"));
        types.addAll(typeRepository.findAll());
        setComboItems(typeCombo, types);
        typeCombo.getSelectionModel().selectFirst();

        List<TransactionStatus> statuses = new ArrayList<>();
        statuses.add(new TransactionStatus(null, "— اختر الحالة —"));
        statuses.addAll(statusRepository.findAll());
        setComboItems(statusCombo, statuses);
        statusCombo.getSelectionModel().selectFirst();

        List<Referrer> referrers = new ArrayList<>();
        Referrer noReferrer = new Referrer();
        noReferrer.setFullName("— بدون محيل —");
        referrers.add(noReferrer);
        referrers.addAll(referrerRepository.findAll());
        setComboItems(referrerCombo, referrers);
        referrerCombo.getSelectionModel().selectFirst();

    }

    /**
     * يحدّث الفورم بتحميل بيانات الحجز الجاري عند وجود سجل محفوظ.
     */
    @Override
    protected void refresh() {
        if (editing.getId() != null) {
            fillForm();
        }
    }

    /**
     * يمسح جميع حقول الإدخال ويعيد تهيئة نموذج الحجز إلى وضع إضافة جديد.
     */
    @Override
    protected void clearFields() {
        editing = new Reservation();
        cardNumberField.clear();
        accountCombo.getSelectionModel().selectFirst();
        quotaTypeCombo.getSelectionModel().selectFirst();
        notesField.clear();
        buyPriceField.clear();
        sellPriceField.clear();
        shippingCostField.clear();
        reservedUsdField.clear();
        issueDatePicker.setValue(null);
        expiryDatePicker.setValue(null);
        typeCombo.getSelectionModel().selectFirst();
        statusCombo.getSelectionModel().selectFirst();
        referrerCombo.getSelectionModel().selectFirst();
    }

    /**
     * يتحقق من صحة بيانات الحجز قبل الحفظ.
     * <p>
     * يفحص اختيار الحساب ونوع الحصة ونوع الحجز والحالة، وصحة القيم الرقمية
     * والتواريخ.
     * </p>
     *
     * @return {@code true} إذا كانت البيانات صالحة للحفظ، وإلا {@code false}
     */
    @Override
    protected boolean validateForm() {
        if (accountCombo.getValue() == null || accountCombo.getValue().getId() == null) {
            warn("اختر حساب الزبون لدى المصرف.");
            return false;
        }
        if (quotaTypeCombo.getValue() == null || quotaTypeCombo.getValue().getId() == null) {
            warn("اختر نوع الحصة.");
            return false;
        }
        ReservationType type = typeCombo.getValue();
        if (type == null || type.getId() == null) {
            warn("اختر نوع الحجز.");
            return false;
        }
        TransactionStatus status = statusCombo.getValue();
        if (status == null || status.getId() == null) {
            warn("اختر حالة المعاملة.");
            return false;
        }
        if (number(buyPriceField.getText(), "سعر الشراء") == null
                || number(sellPriceField.getText(), "سعر البيع") == null
                || number(shippingCostField.getText(), "تكلفة الشحن") == null
                || number(reservedUsdField.getText(), "المبلغ المحجوز بالدولار") == null) return false;
        if (issueDatePicker.getValue() != null && expiryDatePicker.getValue() != null
                && issueDatePicker.getValue().isAfter(expiryDatePicker.getValue())) {
            warn("تاريخ الإصدار يجب ألا يكون بعد تاريخ الانتهاء.");
            return false;
        }
        return true;
    }

    /**
     * يجمع قيم الحقول من واجهة الإدخال إلى كائن الحجز الجاري.
     */
    @Override
    protected void collectForm() {
        editing.setCardNumber(trimToNull(cardNumberField.getText()));
        CustomerBankAccount account = accountCombo.getValue();
        editing.setCustomerBankAccountId(account.getId());
        editing.setHolderName(account.getCustomerName());
        editing.setAccountNumber(account.getAccountNumber());
        QuotaType quota = quotaTypeCombo.getValue();
        editing.setQuotaTypeId(quota == null ? null : quota.getId());
        editing.setNotes(trimToNull(notesField.getText()));
        editing.setBuyPrice(number(buyPriceField.getText(), "سعر الشراء"));
        editing.setSellPrice(number(sellPriceField.getText(), "سعر البيع"));
        editing.setShippingCost(number(shippingCostField.getText(), "تكلفة الشحن"));
        editing.setReservedUsd(number(reservedUsdField.getText(), "المبلغ المحجوز بالدولار"));
        editing.setIssueDate(issueDatePicker.getValue());
        editing.setExpiryDate(expiryDatePicker.getValue());
        ReservationType type = typeCombo.getValue();
        editing.setTypeId(type == null ? null : type.getId());
        TransactionStatus status = statusCombo.getValue();
        editing.setStatusId(status == null ? null : status.getId());
        Referrer referrer = referrerCombo.getValue();
        editing.setReferrerId(referrer == null ? null : referrer.getId());
    }

    /**
     * يحفظ الحجز الجاري (إضافة أو تعديل) عبر المستودع.
     */
    @Override
    protected void persist() {
        repository.save(editing);
    }

    /**
     * يحذف الحجز الجاري من قاعدة البيانات.
     */
    @Override
    protected void remove() {
        repository.delete(editing.getId());
    }

    /**
     * يحدد ما إذا كان هناك حجز محفوظ حالياً في الفورم.
     *
     * @return {@code true} إذا كان للحجز معرّف محفوظ
     */
    @Override
    protected boolean hasRecord() {
        return editing.getId() != null;
    }

    /**
     * يحمّل حجزاً محدداً من شاشة العرض إلى فورم الإدخال.
     *
     * @param item العنصر المحدد، ويُتوقع أن يكون من نوع {@link Reservation}
     */
    @Override
    protected void loadSelected(Object item) {
        if (item instanceof Reservation) {
            editing = (Reservation) item;
            fillForm();
        }
    }

    /**
     * يُنشئ نص الطباعة لبيانات الحجز الحالي.
     *
     * @return نص تفصيلي يمثل بيانات الحجز للطباعة
     */
    @Override
    protected String printContent() {
        return "رقم الحجز: " + editing.getId() + "\n"
                + "رقم البطاقة: " + (editing.getCardNumber() == null ? "-" : editing.getCardNumber()) + "\n"
                + "حامل البطاقة: " + editing.getHolderName() + "\n"
                + "هاتف الزبون الشخصي: " + safe(editing.getCustomerPersonalPhone()) + "\n"
                + "هاتف المنظومة: " + safe(editing.getCustomerSystemPhone()) + "\n"
                + "رقم الحساب: " + safe(editing.getAccountNumber()) + "\n"
                + "نوع الحجز: " + editing.getTypeName() + "\n"
                + "حالة المعاملة: " + editing.getStatusName() + "\n"
                + "المصرف: " + (editing.getBankName() == null ? "-" : editing.getBankName()) + "\n"
                + "نوع الحصة: " + safe(editing.getQuotaTypeName()) + "\n"
                + "سعر الشراء: " + editing.getBuyPrice() + "\n"
                + "سعر البيع: " + editing.getSellPrice() + "\n"
                + "تكلفة الشحن: " + editing.getShippingCost() + "\n"
                + "المبلغ المحجوز بالدولار: " + editing.getReservedUsd() + "\n"
                + "المحيل: " + (editing.getReferrerName() == null ? "-" : editing.getReferrerName()) + "\n"
                + "تاريخ الإصدار: " + editing.getIssueDate() + "\n"
                + "تاريخ الانتهاء: " + editing.getExpiryDate() + "\n"
                + "ملاحظات: " + (editing.getNotes() == null ? "-" : editing.getNotes());
    }

    /**
     * يُرجع مسار ملف FXML الخاص بفورم إدخال الحجز.
     *
     * @return مسار مورد FXML لفورم الإدخال
     */
    @Override
    protected String entryFxml() {
        return FxmlResources.RESERVATION_ENTRY;
    }

    /**
     * يُرجع نوع متحكم الإدخال لهذا الفورم.
     *
     * @return صنف متحكم إدخال الحجز
     */
    @Override
    protected Class<? extends MasterController> entryControllerType() {
        return ReservationEntryController.class;
    }

    /**
     * يُرجع مسار ملف FXML الخاص بشاشة عرض الحجوزات.
     *
     * @return مسار مورد FXML لشاشة العرض
     */
    @Override
    protected String displayFxml() {
        return FxmlResources.DISPLAY_FORM;
    }

    /**
     * يُرجع نوع متحكم العرض المرتبط بالحجوزات.
     *
     * @return صنف متحكم عرض الحجوزات
     */
    @Override
    protected Class<? extends MasterListController> displayControllerType() {
        return ReservationDisplayController.class;
    }

    private void fillForm() {
        cardNumberField.setText(editing.getCardNumber());
        selectAccountById(editing.getCustomerBankAccountId());
        selectQuotaTypeById(editing.getQuotaTypeId());
        notesField.setText(editing.getNotes());
        buyPriceField.setText(plain(editing.getBuyPrice()));
        sellPriceField.setText(plain(editing.getSellPrice()));
        shippingCostField.setText(plain(editing.getShippingCost()));
        reservedUsdField.setText(plain(editing.getReservedUsd()));
        issueDatePicker.setValue(editing.getIssueDate());
        expiryDatePicker.setValue(editing.getExpiryDate());
        selectTypeById(editing.getTypeId());
        selectStatusById(editing.getStatusId());
        selectReferrerById(editing.getReferrerId());
    }

    private static String safe(String value) { return value == null || value.isBlank() ? "-" : value; }

    private void selectQuotaTypeById(Integer id) {
        if (id == null) { quotaTypeCombo.getSelectionModel().selectFirst(); return; }
        for (QuotaType item : quotaTypeCombo.getItems()) if (id.equals(item.getId())) { quotaTypeCombo.setValue(item); return; }
    }

    private void selectAccountById(Integer id) {
        if (id == null) { accountCombo.getSelectionModel().selectFirst(); return; }
        for (CustomerBankAccount item : accountCombo.getItems()) if (id.equals(item.getId())) { accountCombo.setValue(item); return; }
    }

    private BigDecimal number(String text, String label) {
        String value = trimToNull(text);
        if (value == null) return BigDecimal.ZERO;
        try { return new BigDecimal(value); }
        catch (NumberFormatException ex) { warn("أدخل قيمة رقمية صحيحة في " + label + "."); return null; }
    }

    private static String plain(BigDecimal value) { return value == null ? "0" : value.stripTrailingZeros().toPlainString(); }

    private void selectTypeById(Integer id) {
        if (id == null) return;
        for (ReservationType item : typeCombo.getItems()) {
            if (id.equals(item.getId())) {
                typeCombo.setValue(item);
                return;
            }
        }
    }

    private void selectStatusById(Integer id) {
        if (id == null) return;
        for (TransactionStatus item : statusCombo.getItems()) {
            if (id.equals(item.getId())) {
                statusCombo.setValue(item);
                return;
            }
        }
    }

    private void selectReferrerById(Integer id) {
        if (id == null) return;
        for (Referrer item : referrerCombo.getItems()) {
            if (id.equals(item.getId())) {
                referrerCombo.setValue(item);
                return;
            }
        }
    }

}
