package com.advanced.cardreservation.controllers;

import com.advanced.cardreservation.core.MasterListController;
import com.advanced.cardreservation.repositories.QuotaTypeRepository;
import java.util.List;

/**
 * متحكم عرض أنواع الحصص.
 * <p>
 * يعرض جدول أنواع الحصص (السنة، رقم الحصة، الفئة المستفيدة) مع عدد الحجوزات
 * المرتبطة بكل نوع، ضمن شاشة العرض الموحدة. يُنشئ JavaFX مثيلاً افتراضياً من
 * هذا المتحكم عند تحميل ملف FXML.
 * </p>
 */
public class QuotaTypeDisplayController extends MasterListController {

    /**
     * ينشئ متحكم عرض أنواع الحصص؛ تستخدمه JavaFX عند تحميل ملف FXML.
     */
    public QuotaTypeDisplayController() { }
    private final QuotaTypeRepository repository = new QuotaTypeRepository();

    /**
     * يُرجع عنوان شاشة عرض أنواع الحصص.
     *
     * @return عنوان شاشة العرض
     */
    @Override protected String getTitle() { return "عرض أنواع الحصص"; }

    /**
     * يحدّد أعمدة جدول أنواع الحصص.
     *
     * @return مصفوفة تعريفات الأعمدة بصيغة {@code العنوان|الخاصية|العرض}
     */
    @Override protected String[] columns() { return new String[]{"رقم|id|90", "السنة|year|120", "رقم الحصة|number|120", "الفئة|beneficiaryCategory|180", "عدد الحجوزات|reservationsCount|140"}; }

    /**
     * يجلب جميع أنواع الحصص من المستودع لعرضها في الجدول.
     *
     * @return قائمة سجلات أنواع الحصص
     */
    @Override protected List<?> fetchRows() { return repository.findAll(); }
}
