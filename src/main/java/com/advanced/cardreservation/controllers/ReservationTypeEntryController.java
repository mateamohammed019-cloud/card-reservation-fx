package com.advanced.cardreservation.controllers;

import com.advanced.cardreservation.core.FxmlResources;
import com.advanced.cardreservation.core.MasterController;
import com.advanced.cardreservation.core.MasterListController;
import com.advanced.cardreservation.models.ReservationType;
import com.advanced.cardreservation.repositories.ReservationTypeRepository;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

/** فورم إدخال نوع الحجز؛ الأزرار موروثة من MasterController. */
public class ReservationTypeEntryController extends MasterController {

    @FXML private TextField nameField;

    private final ReservationTypeRepository repository = new ReservationTypeRepository();
    private ReservationType editing = new ReservationType();

    @Override
    protected String getTitle() {
        return editing.isNew() ? "نوع حجز جديد" : "تعديل نوع الحجز";
    }

    @Override
    protected void onAttach(Object... params) {
        if (params.length > 0 && params[0] instanceof ReservationType) {
            editing = (ReservationType) params[0];
        }
    }

    @Override
    protected void refresh() {
        if (editing.getId() != null) {
            nameField.setText(editing.getName());
        }
    }

    @Override
    protected void clearFields() {
        editing = new ReservationType();
        nameField.clear();
    }

    @Override
    protected boolean validateForm() {
        if (trimToNull(nameField.getText()) == null) {
            warn("اسم نوع الحجز مطلوب.");
            return false;
        }
        return true;
    }

    @Override
    protected void collectForm() {
        editing.setName(nameField.getText().trim());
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
        if (item instanceof ReservationType) {
            editing = (ReservationType) item;
            nameField.setText(editing.getName());
        }
    }

    @Override
    protected String printContent() {
        return "رقم النوع: " + editing.getId() + "\nاسم النوع: " + editing.getName();
    }

    @Override
    protected String entryFxml() {
        return FxmlResources.RESERVATION_TYPE_ENTRY;
    }

    @Override
    protected Class<? extends MasterController> entryControllerType() {
        return ReservationTypeEntryController.class;
    }

    @Override
    protected String displayFxml() {
        return FxmlResources.DISPLAY_FORM;
    }

    @Override
    protected Class<? extends MasterListController> displayControllerType() {
        return ReservationTypeDisplayController.class;
    }
}
