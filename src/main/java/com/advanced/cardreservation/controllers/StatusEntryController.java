package com.advanced.cardreservation.controllers;

import com.advanced.cardreservation.core.FxmlResources;
import com.advanced.cardreservation.core.MasterController;
import com.advanced.cardreservation.core.MasterListController;
import com.advanced.cardreservation.models.TransactionStatus;
import com.advanced.cardreservation.repositories.TransactionStatusRepository;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

/**
 * فورم إدخال حالة المعاملة؛ الأزرار موروثة من MasterController.
 * <p>
 * يدير إضافة وتعديل وحذف حالات المعاملة (مثل "قيد التنفيذ"، "تم التنفيذ"،
 * "ملغية") المستخدمة في تتبع حالة الحجوزات. يُنشئ JavaFX مثيلاً افتراضياً من
 * هذا المتحكم عند تحميل ملف FXML.
 * </p>
 */
public class StatusEntryController extends MasterController {

    /**
     * ينشئ متحكم إدخال حالة المعاملة؛ تستخدمه JavaFX عند تحميل ملف FXML.
     */
    public StatusEntryController() { }

    @FXML private TextField nameField;

    private final TransactionStatusRepository repository = new TransactionStatusRepository();
    private TransactionStatus editing = new TransactionStatus();

    /**
     * يُرجع عنوان الفورم بحسب وضع الإضافة أو التعديل.
     *
     * @return عنوان فورم حالة المعاملة
     */
    @Override
    protected String getTitle() {
        return editing.isNew() ? "حالة جديدة" : "تعديل حالة المعاملة";
    }

    /**
     * يستقبل كائن حالة المعاملة المطلوب تعديله عند فتح الفورم.
     *
     * @param params معاملات اختيارية؛ أول عنصر قد يكون {@link TransactionStatus} للتعديل
     */
    @Override
    protected void onAttach(Object... params) {
        if (params.length > 0 && params[0] instanceof TransactionStatus) {
            editing = (TransactionStatus) params[0];
        }
    }

    /**
     * يحدّث الفورم بتحميل بيانات حالة المعاملة الجارية عند وجود سجل محفوظ.
     */
    @Override
    protected void refresh() {
        if (editing.getId() != null) {
            nameField.setText(editing.getName());
        }
    }

    /**
     * يمسح حقل الإدخال ويعيد تهيئة نموذج حالة المعاملة إلى وضع إضافة جديد.
     */
    @Override
    protected void clearFields() {
        editing = new TransactionStatus();
        nameField.clear();
    }

    /**
     * يتحقق من صحة بيانات حالة المعاملة قبل الحفظ.
     *
     * @return {@code true} إذا كان اسم الحالة مُدخلاً، وإلا {@code false}
     */
    @Override
    protected boolean validateForm() {
        if (trimToNull(nameField.getText()) == null) {
            warn("اسم حالة المعاملة مطلوب.");
            return false;
        }
        return true;
    }

    /**
     * يجمع قيمة اسم الحالة من الواجهة إلى كائن حالة المعاملة الجاري.
     */
    @Override
    protected void collectForm() {
        editing.setName(nameField.getText().trim());
    }

    /**
     * يحفظ حالة المعاملة الجارية (إضافة أو تعديل) عبر المستودع.
     */
    @Override
    protected void persist() {
        repository.save(editing);
    }

    /**
     * يحذف حالة المعاملة الجارية من قاعدة البيانات.
     */
    @Override
    protected void remove() {
        repository.delete(editing.getId());
    }

    /**
     * يحدد ما إذا كانت هناك حالة معاملة محفوظة حالياً في الفورم.
     *
     * @return {@code true} إذا كان للسجل معرّف محفوظ
     */
    @Override
    protected boolean hasRecord() {
        return editing.getId() != null;
    }

    /**
     * يحمّل حالة معاملة محددة من شاشة العرض إلى فورم الإدخال.
     *
     * @param item العنصر المحدد، ويُتوقع أن يكون من نوع {@link TransactionStatus}
     */
    @Override
    protected void loadSelected(Object item) {
        if (item instanceof TransactionStatus) {
            editing = (TransactionStatus) item;
            nameField.setText(editing.getName());
        }
    }

    /**
     * يُنشئ نص الطباعة لبيانات حالة المعاملة الحالية.
     *
     * @return نص يمثل بيانات الحالة للطباعة
     */
    @Override
    protected String printContent() {
        return "رقم الحالة: " + editing.getId() + "\nاسم الحالة: " + editing.getName();
    }

    /**
     * يُرجع مسار ملف FXML الخاص بفورم إدخال حالة المعاملة.
     *
     * @return مسار مورد FXML لفورم الإدخال
     */
    @Override
    protected String entryFxml() {
        return FxmlResources.STATUS_ENTRY;
    }

    /**
     * يُرجع نوع متحكم الإدخال لهذا الفورم.
     *
     * @return صنف متحكم إدخال حالة المعاملة
     */
    @Override
    protected Class<? extends MasterController> entryControllerType() {
        return StatusEntryController.class;
    }

    /**
     * يُرجع مسار ملف FXML الخاص بشاشة عرض حالات المعاملة.
     *
     * @return مسار مورد FXML لشاشة العرض
     */
    @Override
    protected String displayFxml() {
        return FxmlResources.DISPLAY_FORM;
    }

    /**
     * يُرجع نوع متحكم العرض المرتبط بحالات المعاملة.
     *
     * @return صنف متحكم عرض حالات المعاملة
     */
    @Override
    protected Class<? extends MasterListController> displayControllerType() {
        return StatusDisplayController.class;
    }
}
