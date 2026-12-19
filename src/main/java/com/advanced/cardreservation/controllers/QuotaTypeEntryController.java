package com.advanced.cardreservation.controllers;

import com.advanced.cardreservation.core.FxmlResources;
import com.advanced.cardreservation.core.MasterController;
import com.advanced.cardreservation.core.MasterListController;
import com.advanced.cardreservation.models.QuotaType;
import com.advanced.cardreservation.repositories.QuotaTypeRepository;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import java.util.List;

/**
 * متحكم فورم إدخال نوع الحصة.
 * <p>
 * يدير إضافة وتعديل وحذف أنواع الحصص (السنة، رقم الحصة، الفئة المستفيدة)
 * المستخدمة عند تسجيل الحجوزات. يُنشئ JavaFX مثيلاً افتراضياً من هذا المتحكم
 * عند تحميل ملف FXML.
 * </p>
 */
public class QuotaTypeEntryController extends MasterController {

    /**
     * ينشئ متحكم إدخال نوع الحصة؛ تستخدمه JavaFX عند تحميل ملف FXML.
     */
    public QuotaTypeEntryController() { }
    @FXML private TextField yearField;
    @FXML private ComboBox<Integer> numberCombo;
    @FXML private ComboBox<String> categoryCombo;
    private final QuotaTypeRepository repository = new QuotaTypeRepository();
    private QuotaType editing = new QuotaType();

    /**
     * يُرجع عنوان الفورم بحسب وضع الإضافة أو التعديل.
     *
     * @return عنوان فورم نوع الحصة
     */
    @Override protected String getTitle() { return editing.isNew() ? "نوع حصة جديد" : "تعديل نوع الحصة"; }

    /**
     * يستقبل كائن نوع الحصة المطلوب تعديله عند فتح الفورم.
     *
     * @param params معاملات اختيارية؛ أول عنصر قد يكون {@link QuotaType} للتعديل
     */
    @Override protected void onAttach(Object... params) { if (params.length > 0 && params[0] instanceof QuotaType) editing = (QuotaType) params[0]; }

    /**
     * يهيّئ خيارات القوائم ويعبئ الحقول عند تعديل سجل موجود.
     */
    @Override protected void refresh() {
        numberCombo.getItems().setAll(1, 2);
        categoryCombo.getItems().setAll("أغراض شخصية", "أرباب أسر");
        if (editing.getId() != null) fillForm();
    }

    /**
     * يمسح الحقول ويعيد تهيئة نموذج نوع الحصة إلى وضع إضافة جديد.
     */
    @Override protected void clearFields() { editing = new QuotaType(); yearField.clear(); numberCombo.getSelectionModel().clearSelection(); categoryCombo.getSelectionModel().clearSelection(); }

    /**
     * يتحقق من صحة السنة واكتمال اختيار رقم الحصة والفئة.
     *
     * @return {@code true} إذا كانت البيانات صالحة، وإلا {@code false}
     */
    @Override protected boolean validateForm() {
        try { int year = Integer.parseInt(yearField.getText().trim()); if (year < 2000 || year > 9999) throw new NumberFormatException(); }
        catch (RuntimeException ex) { warn("أدخل سنة صحيحة."); return false; }
        if (numberCombo.getValue() == null || categoryCombo.getValue() == null) { warn("اختر رقم الحصة والفئة المستفيدة."); return false; }
        return true;
    }

    /**
     * يجمع قيم الحقول من الواجهة إلى كائن نوع الحصة الجاري.
     */
    @Override protected void collectForm() { editing.setYear(Integer.parseInt(yearField.getText().trim())); editing.setNumber(numberCombo.getValue()); editing.setBeneficiaryCategory(categoryCombo.getValue()); }

    /**
     * يحفظ نوع الحصة الجاري عبر المستودع.
     */
    @Override protected void persist() { repository.save(editing); }

    /**
     * يحذف نوع الحصة الجاري من قاعدة البيانات.
     */
    @Override protected void remove() { repository.delete(editing.getId()); }

    /**
     * يحدد ما إذا كان هناك نوع حصة محفوظ حالياً.
     *
     * @return {@code true} إذا كان للسجل معرّف محفوظ
     */
    @Override protected boolean hasRecord() { return editing.getId() != null; }

    /**
     * يحمّل نوع حصة محدداً من شاشة العرض إلى فورم الإدخال.
     *
     * @param item العنصر المحدد، ويُتوقع أن يكون من نوع {@link QuotaType}
     */
    @Override protected void loadSelected(Object item) { if (item instanceof QuotaType) { editing = (QuotaType) item; fillForm(); } }

    /**
     * يُنشئ نص الطباعة لنوع الحصة الحالي.
     *
     * @return نص يمثل نوع الحصة للطباعة
     */
    @Override protected String printContent() { return "نوع الحصة: " + editing.getDisplayName(); }

    /**
     * يُرجع مسار ملف FXML الخاص بفورم إدخال نوع الحصة.
     *
     * @return مسار مورد FXML لفورم الإدخال
     */
    @Override protected String entryFxml() { return FxmlResources.QUOTA_TYPE_ENTRY; }

    /**
     * يُرجع نوع متحكم الإدخال لهذا الفورم.
     *
     * @return صنف متحكم إدخال نوع الحصة
     */
    @Override protected Class<? extends MasterController> entryControllerType() { return QuotaTypeEntryController.class; }

    /**
     * يُرجع مسار ملف FXML الخاص بشاشة عرض أنواع الحصص.
     *
     * @return مسار مورد FXML لشاشة العرض
     */
    @Override protected String displayFxml() { return FxmlResources.DISPLAY_FORM; }

    /**
     * يُرجع نوع متحكم العرض المرتبط بأنواع الحصص.
     *
     * @return صنف متحكم عرض أنواع الحصص
     */
    @Override protected Class<? extends MasterListController> displayControllerType() { return QuotaTypeDisplayController.class; }

    private void fillForm() { yearField.setText(String.valueOf(editing.getYear())); numberCombo.setValue(editing.getNumber()); categoryCombo.setValue(editing.getBeneficiaryCategory()); }
}
