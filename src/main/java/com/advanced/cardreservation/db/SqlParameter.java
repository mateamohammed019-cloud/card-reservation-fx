package com.advanced.cardreservation.db;

/**
 * يمثل قيمة معامل واحدة تُمرر إلى إجراء مخزن حسب ترتيبها.
 * <p>
 * يستخدم {@link DatabaseHelper} هذا الغلاف لتمييز القيم التي يجب إرسالها
 * كمعاملات موضعية إلى {@link java.sql.CallableStatement} دون الحاجة لتسمية.
 * </p>
 */
public final class SqlParameter {

    private final Object value;

    /**
     * ينشئ معامل إجراء مخزن بقيمة محددة.
     *
     * @param value قيمة المعامل التي ستُربط بالترتيب داخل الاستدعاء
     */
    public SqlParameter(Object value) {
        this.value = value;
    }

    /**
     * يعيد قيمة المعامل الخام كما تم تمريرها.
     *
     * @return قيمة المعامل التي سيحوّلها {@link DatabaseHelper} إلى نوع JDBC مناسب
     */
    public Object getValue() {
        return value;
    }
}
