package com.advanced.cardreservation.controllers;

import com.advanced.cardreservation.core.MasterListController;
import com.advanced.cardreservation.repositories.QuotaTypeRepository;
import java.util.List;

public class QuotaTypeDisplayController extends MasterListController {
    private final QuotaTypeRepository repository = new QuotaTypeRepository();
    @Override protected String getTitle() { return "عرض أنواع الحصص"; }
    @Override protected String[] columns() { return new String[]{"رقم|id|90", "السنة|year|120", "رقم الحصة|number|120", "الفئة|beneficiaryCategory|180", "عدد الحجوزات|reservationsCount|140"}; }
    @Override protected List<?> fetchRows() { return repository.findAll(); }
}
