package com.advanced.cardreservation.controllers;

import com.advanced.cardreservation.core.MasterListController;
import com.advanced.cardreservation.repositories.CustomerBankAccountRepository;
import java.util.List;

/**
 * متحكم عرض حسابات الزبائن المصرفية.
 * <p>
 * يعرض جدول الحسابات التي يملكها الزبائن لدى المصارف، مع معلومات الربط
 * الأساسية وعدد الحجوزات المرتبطة بكل حساب. يُنشئ JavaFX مثيلاً افتراضياً من
 * هذا المتحكم عند تحميل ملف FXML.
 * </p>
 */
public class CustomerBankAccountDisplayController extends MasterListController {

    /**
     * ينشئ متحكم عرض حسابات العملاء البنكية؛ تستخدمه JavaFX عند تحميل ملف FXML.
     */
    public CustomerBankAccountDisplayController() { }
    private final CustomerBankAccountRepository repository = new CustomerBankAccountRepository();

    /**
     * يُرجع عنوان شاشة عرض حسابات الزبائن المصرفية.
     *
     * @return عنوان شاشة العرض
     */
    @Override protected String getTitle() { return "حسابات الزبائن بالمصارف"; }

    /**
     * يحدّد أعمدة الجدول المعروضة لحسابات الزبائن.
     *
     * @return مصفوفة تعريفات الأعمدة بصيغة {@code العنوان|الخاصية|العرض}
     */
    @Override protected String[] columns() { return new String[]{"رقم|id|90", "الزبون|customerName|220", "المصرف|bankName|220", "رقم الحساب|accountNumber|200", "عدد الحجوزات|reservationsCount|140", "تاريخ الإضافة|createdAt|170"}; }

    /**
     * يجلب جميع حسابات الزبائن المصرفية من المستودع.
     *
     * @return قائمة سجلات حسابات الزبائن
     */
    @Override protected List<?> fetchRows() { return repository.findAll(); }
}
