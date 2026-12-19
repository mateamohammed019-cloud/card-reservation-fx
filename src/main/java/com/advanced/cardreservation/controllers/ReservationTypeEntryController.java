package com.advanced.cardreservation.controllers;

import com.advanced.cardreservation.core.FxmlResources;
import com.advanced.cardreservation.core.MasterController;
import com.advanced.cardreservation.core.MasterListController;
import com.advanced.cardreservation.models.ReservationType;
import com.advanced.cardreservation.repositories.ReservationTypeRepository;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

/**
 * فورم إدخال نوع الحجز؛ الأزرار موروثة من MasterController.
 * <p>
 * يدير إضافة وتعديل وحذف أنواع الحجوزات المستخدمة في تصنيف عمليات الحجز.
 * يرث الأزرار والسلوك المشترك من {@link MasterController}. يُنشئ JavaFX مثيلاً
 * افتراضياً من هذا المتحكم عند تحميل ملف FXML.
 * </p>
 */
public class ReservationTypeEntryController extends MasterController {

    /**
     * ينشئ متحكم إدخال نوع الحجز؛ تستخدمه JavaFX عند تحميل ملف FXML.
     */
    public ReservationTypeEntryController() { }

    @FXML private TextField nameField;

    private final ReservationTypeRepository repository = new ReservationTypeRepository();
    private ReservationType editing = new ReservationType();

    /**
     * يُرجع عنوان الفورم بحسب وضع الإضافة أو التعديل.
     *
     * @return عنوان فورم نوع الحجز
     */
    @Override
    protected String getTitle() {
        return editing.isNew() ? "نوع حجز جديد" : "تعديل نوع الحجز";
    }

    /**
     * يستقبل كائن نوع الحجز المطلوب تعديله عند فتح الفورم.
     *
     * @param params معاملات اختيارية؛ أول عنصر قد يكون {@link ReservationType} للتعديل
     */
    @Override
    protected void onAttach(Object... params) {
        if (params.length > 0 && params[0] instanceof ReservationType) {
            editing = (ReservationType) params[0];
        }
    }

    /**
     * يحدّث الفورم بتحميل بيانات نوع الحجز الجاري عند وجود سجل محفوظ.
     */
    @Override
    protected void refresh() {
        if (editing.getId() != null) {
            nameField.setText(editing.getName());
        }
    }

    /**
     * يمسح حقل الإدخال ويعيد تهيئة نموذج نوع الحجز إلى وضع إضافة جديد.
     */
    @Override
    protected void clearFields() {
        editing = new ReservationType();
        nameField.clear();
    }

    /**
     * يتحقق من صحة بيانات نوع الحجز قبل الحفظ.
     *
     * @return {@code true} إذا كان اسم النوع مُدخلاً، وإلا {@code false}
     */
    @Override
    protected boolean validateForm() {
        if (trimToNull(nameField.getText()) == null) {
            warn("اسم نوع الحجز مطلوب.");
            return false;
        }
        return true;
    }

    /**
     * يجمع قيمة اسم النوع من الواجهة إلى كائن نوع الحجز الجاري.
     */
    @Override
    protected void collectForm() {
        editing.setName(nameField.getText().trim());
    }

    /**
     * يحفظ نوع الحجز الجاري (إضافة أو تعديل) عبر المستودع.
     */
    @Override
    protected void persist() {
        repository.save(editing);
    }

    /**
     * يحذف نوع الحجز الجاري من قاعدة البيانات.
     */
    @Override
    protected void remove() {
        repository.delete(editing.getId());
    }

    /**
     * يحدد ما إذا كان هناك نوع حجز محفوظ حالياً في الفورم.
     *
     * @return {@code true} إذا كان للسجل معرّف محفوظ
     */
    @Override
    protected boolean hasRecord() {
        return editing.getId() != null;
    }

    /**
     * يحمّل نوع حجز محدداً من شاشة العرض إلى فورم الإدخال.
     *
     * @param item العنصر المحدد، ويُتوقع أن يكون من نوع {@link ReservationType}
     */
    @Override
    protected void loadSelected(Object item) {
        if (item instanceof ReservationType) {
            editing = (ReservationType) item;
            nameField.setText(editing.getName());
        }
    }

    /**
     * يُنشئ نص الطباعة لبيانات نوع الحجز الحالي.
     *
     * @return نص يمثل بيانات نوع الحجز للطباعة
     */
    @Override
    protected String printContent() {
        return "رقم النوع: " + editing.getId() + "\nاسم النوع: " + editing.getName();
    }

    /**
     * يُرجع مسار ملف FXML الخاص بفورم إدخال نوع الحجز.
     *
     * @return مسار مورد FXML لفورم الإدخال
     */
    @Override
    protected String entryFxml() {
        return FxmlResources.RESERVATION_TYPE_ENTRY;
    }

    /**
     * يُرجع نوع متحكم الإدخال لهذا الفورم.
     *
     * @return صنف متحكم إدخال نوع الحجز
     */
    @Override
    protected Class<? extends MasterController> entryControllerType() {
        return ReservationTypeEntryController.class;
    }

    /**
     * يُرجع مسار ملف FXML الخاص بشاشة عرض أنواع الحجز.
     *
     * @return مسار مورد FXML لشاشة العرض
     */
    @Override
    protected String displayFxml() {
        return FxmlResources.DISPLAY_FORM;
    }

    /**
     * يُرجع نوع متحكم العرض المرتبط بأنواع الحجز.
     *
     * @return صنف متحكم عرض أنواع الحجز
     */
    @Override
    protected Class<? extends MasterListController> displayControllerType() {
        return ReservationTypeDisplayController.class;
    }
}
