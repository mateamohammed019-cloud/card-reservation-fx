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

public class QuotaTypeEntryController extends MasterController {
    @FXML private TextField yearField;
    @FXML private ComboBox<Integer> numberCombo;
    @FXML private ComboBox<String> categoryCombo;
    private final QuotaTypeRepository repository = new QuotaTypeRepository();
    private QuotaType editing = new QuotaType();
    @Override protected String getTitle() { return editing.isNew() ? "نوع حصة جديد" : "تعديل نوع الحصة"; }
    @Override protected void onAttach(Object... params) { if (params.length > 0 && params[0] instanceof QuotaType) editing = (QuotaType) params[0]; }
    @Override protected void refresh() {
        numberCombo.getItems().setAll(1, 2);
        categoryCombo.getItems().setAll("أغراض شخصية", "أرباب أسر");
        if (editing.getId() != null) fillForm();
    }
    @Override protected void clearFields() { editing = new QuotaType(); yearField.clear(); numberCombo.getSelectionModel().clearSelection(); categoryCombo.getSelectionModel().clearSelection(); }
    @Override protected boolean validateForm() {
        try { int year = Integer.parseInt(yearField.getText().trim()); if (year < 2000 || year > 9999) throw new NumberFormatException(); }
        catch (RuntimeException ex) { warn("أدخل سنة صحيحة."); return false; }
        if (numberCombo.getValue() == null || categoryCombo.getValue() == null) { warn("اختر رقم الحصة والفئة المستفيدة."); return false; }
        return true;
    }
    @Override protected void collectForm() { editing.setYear(Integer.parseInt(yearField.getText().trim())); editing.setNumber(numberCombo.getValue()); editing.setBeneficiaryCategory(categoryCombo.getValue()); }
    @Override protected void persist() { repository.save(editing); }
    @Override protected void remove() { repository.delete(editing.getId()); }
    @Override protected boolean hasRecord() { return editing.getId() != null; }
    @Override protected void loadSelected(Object item) { if (item instanceof QuotaType) { editing = (QuotaType) item; fillForm(); } }
    @Override protected String printContent() { return "نوع الحصة: " + editing.getDisplayName(); }
    @Override protected String entryFxml() { return FxmlResources.QUOTA_TYPE_ENTRY; }
    @Override protected Class<? extends MasterController> entryControllerType() { return QuotaTypeEntryController.class; }
    @Override protected String displayFxml() { return FxmlResources.DISPLAY_FORM; }
    @Override protected Class<? extends MasterListController> displayControllerType() { return QuotaTypeDisplayController.class; }
    private void fillForm() { yearField.setText(String.valueOf(editing.getYear())); numberCombo.setValue(editing.getNumber()); categoryCombo.setValue(editing.getBeneficiaryCategory()); }
}
