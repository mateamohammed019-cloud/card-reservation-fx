package com.advanced.cardreservation.controllers;

import com.advanced.cardreservation.core.FxmlResources;
import com.advanced.cardreservation.core.MasterController;
import com.advanced.cardreservation.core.MasterListController;
import com.advanced.cardreservation.models.Customer;
import com.advanced.cardreservation.repositories.CustomerRepository;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class CustomerEntryController extends MasterController {
    @FXML private TextField fullNameField;
    @FXML private TextField personalPhoneField;
    @FXML private TextField systemPhoneField;
    private final CustomerRepository repository = new CustomerRepository();
    private Customer editing = new Customer();
    @Override protected String getTitle() { return editing.isNew() ? "زبون جديد" : "تعديل بيانات الزبون"; }
    @Override protected void onAttach(Object... params) {
        if (params.length > 0 && params[0] instanceof Customer) editing = (Customer) params[0];
    }
    @Override protected void refresh() { if (editing.getId() != null) fillForm(); }
    @Override protected void clearFields() { editing = new Customer(); fullNameField.clear(); personalPhoneField.clear(); systemPhoneField.clear(); }
    @Override protected boolean validateForm() {
        if (trimToNull(fullNameField.getText()) == null) { warn("اسم الزبون مطلوب."); return false; }
        return true;
    }
    @Override protected void collectForm() {
        editing.setFullName(fullNameField.getText().trim());
        editing.setPersonalPhone(trimToNull(personalPhoneField.getText()));
        editing.setSystemPhone(trimToNull(systemPhoneField.getText()));
    }
    @Override protected void persist() { repository.save(editing); }
    @Override protected void remove() { repository.delete(editing.getId()); }
    @Override protected boolean hasRecord() { return editing.getId() != null; }
    @Override protected void loadSelected(Object item) { if (item instanceof Customer) { editing = (Customer) item; fillForm(); } }
    @Override protected String printContent() {
        return "رقم الزبون: " + editing.getId() + "\nالاسم: " + editing.getFullName()
                + "\nالهاتف الشخصي: " + safe(editing.getPersonalPhone())
                + "\nهاتف المنظومة: " + safe(editing.getSystemPhone());
    }
    @Override protected String entryFxml() { return FxmlResources.CUSTOMER_ENTRY; }
    @Override protected Class<? extends MasterController> entryControllerType() { return CustomerEntryController.class; }
    @Override protected String displayFxml() { return FxmlResources.DISPLAY_FORM; }
    @Override protected Class<? extends MasterListController> displayControllerType() { return CustomerDisplayController.class; }
    private void fillForm() {
        fullNameField.setText(editing.getFullName()); personalPhoneField.setText(editing.getPersonalPhone()); systemPhoneField.setText(editing.getSystemPhone());
    }
    private static String safe(String s) { return s == null || s.isBlank() ? "-" : s; }
}
