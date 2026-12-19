package com.advanced.cardreservation.db;

/**
 * استثناء غير مُفحَص يمثل فشل عملية قاعدة بيانات بشكل منظم.
 * <p>
 * يحتفظ هذا الاستثناء باسم الإجراء المخزن ونوع العملية التي فشلت
 * (مثل القراءة أو التنفيذ) بالإضافة إلى سبب {@link java.sql.SQLException}
 * الأصلي لتسهيل التشخيص في طبقات المستودع والخدمات.
 * </p>
 */
public final class DatabaseException extends RuntimeException {
    private static final long serialVersionUID = 1L;
    /** اسم الإجراء المخزن الذي فشلت العملية عليه. */
    private final String procedure;
    /** نوع العملية التي كانت قيد التنفيذ. */
    private final String action;

    /**
     * ينشئ استثناء قاعدة بيانات مع سياق العملية الفاشلة.
     *
     * @param procedure اسم الإجراء المخزن الذي تم استدعاؤه
     * @param action وصف العملية التي فشلت مثل {@code rows} أو {@code execute}
     * @param cause السبب الأصلي للفشل، عادةً {@link java.sql.SQLException}
     */
    public DatabaseException(String procedure, String action, Throwable cause) {
        super("فشل تنفيذ " + action + " على الإجراء " + procedure + ": " + cause.getMessage(), cause);
        this.procedure = procedure;
        this.action = action;
    }

    /**
     * يعيد اسم الإجراء المخزن المرتبط بالفشل.
     *
     * @return اسم الإجراء المخزن الذي تسبب بالاستثناء
     */
    public String getProcedure() { return procedure; }

    /**
     * يعيد اسم العملية التي كانت قيد التنفيذ عند حدوث الفشل.
     *
     * @return اسم العملية مثل {@code rows} أو {@code execute}
     */
    public String getAction() { return action; }
}
