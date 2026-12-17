package com.advanced.cardreservation.controllers;

import com.advanced.cardreservation.core.MasterListController;
import com.advanced.cardreservation.repositories.CustomerBankAccountRepository;
import java.util.List;

public class CustomerBankAccountDisplayController extends MasterListController {
    private final CustomerBankAccountRepository repository = new CustomerBankAccountRepository();
    @Override protected String getTitle() { return "حسابات الزبائن بالمصارف"; }
    @Override protected String[] columns() { return new String[]{"رقم|id|90", "الزبون|customerName|220", "المصرف|bankName|220", "رقم الحساب|accountNumber|200", "عدد الحجوزات|reservationsCount|140", "تاريخ الإضافة|createdAt|170"}; }
    @Override protected List<?> fetchRows() { return repository.findAll(); }
}
