package com.advanced.cardreservation.controllers;

import com.advanced.cardreservation.core.MasterListController;
import com.advanced.cardreservation.models.Reservation;
import com.advanced.cardreservation.repositories.ReservationRepository;

import java.math.BigDecimal;
import java.util.List;

/**
 * فورم عرض الحجوزات: أخضر للمنفّذ، أحمر للملغي، وألوان متناوبة للباقي.
 * <p>
 * يعرض جدول الحجوزات مع تفاصيل الربط (الزبون، الحساب، المصرف، النوع، الحالة،
 * الحصة والمحيل) ويُبرز الصفوف حسب حالة المعاملة. عند تحديد صف يعرض القيم
 * المالية للحجز في لوحة التفاصيل. يُنشئ JavaFX مثيلاً افتراضياً من هذا المتحكم
 * عند تحميل ملف FXML.
 * </p>
 */
public class ReservationDisplayController extends MasterListController {

    /**
     * ينشئ متحكم عرض الحجوزات؛ تستخدمه JavaFX عند تحميل ملف FXML.
     */
    public ReservationDisplayController() { }

    private final ReservationRepository repository = new ReservationRepository();

    /**
     * يُرجع عنوان شاشة عرض الحجوزات.
     *
     * @return عنوان شاشة العرض
     */
    @Override
    protected String getTitle() {
        return "عرض الحجوزات";
    }

    /**
     * يحدّد أعمدة جدول الحجوزات المعروضة للمستخدم.
     *
     * @return مصفوفة تعريفات الأعمدة بصيغة {@code العنوان|الخاصية|العرض}
     */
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
                "المصرف|bankName|190",
                "المحيل|referrerName|150",
                "تاريخ الإصدار|issueDate|130",
                "تاريخ الانتهاء|expiryDate|130",
                "تاريخ الإضافة|createdAt|160"
        };
    }

    /**
     * يجلب جميع سجلات الحجوزات من المستودع لعرضها في الجدول.
     *
     * @return قائمة كائنات الحجوزات
     */
    @Override
    protected List<?> fetchRows() {
        return repository.findAll();
    }

    /**
     * يعالج اختيار صف في جدول الحجوزات ويعرض التفاصيل المالية للحجز المحدد.
     *
     * @param item العنصر المحدد في الجدول؛ يُتوقع أن يكون من نوع {@link Reservation}
     */
    @Override
    protected void onRowSelected(Object item) {
        if (!(item instanceof Reservation reservation)) {
            reservationDetailsPane.setVisible(false);
            reservationDetailsPane.setManaged(false);
            return;
        }
        buyPriceValue.setText(format(reservation.getBuyPrice()));
        sellPriceValue.setText(format(reservation.getSellPrice()));
        shippingCostValue.setText(format(reservation.getShippingCost()));
        reservedUsdValue.setText("$ " + format(reservation.getReservedUsd()));
        reservationDetailsPane.setManaged(true);
        reservationDetailsPane.setVisible(true);
        setStatus(statusLabel, "تم تحديد الحجز؛ انقر مرتين لإرجاعه إلى الفورم");
    }

    /**
     * يُرجع رسالة الإرشاد الخاصة بطريقة التحديد في جدول الحجوزات.
     *
     * @return نص إرشادي للمستخدم
     */
    @Override
    protected String selectionHint() {
        return "انقر مرة واحدة على حجز لعرض قيمه المالية، وانقر مرتين لإرجاعه إلى الفورم";
    }

    private static String format(BigDecimal value) {
        return value == null ? "—" : value.stripTrailingZeros().toPlainString();
    }

    /**
     * يحدّد نمط صف الحجز بحسب حالة المعاملة.
     *
     * @param item  العنصر المعروض في الصف
     * @param index فهرس الصف في الجدول
     * @return نمط CSS للصف، أو النمط الافتراضي من الصنف الأساسي
     */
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
