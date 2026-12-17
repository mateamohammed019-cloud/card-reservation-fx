package com.advanced.cardreservation.controllers;

import com.advanced.cardreservation.core.FxmlResources;
import com.advanced.cardreservation.core.MasterController;
import com.advanced.cardreservation.core.MasterListController;
import com.advanced.cardreservation.models.Referrer;
import com.advanced.cardreservation.repositories.ReferrerRepository;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

/** فورم إدخال المحيل؛ الأزرار موروثة من MasterController. */
public class ReferrerEntryController extends MasterController {

    @FXML private TextField fullNameField;
    @FXML private TextField phoneField;
    @FXML private TextField notesField;

    private final ReferrerRepository repository = new ReferrerRepository();
    private Referrer editing = new Referrer();

    @Override
    protected String getTitle() {
        return editing.isNew() ? "محيل جديد" : "تعديل بيانات المحيل";
    }

    @Override
    protected void onAttach(Object... params) {
        if (params.length > 0 && params[0] instanceof Referrer) {
            editing = (Referrer) params[0];
        }
    }

    @Override
    protected void refresh() {
        if (editing.getId() != null) {
            fillForm();
        }
    }

    @Override
    protected void clearFields() {
        editing = new Referrer();
        fullNameField.clear();
        phoneField.clear();
        notesField.clear();
    }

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

    @Override
    protected void collectForm() {
        editing.setFullName(fullNameField.getText().trim());
        editing.setPhone(phoneField.getText().trim());
        editing.setNotes(trimToNull(notesField.getText()));
    }

    @Override
    protected void persist() {
        repository.save(editing);
    }

    @Override
    protected void remove() {
        repository.delete(editing.getId());
    }

    @Override
    protected boolean hasRecord() {
        return editing.getId() != null;
    }

    @Override
    protected void loadSelected(Object item) {
        if (item instanceof Referrer) {
            editing = (Referrer) item;
            fillForm();
        }
    }

    @Override
    protected String printContent() {
        return "رقم المحيل: " + editing.getId() + "\n"
                + "الاسم: " + editing.getFullName() + "\n"
                + "رقم الهاتف: " + editing.getPhone() + "\n"
                + "ملاحظات: " + (editing.getNotes() == null ? "-" : editing.getNotes());
    }

    @Override
    protected String entryFxml() {
        return FxmlResources.REFERRER_ENTRY;
    }

    @Override
    protected Class<? extends MasterController> entryControllerType() {
        return ReferrerEntryController.class;
    }

    @Override
    protected String displayFxml() {
        return FxmlResources.DISPLAY_FORM;
    }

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
