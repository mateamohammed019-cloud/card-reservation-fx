package com.advanced.cardreservation.controllers;

import com.advanced.cardreservation.core.MasterListController;
import com.advanced.cardreservation.models.Bank;
import com.advanced.cardreservation.repositories.BankRepository;

import java.util.List;

/**
 * فورم عرض المصارف: يرث الشكل الموحّد من MasterListController.
 * <p>
 * يعرض قائمة المصارف في جدول موحّد عبر {@link MasterListController} مع دعم
 * التحديد والانتقال إلى فورم الإدخال. يُنشئ JavaFX مثيلاً افتراضياً من هذا
 * المتحكم عند تحميل ملف FXML.
 * </p>
 */
public class BankDisplayController extends MasterListController {

    /**
     * ينشئ متحكم عرض البنوك؛ تستخدمه JavaFX عند تحميل ملف FXML.
     */
    public BankDisplayController() { }

    private final BankRepository repository = new BankRepository();

    /**
     * يُرجع عنوان الشاشة المعروض في أعلى فورم عرض المصارف.
     *
     * @return عنوان شاشة عرض المصارف
     */
    @Override
    protected String getTitle() {
        return "عرض المصارف الليبية";
    }

    /**
     * يحدّد أعمدة جدول المصارف المعروضة للمستخدم.
     *
     * @return مصفوفة تعريفات الأعمدة بصيغة {@code العنوان|الخاصية|العرض}
     */
    @Override
    protected String[] columns() {
        return new String[]{
                "رقم المصرف|id|100",
                "اسم المصرف|bankName|220",
                "عدد الحجوزات|reservationsCount|140",
                "تاريخ الإضافة|createdAt|160"
        };
    }

    /**
     * يجلب جميع سجلات المصارف من المستودع لعرضها في الجدول.
     *
     * @return قائمة كائنات المصارف
     */
    @Override
    protected List<?> fetchRows() {
        return repository.findAll();
    }

}
