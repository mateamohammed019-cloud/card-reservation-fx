package com.advanced.cardreservation.db;

/** خطأ قاعدة بيانات منظم يحتفظ باسم الإجراء وسبب SQLException الأصلي. */
public final class DatabaseException extends RuntimeException {
    private static final long serialVersionUID = 1L;
    private final String procedure;
    private final String action;

    public DatabaseException(String procedure, String action, Throwable cause) {
        super("فشل تنفيذ " + action + " على الإجراء " + procedure + ": " + cause.getMessage(), cause);
        this.procedure = procedure;
        this.action = action;
    }

    public String getProcedure() { return procedure; }
    public String getAction() { return action; }
}
