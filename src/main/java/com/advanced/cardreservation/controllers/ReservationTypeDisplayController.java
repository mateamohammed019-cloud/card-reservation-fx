package com.advanced.cardreservation.controllers;

import com.advanced.cardreservation.core.MasterListController;
import com.advanced.cardreservation.repositories.ReservationTypeRepository;

import java.util.List;

/** فورم عرض أنواع الحجز بالشكل الموحّد. */
public class ReservationTypeDisplayController extends MasterListController {

    private final ReservationTypeRepository repository = new ReservationTypeRepository();

    @Override
    protected String getTitle() {
        return "عرض أنواع الحجز";
    }

    @Override
    protected String[] columns() {
        return new String[]{
                "رقم النوع|id|140",
                "اسم النوع|name|320"
        };
    }

    @Override
    protected List<?> fetchRows() {
        return repository.findAll();
    }
}
