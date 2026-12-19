package com.advanced.cardreservation.controllers;

import com.advanced.cardreservation.core.MasterListController;
import com.advanced.cardreservation.models.TransactionStatus;
import com.advanced.cardreservation.repositories.TransactionStatusRepository;

import java.util.List;

/**
 * فورم عرض حالات المعاملة بالشكل الموحّد.
 * <p>
 * يعرض قائمة حالات المعاملة في جدول موحّد ويطبّق تلويناً خاصاً لبعض الحالات
 * (مثل "تم التنفيذ" و"ملغية") لتسهيل التمييز البصري. يُنشئ JavaFX مثيلاً
 * افتراضياً من هذا المتحكم عند تحميل ملف FXML.
 * </p>
 */
public class StatusDisplayController extends MasterListController {

    /**
     * ينشئ متحكم عرض حالات المعاملات؛ تستخدمه JavaFX عند تحميل ملف FXML.
     */
    public StatusDisplayController() { }

    private final TransactionStatusRepository repository = new TransactionStatusRepository();

    /**
     * يُرجع عنوان شاشة عرض حالات المعاملة.
     *
     * @return عنوان شاشة العرض
     */
    @Override
    protected String getTitle() {
        return "عرض حالات المعاملة";
    }

    /**
     * يحدّد أعمدة جدول حالات المعاملة.
     *
     * @return مصفوفة تعريفات الأعمدة بصيغة {@code العنوان|الخاصية|العرض}
     */
    @Override
    protected String[] columns() {
        return new String[]{
                "رقم الحالة|id|140",
                "اسم الحالة|name|320"
        };
    }

    /**
     * يجلب جميع حالات المعاملة من المستودع لعرضها في الجدول.
     *
     * @return قائمة سجلات حالات المعاملة
     */
    @Override
    protected List<?> fetchRows() {
        return repository.findAll();
    }

    /**
     * يحدّد نمط صف الجدول بحسب اسم الحالة.
     *
     * @param item  العنصر المعروض في الصف
     * @param index فهرس الصف في الجدول
     * @return نمط CSS للصف، أو النمط الافتراضي من الصنف الأساسي
     */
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
