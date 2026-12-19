package com.advanced.cardreservation.models;

/**
 * قيم برميتر @Action في الإجراء المخزّن sp_Reservations.
 */
public enum ReservationAction {
    /** إضافة حجز جديد. */
    ADD,
    /** تعديل حجز موجود. */
    EDIT,
    /** حذف حجز. */
    DELETE,
    /** جلب كل الحجوزات. */
    GET_ALL,
    /** تصفية الحجوزات حسب معايير. */
    FILTER
}
