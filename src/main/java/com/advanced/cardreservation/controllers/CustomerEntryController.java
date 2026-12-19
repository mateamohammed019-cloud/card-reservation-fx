package com.advanced.cardreservation.controllers;

import com.advanced.cardreservation.core.FxmlResources;
import com.advanced.cardreservation.core.MasterController;
import com.advanced.cardreservation.core.MasterListController;
import com.advanced.cardreservation.models.Customer;
import com.advanced.cardreservation.repositories.CustomerRepository;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

/**
 * متحكم فورم إدخال الزبون.
 * <p>
 * يدير إضافة وتعديل وحذف بيانات الزبون الأساسية (الاسم وأرقام الهواتف)،
 * ويوفر التنقل إلى شاشة عرض الزبائن. يرث الأزرار والسلوك المشترك من
 * {@link MasterController}. يُنشئ JavaFX مثيلاً افتراضياً من هذا المتحكم عند
 * تحميل ملف FXML.
 * </p>
 */
public class CustomerEntryController extends MasterController {

    /**
     * ينشئ متحكم إدخال العميل؛ تستخدمه JavaFX عند تحميل ملف FXML.
     */
    public CustomerEntryController() { }
    @FXML private TextField fullNameField;
    @FXML private TextField personalPhoneField;
    @FXML private TextField systemPhoneField;
    private final CustomerRepository repository = new CustomerRepository();
    private Customer editing = new Customer();

    /**
     * يُرجع عنوان الفورم بحسب وضع الإضافة أو التعديل.
     *
     * @return عنوان فورم الزبون
     */
    @Override protected String getTitle() { return editing.isNew() ? "زبون جديد" : "تعديل بيانات الزبون"; }

    /**
     * يستقبل كائن الزبون المطلوب تعديله عند فتح الفورم.
     *
     * @param params معاملات اختيارية؛ أول عنصر قد يكون {@link Customer} للتعديل
     */
    @Override protected void onAttach(Object... params) {
        if (params.length > 0 && params[0] instanceof Customer) editing = (Customer) params[0];
    }

    /**
     * يحدّث الفورم بتحميل بيانات الزبون الجاري عند وجود سجل محفوظ.
     */
    @Override protected void refresh() { if (editing.getId() != null) fillForm(); }

    /**
     * يمسح حقول الإدخال ويعيد تهيئة كائن الزبون إلى سجل جديد.
     */
    @Override protected void clearFields() { editing = new Customer(); fullNameField.clear(); personalPhoneField.clear(); systemPhoneField.clear(); }

    /**
     * يتحقق من صحة بيانات الزبون قبل الحفظ.
     *
     * @return {@code true} إذا كان اسم الزبون مُدخلاً، وإلا {@code false}
     */
    @Override protected boolean validateForm() {
        if (trimToNull(fullNameField.getText()) == null) { warn("اسم الزبون مطلوب."); return false; }
        return true;
    }

    /**
     * يجمع قيم الحقول من واجهة الإدخال إلى كائن الزبون الجاري.
     */
    @Override protected void collectForm() {
        editing.setFullName(fullNameField.getText().trim());
        editing.setPersonalPhone(trimToNull(personalPhoneField.getText()));
        editing.setSystemPhone(trimToNull(systemPhoneField.getText()));
    }

    /**
     * يحفظ الزبون الجاري (إضافة أو تعديل) عبر المستودع.
     */
    @Override protected void persist() { repository.save(editing); }

    /**
     * يحذف الزبون الجاري من قاعدة البيانات.
     */
    @Override protected void remove() { repository.delete(editing.getId()); }

    /**
     * يحدد ما إذا كان هناك زبون محفوظ حالياً في الفورم.
     *
     * @return {@code true} إذا كان للزبون معرّف محفوظ
     */
    @Override protected boolean hasRecord() { return editing.getId() != null; }

    /**
     * يحمّل زبوناً محدداً من شاشة العرض إلى فورم الإدخال.
     *
     * @param item العنصر المحدد، ويُتوقع أن يكون من نوع {@link Customer}
     */
    @Override protected void loadSelected(Object item) { if (item instanceof Customer) { editing = (Customer) item; fillForm(); } }

    /**
     * يُنشئ نص الطباعة لبيانات الزبون الحالي.
     *
     * @return نص يمثل بيانات الزبون للطباعة
     */
    @Override protected String printContent() {
        return "رقم الزبون: " + editing.getId() + "\nالاسم: " + editing.getFullName()
                + "\nالهاتف الشخصي: " + safe(editing.getPersonalPhone())
                + "\nهاتف المنظومة: " + safe(editing.getSystemPhone());
    }

    /**
     * يُرجع مسار ملف FXML الخاص بفورم إدخال الزبون.
     *
     * @return مسار مورد FXML لفورم الإدخال
     */
    @Override protected String entryFxml() { return FxmlResources.CUSTOMER_ENTRY; }

    /**
     * يُرجع نوع متحكم الإدخال لهذا الفورم.
     *
     * @return صنف متحكم إدخال الزبون
     */
    @Override protected Class<? extends MasterController> entryControllerType() { return CustomerEntryController.class; }

    /**
     * يُرجع مسار ملف FXML الخاص بشاشة عرض الزبائن.
     *
     * @return مسار مورد FXML لشاشة العرض
     */
    @Override protected String displayFxml() { return FxmlResources.DISPLAY_FORM; }

    /**
     * يُرجع نوع متحكم العرض المرتبط بالزبائن.
     *
     * @return صنف متحكم عرض الزبائن
     */
    @Override protected Class<? extends MasterListController> displayControllerType() { return CustomerDisplayController.class; }

    private void fillForm() {
        fullNameField.setText(editing.getFullName()); personalPhoneField.setText(editing.getPersonalPhone()); systemPhoneField.setText(editing.getSystemPhone());
    }
    private static String safe(String s) { return s == null || s.isBlank() ? "-" : s; }
}
