package com.advanced.cardreservation.controllers;

import com.advanced.cardreservation.core.MasterListController;
import com.advanced.cardreservation.models.TransactionStatus;
import com.advanced.cardreservation.repositories.TransactionStatusRepository;

import java.util.List;

/** فورم عرض حالات المعاملة بالشكل الموحّد. */
public class StatusDisplayController extends MasterListController {

    private final TransactionStatusRepository repository = new TransactionStatusRepository();

    @Override
    protected String getTitle() {
        return "عرض حالات المعاملة";
    }

    @Override
    protected String[] columns() {
        return new String[]{
                "رقم الحالة|id|140",
                "اسم الحالة|name|320"
        };
    }

    @Override
    protected List<?> fetchRows() {
        return repository.findAll();
    }

    @Override
    protected String rowStyle(Object item, int index) {
        if (item instanceof TransactionStatus) {
            String name = ((TransactionStatus) item).getName();
            if ("تم التنفيذ".equals(name)) {
                return "-fx-background-color: #dcfce7;";
            }
            if ("ملغية".equals(name)) {
                return "-fx-background-color: #fee2e2;";
            }
        }
        return super.rowStyle(item, index);
    }
}
