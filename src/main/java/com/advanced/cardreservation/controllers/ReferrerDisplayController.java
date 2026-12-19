package com.advanced.cardreservation.controllers;

import com.advanced.cardreservation.core.MasterListController;
import com.advanced.cardreservation.repositories.ReferrerRepository;

import java.util.List;

/**
 * فورم عرض المحيلين بالشكل الموحّد.
 * <p>
 * يعرض قائمة المحيلين في جدول موحّد مع بيانات التواصل وعدد الحجوزات المرتبطة
 * بكل محيل، ويدعم فتح السجل المحدد في فورم الإدخال. يُنشئ JavaFX مثيلاً
 * افتراضياً من هذا المتحكم عند تحميل ملف FXML.
 * </p>
 */
public class ReferrerDisplayController extends MasterListController {

    /**
     * ينشئ متحكم عرض المحيلين؛ تستخدمه JavaFX عند تحميل ملف FXML.
     */
    public ReferrerDisplayController() { }

    private final ReferrerRepository repository = new ReferrerRepository();

    /**
     * يُرجع عنوان شاشة عرض المحيلين.
     *
     * @return عنوان شاشة العرض
     */
    @Override
    protected String getTitle() {
        return "عرض المحيلين";
    }

    /**
     * يحدّد أعمدة جدول المحيلين المعروضة للمستخدم.
     *
     * @return مصفوفة تعريفات الأعمدة بصيغة {@code العنوان|الخاصية|العرض}
     */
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

    /**
     * يجلب جميع سجلات المحيلين من المستودع لعرضها في الجدول.
     *
     * @return قائمة كائنات المحيلين
     */
    @Override
    protected List<?> fetchRows() {
        return repository.findAll();
    }
}
