package com.advanced.cardreservation.controllers;

import com.advanced.cardreservation.core.MasterListController;
import com.advanced.cardreservation.models.Bank;
import com.advanced.cardreservation.repositories.BankRepository;

import java.util.List;

/** فورم عرض المصارف: يرث الشكل الموحّد من MasterListController. */
public class BankDisplayController extends MasterListController {

    private final BankRepository repository = new BankRepository();

    @Override
    protected String getTitle() {
        return "عرض المصارف الليبية";
    }

    @Override
    protected String[] columns() {
        return new String[]{
                "رقم المصرف|id|100",
                "اسم المصرف|bankName|220",
                "عدد الحجوزات|reservationsCount|140",
                "تاريخ الإضافة|createdAt|160"
        };
    }

    @Override
    protected List<?> fetchRows() {
        return repository.findAll();
    }

}
