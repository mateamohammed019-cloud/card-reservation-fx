package com.advanced.cardreservation.controllers;

import com.advanced.cardreservation.core.FxmlResources;
import com.advanced.cardreservation.core.MasterController;
import com.advanced.cardreservation.core.MasterListController;
import com.advanced.cardreservation.models.Bank;
import com.advanced.cardreservation.models.Customer;
import com.advanced.cardreservation.models.CustomerBankAccount;
import com.advanced.cardreservation.repositories.BankRepository;
import com.advanced.cardreservation.repositories.CustomerBankAccountRepository;
import com.advanced.cardreservation.repositories.CustomerRepository;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import java.util.List;

public class CustomerBankAccountEntryController extends MasterController {
    @FXML private ComboBox<Customer> customerCombo;
    @FXML private ComboBox<Bank> bankCombo;
    @FXML private TextField accountNumberField;
    private final CustomerBankAccountRepository repository = new CustomerBankAccountRepository();
    private final CustomerRepository customerRepository = new CustomerRepository();
    private final BankRepository bankRepository = new BankRepository();
    private CustomerBankAccount editing = new CustomerBankAccount();
    @Override protected String getTitle() { return editing.isNew() ? "حساب مصرفي لزبون" : "تعديل حساب الزبون"; }
    @Override protected void onAttach(Object... params) {
        List<Customer> customers = customerRepository.findAll();
        customerCombo.setItems(javafx.collections.FXCollections.observableArrayList(customers));
        List<Bank> banks = bankRepository.findAll();
        bankCombo.setItems(javafx.collections.FXCollections.observableArrayList(banks));
        if (params.length > 0 && params[0] instanceof CustomerBankAccount) editing = (CustomerBankAccount) params[0];
    }
    @Override protected void refresh() { if (editing.getId() != null) fillForm(); }
    @Override protected void clearFields() { editing = new CustomerBankAccount(); customerCombo.getSelectionModel().clearSelection(); bankCombo.getSelectionModel().clearSelection(); accountNumberField.clear(); }
    @Override protected boolean validateForm() {
        if (customerCombo.getValue() == null || bankCombo.getValue() == null || trimToNull(accountNumberField.getText()) == null) {
            warn("اختر الزبون والمصرف وأدخل رقم الحساب."); return false;
        }
        return true;
    }
    @Override protected void collectForm() {
        editing.setCustomerId(customerCombo.getValue().getId()); editing.setBankId(bankCombo.getValue().getId());
        editing.setAccountNumber(accountNumberField.getText().trim());
    }
    @Override protected void persist() { repository.save(editing); }
    @Override protected void remove() { repository.delete(editing.getId()); }
    @Override protected boolean hasRecord() { return editing.getId() != null; }
    @Override protected void loadSelected(Object item) { if (item instanceof CustomerBankAccount) { editing = (CustomerBankAccount) item; fillForm(); } }
    @Override protected String printContent() { return "الزبون: " + editing.getCustomerName() + "\nالمصرف: " + editing.getBankName() + "\nرقم الحساب: " + editing.getAccountNumber(); }
    @Override protected String entryFxml() { return FxmlResources.CUSTOMER_BANK_ACCOUNT_ENTRY; }
    @Override protected Class<? extends MasterController> entryControllerType() { return CustomerBankAccountEntryController.class; }
    @Override protected String displayFxml() { return FxmlResources.DISPLAY_FORM; }
    @Override protected Class<? extends MasterListController> displayControllerType() { return CustomerBankAccountDisplayController.class; }
    private void fillForm() {
        for (Customer c : customerCombo.getItems()) if (c.getId().equals(editing.getCustomerId())) customerCombo.setValue(c);
        for (Bank b : bankCombo.getItems()) if (b.getId().equals(editing.getBankId())) bankCombo.setValue(b);
        accountNumberField.setText(editing.getAccountNumber());
    }
}
