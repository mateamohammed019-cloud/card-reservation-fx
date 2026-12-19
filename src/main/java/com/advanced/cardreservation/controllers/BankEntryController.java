package com.advanced.cardreservation.controllers;

import com.advanced.cardreservation.core.FxmlResources;
import com.advanced.cardreservation.core.MasterController;
import com.advanced.cardreservation.core.MasterListController;
import com.advanced.cardreservation.models.Bank;
import com.advanced.cardreservation.repositories.BankRepository;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

/**
 * شاشة تعريف المصرف فقط؛ القيم المالية تسجل على الحجز.
 * <p>
 * يدير إنشاء وتعديل وحذف وعرض بيانات المصرف، بينما تُسجَّل القيم المالية على
 * الحجوزات نفسها. يرث سلوك الأزرار المشتركة من {@link MasterController}.
 * يُنشئ JavaFX مثيلاً افتراضياً من هذا المتحكم عند تحميل ملف FXML.
 * </p>
 */
public class BankEntryController extends MasterController {

    /**
     * ينشئ متحكم إدخال البنك؛ تستخدمه JavaFX عند تحميل ملف FXML.
     */
    public BankEntryController() { }
    @FXML private TextField bankNameField;
    @FXML private TextField notesField;
    private final BankRepository repository = new BankRepository();
    private Bank editing = new Bank();

    /**
     * يُرجع عنوان الفورم بحسب وضع الإضافة أو التعديل.
     *
     * @return عنوان فورم المصرف
     */
    @Override protected String getTitle() { return editing.isNew() ? "مصرف جديد" : "تعديل بيانات المصرف"; }

    /**
     * يستقبل كائن المصرف المطلوب تعديله عند فتح الفورم من شاشة العرض.
     *
     * @param params معاملات اختيارية؛ أول عنصر قد يكون {@link Bank} للتعديل
     */
    @Override protected void onAttach(Object... params) { if (params.length > 0 && params[0] instanceof Bank) editing = (Bank) params[0]; }

    /**
     * يحدّث حالة الفورم بعد الإرفاق بتحميل بيانات السجل الجاري إن وُجد.
     */
    @Override protected void refresh() { if (editing.getId() != null) fillForm(); }

    /**
     * يمسح حقول الإدخال ويعيد تهيئة كائن المصرف إلى سجل جديد.
     */
    @Override protected void clearFields() { editing = new Bank(); bankNameField.clear(); notesField.clear(); }

    /**
     * يتحقق من صحة بيانات المصرف قبل الحفظ.
     *
     * @return {@code true} إذا كانت البيانات صالحة، وإلا {@code false}
     */
    @Override protected boolean validateForm() {
        if (trimToNull(bankNameField.getText()) == null) { warn("اسم المصرف مطلوب."); return false; }
        return true;
    }

    /**
     * يجمع قيم الحقول من واجهة الإدخال إلى كائن المصرف الجاري.
     */
    @Override protected void collectForm() { editing.setBankName(bankNameField.getText().trim()); editing.setNotes(trimToNull(notesField.getText())); }

    /**
     * يحفظ المصرف الجاري (إضافة أو تعديل) عبر المستودع.
     */
    @Override protected void persist() { repository.save(editing); }

    /**
     * يحذف المصرف الجاري من قاعدة البيانات.
     */
    @Override protected void remove() { repository.delete(editing.getId()); }

    /**
     * يحدد ما إذا كان هناك سجل مصرف محفوظ حالياً.
     *
     * @return {@code true} إذا كان السجل موجوداً وله معرّف
     */
    @Override protected boolean hasRecord() { return editing.getId() != null; }

    /**
     * يحمّل سجلاً محدداً من شاشة العرض إلى فورم الإدخال.
     *
     * @param item العنصر المحدد، ويُتوقع أن يكون من نوع {@link Bank}
     */
    @Override protected void loadSelected(Object item) { if (item instanceof Bank) { editing = (Bank) item; fillForm(); } }

    /**
     * يُنشئ النص المستخدم عند الطباعة لسجل المصرف الحالي.
     *
     * @return نص طباعة بيانات المصرف
     */
    @Override protected String printContent() { return "اسم المصرف: " + editing.getBankName() + "\nملاحظات: " + (editing.getNotes() == null ? "-" : editing.getNotes()); }

    /**
     * يُرجع مسار ملف FXML الخاص بفورم إدخال المصرف.
     *
     * @return مسار مورد FXML لفورم الإدخال
     */
    @Override protected String entryFxml() { return FxmlResources.BANK_ENTRY; }

    /**
     * يُرجع نوع متحكم الإدخال المستخدم عند إعادة فتح الفورم.
     *
     * @return صنف متحكم إدخال المصرف
     */
    @Override protected Class<? extends MasterController> entryControllerType() { return BankEntryController.class; }

    /**
     * يُرجع مسار ملف FXML الخاص بشاشة عرض المصارف.
     *
     * @return مسار مورد FXML لشاشة العرض
     */
    @Override protected String displayFxml() { return FxmlResources.DISPLAY_FORM; }

    /**
     * يُرجع نوع متحكم العرض المرتبط بفورم المصرف.
     *
     * @return صنف متحكم عرض المصارف
     */
    @Override protected Class<? extends MasterListController> displayControllerType() { return BankDisplayController.class; }

    private void fillForm() { bankNameField.setText(editing.getBankName()); notesField.setText(editing.getNotes()); }
}
