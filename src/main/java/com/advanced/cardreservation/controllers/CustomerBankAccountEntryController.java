package com.advanced.cardreservation.controllers;

import com.advanced.cardreservation.core.FxmlResources;
import com.advanced.cardreservation.core.MasterController;
import com.advanced.cardreservation.core.MasterListController;
import com.advanced.cardreservation.models.Bank;
import com.advanced.cardreservation.models.Customer;
import com.advanced.cardreservation.models.CustomerBankAccount;
import com.advanced.cardreservation.repositories.BankRepository;
import com.advanced.cardreservation.repositories.CustomerBankAccountRepository;
import com.advanced.cardreservation.repositories.CustomerRepository;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import java.util.List;

/**
 * متحكم فورم إدخال حساب مصرفي لزبون.
 * <p>
 * يربط الزبون بأحد المصارف ويخزن رقم الحساب المصرفي المستخدم في الحجوزات.
 * يوفّر عمليات الإضافة والتعديل والحذف والتحميل من شاشة العرض. يُنشئ JavaFX
 * مثيلاً افتراضياً من هذا المتحكم عند تحميل ملف FXML.
 * </p>
 */
public class CustomerBankAccountEntryController extends MasterController {

    /**
     * ينشئ متحكم إدخال حساب العميل البنكي؛ تستخدمه JavaFX عند تحميل ملف FXML.
     */
    public CustomerBankAccountEntryController() { }
    @FXML private ComboBox<Customer> customerCombo;
    @FXML private ComboBox<Bank> bankCombo;
    @FXML private TextField accountNumberField;
    private final CustomerBankAccountRepository repository = new CustomerBankAccountRepository();
    private final CustomerRepository customerRepository = new CustomerRepository();
    private final BankRepository bankRepository = new BankRepository();
    private CustomerBankAccount editing = new CustomerBankAccount();

    /**
     * يُرجع عنوان الفورم بحسب وضع الإضافة أو التعديل.
     *
     * @return عنوان فورم حساب الزبون المصرفي
     */
    @Override protected String getTitle() { return editing.isNew() ? "حساب مصرفي لزبون" : "تعديل حساب الزبون"; }

    /**
     * يهيّئ قوائم الزبائن والمصارف ويستقبل السجل المطلوب تعديله إن وُجد.
     *
     * @param params معاملات اختيارية؛ أول عنصر قد يكون {@link CustomerBankAccount} للتعديل
     */
    @Override protected void onAttach(Object... params) {
        List<Customer> customers = customerRepository.findAll();
        customerCombo.setItems(javafx.collections.FXCollections.observableArrayList(customers));
        List<Bank> banks = bankRepository.findAll();
        bankCombo.setItems(javafx.collections.FXCollections.observableArrayList(banks));
        if (params.length > 0 && params[0] instanceof CustomerBankAccount) editing = (CustomerBankAccount) params[0];
    }

    /**
     * يحدّث الفورم بتحميل بيانات الحساب الجاري عند وجود سجل محفوظ.
     */
    @Override protected void refresh() { if (editing.getId() != null) fillForm(); }

    /**
     * يمسح الحقول ويعيد تهيئة نموذج الحساب إلى وضع إضافة جديد.
     */
    @Override protected void clearFields() { editing = new CustomerBankAccount(); customerCombo.getSelectionModel().clearSelection(); bankCombo.getSelectionModel().clearSelection(); accountNumberField.clear(); }

    /**
     * يتحقق من اكتمال الحقول المطلوبة قبل الحفظ.
     *
     * @return {@code true} إذا تم اختيار الزبون والمصرف وإدخال رقم الحساب
     */
    @Override protected boolean validateForm() {
        if (customerCombo.getValue() == null || bankCombo.getValue() == null || trimToNull(accountNumberField.getText()) == null) {
            warn("اختر الزبون والمصرف وأدخل رقم الحساب."); return false;
        }
        return true;
    }

    /**
     * يجمع البيانات المدخلة من الحقول إلى كائن الحساب الجاري.
     */
    @Override protected void collectForm() {
        editing.setCustomerId(customerCombo.getValue().getId()); editing.setBankId(bankCombo.getValue().getId());
        editing.setAccountNumber(accountNumberField.getText().trim());
    }

    /**
     * يحفظ حساب الزبون المصرفي الجاري عبر المستودع.
     */
    @Override protected void persist() { repository.save(editing); }

    /**
     * يحذف حساب الزبون المصرفي الجاري.
     */
    @Override protected void remove() { repository.delete(editing.getId()); }

    /**
     * يحدد ما إذا كان هناك حساب محفوظ حالياً في الفورم.
     *
     * @return {@code true} إذا كان للحساب معرّف محفوظ
     */
    @Override protected boolean hasRecord() { return editing.getId() != null; }

    /**
     * يحمّل حساباً محدداً من شاشة العرض إلى فورم الإدخال.
     *
     * @param item العنصر المحدد، ويُتوقع أن يكون من نوع {@link CustomerBankAccount}
     */
    @Override protected void loadSelected(Object item) { if (item instanceof CustomerBankAccount) { editing = (CustomerBankAccount) item; fillForm(); } }

    /**
     * يُنشئ نص الطباعة للحساب المصرفي الحالي.
     *
     * @return نص يمثل بيانات الحساب للطباعة
     */
    @Override protected String printContent() { return "الزبون: " + editing.getCustomerName() + "\nالمصرف: " + editing.getBankName() + "\nرقم الحساب: " + editing.getAccountNumber(); }

    /**
     * يُرجع مسار ملف FXML الخاص بفورم إدخال حساب الزبون.
     *
     * @return مسار مورد FXML لفورم الإدخال
     */
    @Override protected String entryFxml() { return FxmlResources.CUSTOMER_BANK_ACCOUNT_ENTRY; }

    /**
     * يُرجع نوع متحكم الإدخال لهذا الفورم.
     *
     * @return صنف متحكم إدخال حساب الزبون المصرفي
     */
    @Override protected Class<? extends MasterController> entryControllerType() { return CustomerBankAccountEntryController.class; }

    /**
     * يُرجع مسار ملف FXML الخاص بشاشة العرض المرتبطة.
     *
     * @return مسار مورد FXML لشاشة العرض
     */
    @Override protected String displayFxml() { return FxmlResources.DISPLAY_FORM; }

    /**
     * يُرجع نوع متحكم العرض المرتبط بحسابات الزبائن.
     *
     * @return صنف متحكم عرض حسابات الزبائن
     */
    @Override protected Class<? extends MasterListController> displayControllerType() { return CustomerBankAccountDisplayController.class; }

    private void fillForm() {
        for (Customer c : customerCombo.getItems()) if (c.getId().equals(editing.getCustomerId())) customerCombo.setValue(c);
        for (Bank b : bankCombo.getItems()) if (b.getId().equals(editing.getBankId())) bankCombo.setValue(b);
        accountNumberField.setText(editing.getAccountNumber());
    }
}
