package com.advanced.cardreservation.controllers;

import com.advanced.cardreservation.core.MasterListController;
import com.advanced.cardreservation.repositories.CustomerRepository;
import java.util.List;

/**
 * متحكم عرض الزبائن.
 * <p>
 * يعرض قائمة الزبائن المسجلين في النظام مع بيانات التواصل وعدد الحجوزات
 * المرتبطة بكل زبون، وذلك ضمن جدول موحّد من {@link MasterListController}.
 * يُنشئ JavaFX مثيلاً افتراضياً من هذا المتحكم عند تحميل ملف FXML.
 * </p>
 */
public class CustomerDisplayController extends MasterListController {

    /**
     * ينشئ متحكم عرض العملاء؛ تستخدمه JavaFX عند تحميل ملف FXML.
     */
    public CustomerDisplayController() { }
    private final CustomerRepository repository = new CustomerRepository();

    /**
     * يُرجع عنوان شاشة عرض الزبائن.
     *
     * @return عنوان شاشة العرض
     */
    @Override protected String getTitle() { return "عرض الزبائن"; }

    /**
     * يحدّد أعمدة جدول الزبائن المعروضة للمستخدم.
     *
     * @return مصفوفة تعريفات الأعمدة بصيغة {@code العنوان|الخاصية|العرض}
     */
    @Override protected String[] columns() {
        return new String[]{"رقم الزبون|id|100", "الاسم|fullName|220", "الهاتف الشخصي|personalPhone|170",
                "هاتف المنظومة|systemPhone|170", "عدد الحجوزات|reservationsCount|140", "تاريخ الإضافة|createdAt|170"};
    }

    /**
     * يجلب جميع سجلات الزبائن من المستودع لعرضها في الجدول.
     *
     * @return قائمة كائنات الزبائن
     */
    @Override protected List<?> fetchRows() { return repository.findAll(); }
}
