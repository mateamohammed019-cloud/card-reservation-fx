package com.advanced.cardreservation.controllers;

import com.advanced.cardreservation.core.MasterListController;
import com.advanced.cardreservation.repositories.ReservationTypeRepository;

import java.util.List;

/**
 * فورم عرض أنواع الحجز بالشكل الموحّد.
 * <p>
 * يعرض قائمة أنواع الحجوزات المعرفة في النظام ضمن جدول موحّد، لتمكين المستخدم
 * من مراجعتها واختيار نوع للتعديل من شاشة الإدخال. يُنشئ JavaFX مثيلاً
 * افتراضياً من هذا المتحكم عند تحميل ملف FXML.
 * </p>
 */
public class ReservationTypeDisplayController extends MasterListController {

    /**
     * ينشئ متحكم عرض أنواع الحجوزات؛ تستخدمه JavaFX عند تحميل ملف FXML.
     */
    public ReservationTypeDisplayController() { }

    private final ReservationTypeRepository repository = new ReservationTypeRepository();

    /**
     * يُرجع عنوان شاشة عرض أنواع الحجز.
     *
     * @return عنوان شاشة العرض
     */
    @Override
    protected String getTitle() {
        return "عرض أنواع الحجز";
    }

    /**
     * يحدّد أعمدة جدول أنواع الحجز.
     *
     * @return مصفوفة تعريفات الأعمدة بصيغة {@code العنوان|الخاصية|العرض}
     */
    @Override
    protected String[] columns() {
        return new String[]{
                "رقم النوع|id|140",
                "اسم النوع|name|320"
        };
    }

    /**
     * يجلب جميع أنواع الحجز من المستودع لعرضها في الجدول.
     *
     * @return قائمة سجلات أنواع الحجز
     */
    @Override
    protected List<?> fetchRows() {
        return repository.findAll();
    }
}
