package com.advanced.cardreservation.db;

/** قيمة واحدة تُمرر إلى معامل الإجراء حسب ترتيبها. */
public final class SqlParameter {

    private final Object value;

    public SqlParameter(Object value) {
        this.value = value;
    }

    public Object getValue() {
        return value;
    }
}
