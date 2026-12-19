package com.advanced.cardreservation.controllers;

import com.advanced.cardreservation.core.FxmlResources;
import com.advanced.cardreservation.core.MasterController;
import com.advanced.cardreservation.core.MasterListController;
import com.advanced.cardreservation.models.Referrer;
import com.advanced.cardreservation.repositories.ReferrerRepository;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

/**
 * فورم إدخال المحيل؛ الأزرار موروثة من MasterController.
 * <p>
 * يدير إضافة وتعديل وحذف بيانات المحيل (الاسم، الهاتف، الملاحظات) المستخدمة
 * لربط الحجوزات بمصدر الإحالة. يرث سلوك الأزرار المشتركة من
 * {@link MasterController}. يُنشئ JavaFX مثيلاً افتراضياً من هذا المتحكم عند
 * تحميل ملف FXML.
 * </p>
 */
public class ReferrerEntryController extends MasterController {

    /**
     * ينشئ متحكم إدخال المحيل؛ تستخدمه JavaFX عند تحميل ملف FXML.
     */
    public ReferrerEntryController() { }

    @FXML private TextField fullNameField;
    @FXML private TextField phoneField;
    @FXML private TextField notesField;

    private final ReferrerRepository repository = new ReferrerRepository();
    private Referrer editing = new Referrer();

    /**
     * يُرجع عنوان الفورم بحسب وضع الإضافة أو التعديل.
     *
     * @return عنوان فورم المحيل
     */
    @Override
    protected String getTitle() {
        return editing.isNew() ? "محيل جديد" : "تعديل بيانات المحيل";
    }

    /**
     * يستقبل كائن المحيل المطلوب تعديله عند فتح الفورم.
     *
     * @param params معاملات اختيارية؛ أول عنصر قد يكون {@link Referrer} للتعديل
     */
    @Override
    protected void onAttach(Object... params) {
        if (params.length > 0 && params[0] instanceof Referrer) {
            editing = (Referrer) params[0];
        }
    }

    /**
     * يحدّث الفورم بتحميل بيانات المحيل الجاري عند وجود سجل محفوظ.
     */
    @Override
    protected void refresh() {
        if (editing.getId() != null) {
            fillForm();
        }
    }

    /**
     * يمسح حقول الإدخال ويعيد تهيئة كائن المحيل إلى سجل جديد.
     */
    @Override
    protected void clearFields() {
        editing = new Referrer();
        fullNameField.clear();
        phoneField.clear();
        notesField.clear();
    }

    /**
     * يتحقق من صحة بيانات المحيل قبل الحفظ.
     *
     * @return {@code true} إذا كان الاسم ورقم الهاتف مُدخلين، وإلا {@code false}
     */
    @Override
    protected boolean validateForm() {
        if (trimToNull(fullNameField.getText()) == null) {
            warn("اسم المحيل مطلوب.");
            return false;
        }
        if (trimToNull(phoneField.getText()) == null) {
            warn("رقم هاتف المحيل مطلوب.");
            return false;
        }
        return true;
    }

    /**
     * يجمع قيم الحقول من واجهة الإدخال إلى كائن المحيل الجاري.
     */
    @Override
    protected void collectForm() {
        editing.setFullName(fullNameField.getText().trim());
        editing.setPhone(phoneField.getText().trim());
        editing.setNotes(trimToNull(notesField.getText()));
    }

    /**
     * يحفظ المحيل الجاري (إضافة أو تعديل) عبر المستودع.
     */
    @Override
    protected void persist() {
        repository.save(editing);
    }

    /**
     * يحذف المحيل الجاري من قاعدة البيانات.
     */
    @Override
    protected void remove() {
        repository.delete(editing.getId());
    }

    /**
     * يحدد ما إذا كان هناك محيل محفوظ حالياً في الفورم.
     *
     * @return {@code true} إذا كان للمحيل معرّف محفوظ
     */
    @Override
    protected boolean hasRecord() {
        return editing.getId() != null;
    }

    /**
     * يحمّل محيلاً محدداً من شاشة العرض إلى فورم الإدخال.
     *
     * @param item العنصر المحدد، ويُتوقع أن يكون من نوع {@link Referrer}
     */
    @Override
    protected void loadSelected(Object item) {
        if (item instanceof Referrer) {
            editing = (Referrer) item;
            fillForm();
        }
    }

    /**
     * يُنشئ نص الطباعة لبيانات المحيل الحالي.
     *
     * @return نص يمثل بيانات المحيل للطباعة
     */
    @Override
    protected String printContent() {
        return "رقم المحيل: " + editing.getId() + "\n"
                + "الاسم: " + editing.getFullName() + "\n"
                + "رقم الهاتف: " + editing.getPhone() + "\n"
                + "ملاحظات: " + (editing.getNotes() == null ? "-" : editing.getNotes());
    }

    /**
     * يُرجع مسار ملف FXML الخاص بفورم إدخال المحيل.
     *
     * @return مسار مورد FXML لفورم الإدخال
     */
    @Override
    protected String entryFxml() {
        return FxmlResources.REFERRER_ENTRY;
    }

    /**
     * يُرجع نوع متحكم الإدخال لهذا الفورم.
     *
     * @return صنف متحكم إدخال المحيل
     */
    @Override
    protected Class<? extends MasterController> entryControllerType() {
        return ReferrerEntryController.class;
    }

    /**
     * يُرجع مسار ملف FXML الخاص بشاشة عرض المحيلين.
     *
     * @return مسار مورد FXML لشاشة العرض
     */
    @Override
    protected String displayFxml() {
        return FxmlResources.DISPLAY_FORM;
    }

    /**
     * يُرجع نوع متحكم العرض المرتبط بالمحيلين.
     *
     * @return صنف متحكم عرض المحيلين
     */
    @Override
    protected Class<? extends MasterListController> displayControllerType() {
        return ReferrerDisplayController.class;
    }

    private void fillForm() {
        fullNameField.setText(editing.getFullName());
        phoneField.setText(editing.getPhone());
        notesField.setText(editing.getNotes());
    }
}
