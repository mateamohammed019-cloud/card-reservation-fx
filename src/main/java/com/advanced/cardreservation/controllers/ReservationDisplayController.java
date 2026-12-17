package com.advanced.cardreservation.controllers;

import com.advanced.cardreservation.core.MasterListController;
import com.advanced.cardreservation.models.Reservation;
import com.advanced.cardreservation.repositories.ReservationRepository;

import java.util.List;

/** فورم عرض الحجوزات: أخضر للمنفّذ، أحمر للملغي، وألوان متناوبة للباقي. */
public class ReservationDisplayController extends MasterListController {

    private final ReservationRepository repository = new ReservationRepository();

    @Override
    protected String getTitle() {
        return "عرض الحجوزات";
    }

    @Override
    protected String[] columns() {
        return new String[]{
                "رقم الحجز|id|100",
                "رقم البطاقة|cardNumber|140",
                "حامل البطاقة|holderName|180",
                "هاتف الزبون الشخصي|customerPersonalPhone|160",
                "هاتف المنظومة|customerSystemPhone|160",
                "رقم الحساب|accountNumber|160",
                "نوع الحجز|typeName|150",
                "حالة المعاملة|statusName|160",
                "نوع الحصة|quotaTypeName|220",
                "سعر الشراء|buyPrice|120",
                "سعر البيع|sellPrice|120",
                "تكلفة الشحن|shippingCost|130",
                "المحجوز بالدولار|reservedUsd|150",
                "المصرف|bankName|190",
                "المحيل|referrerName|150",
                "تاريخ الإصدار|issueDate|130",
                "تاريخ الانتهاء|expiryDate|130",
                "تاريخ الإضافة|createdAt|160"
        };
    }

    @Override
    protected List<?> fetchRows() {
        return repository.findAll();
    }

    @Override
    protected String rowStyle(Object item, int index) {
        if (item instanceof Reservation) {
            String status = ((Reservation) item).getStatusName();
            if ("ملغية".equals(status)) {
                return "-fx-background-color: #fee2e2;";
            }
            if ("تم التنفيذ".equals(status)) {
                return "-fx-background-color: #dcfce7;";
            }
        }
        return super.rowStyle(item, index);
    }
}
