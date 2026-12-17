package com.advanced.cardreservation.controllers;

import com.advanced.cardreservation.core.FxmlResources;
import com.advanced.cardreservation.core.MasterController;
import com.advanced.cardreservation.core.MasterListController;
import com.advanced.cardreservation.models.Bank;
import com.advanced.cardreservation.repositories.BankRepository;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

/** شاشة تعريف المصرف فقط؛ القيم المالية تسجل على الحجز. */
public class BankEntryController extends MasterController {
    @FXML private TextField bankNameField;
    @FXML private TextField notesField;
    private final BankRepository repository = new BankRepository();
    private Bank editing = new Bank();
    @Override protected String getTitle() { return editing.isNew() ? "مصرف جديد" : "تعديل بيانات المصرف"; }
    @Override protected void onAttach(Object... params) { if (params.length > 0 && params[0] instanceof Bank) editing = (Bank) params[0]; }
    @Override protected void refresh() { if (editing.getId() != null) fillForm(); }
    @Override protected void clearFields() { editing = new Bank(); bankNameField.clear(); notesField.clear(); }
    @Override protected boolean validateForm() {
        if (trimToNull(bankNameField.getText()) == null) { warn("اسم المصرف مطلوب."); return false; }
        return true;
    }
    @Override protected void collectForm() { editing.setBankName(bankNameField.getText().trim()); editing.setNotes(trimToNull(notesField.getText())); }
    @Override protected void persist() { repository.save(editing); }
    @Override protected void remove() { repository.delete(editing.getId()); }
    @Override protected boolean hasRecord() { return editing.getId() != null; }
    @Override protected void loadSelected(Object item) { if (item instanceof Bank) { editing = (Bank) item; fillForm(); } }
    @Override protected String printContent() { return "اسم المصرف: " + editing.getBankName() + "\nملاحظات: " + (editing.getNotes() == null ? "-" : editing.getNotes()); }
    @Override protected String entryFxml() { return FxmlResources.BANK_ENTRY; }
    @Override protected Class<? extends MasterController> entryControllerType() { return BankEntryController.class; }
    @Override protected String displayFxml() { return FxmlResources.DISPLAY_FORM; }
    @Override protected Class<? extends MasterListController> displayControllerType() { return BankDisplayController.class; }
    private void fillForm() { bankNameField.setText(editing.getBankName()); notesField.setText(editing.getNotes()); }
}
