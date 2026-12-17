package com.advanced.cardreservation.controllers;

import com.advanced.cardreservation.core.MasterListController;
import com.advanced.cardreservation.repositories.ReferrerRepository;

import java.util.List;

/** فورم عرض المحيلين بالشكل الموحّد. */
public class ReferrerDisplayController extends MasterListController {

    private final ReferrerRepository repository = new ReferrerRepository();

    @Override
    protected String getTitle() {
        return "عرض المحيلين";
    }

    @Override
    protected String[] columns() {
        return new String[]{
                "رقم المحيل|id|110",
                "الاسم|fullName|220",
                "رقم الهاتف|phone|160",
                "عدد الحجوزات|reservationsCount|150",
                "ملاحظات|notes|250",
                "تاريخ الإضافة|createdAt|170"
        };
    }

    @Override
    protected List<?> fetchRows() {
        return repository.findAll();
    }
}
