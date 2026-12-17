package com.advanced.cardreservation.controllers;

import com.advanced.cardreservation.core.MasterListController;
import com.advanced.cardreservation.repositories.CustomerRepository;
import java.util.List;

public class CustomerDisplayController extends MasterListController {
    private final CustomerRepository repository = new CustomerRepository();
    @Override protected String getTitle() { return "عرض الزبائن"; }
    @Override protected String[] columns() {
        return new String[]{"رقم الزبون|id|100", "الاسم|fullName|220", "الهاتف الشخصي|personalPhone|170",
                "هاتف المنظومة|systemPhone|170", "عدد الحجوزات|reservationsCount|140", "تاريخ الإضافة|createdAt|170"};
    }
    @Override protected List<?> fetchRows() { return repository.findAll(); }
}
