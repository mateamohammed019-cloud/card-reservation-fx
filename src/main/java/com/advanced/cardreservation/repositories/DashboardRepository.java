package com.advanced.cardreservation.repositories;

import com.advanced.cardreservation.db.DatabaseException;
import com.advanced.cardreservation.db.DatabaseHelper;
import com.advanced.cardreservation.models.DashboardRow;
import com.advanced.cardreservation.models.DashboardSummary;

import java.math.BigDecimal;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * مستودع مؤشرات الشاشة الرئيسية عبر dbo.sp_Dashboard؛ لا يحتاج إلى حالة.
 */
public final class DashboardRepository {

    /**
     * ينشئ مستودع لوحة المعلومات الجديد؛ لا يحتفظ بحالة لأنه يستدعي الإجراءات المخزنة مباشرة.
     */
    public DashboardRepository() {
    }

    private static final String PROCEDURE = "dbo.sp_Dashboard";
    private static volatile boolean dashboardProcedureMissing;

    /**
     * يعيد ملخص مؤشرات لوحة التحكم من dbo.sp_Dashboard (إجراء SUMMARY).
     *
     * @return ملخص المؤشرات؛ كائن فارغ إذا لم تتوفر بيانات أو كان الإجراء مخزناً مفقوداً
     */
    public DashboardSummary summary() {
        DashboardSummary summary = new DashboardSummary();
        ResultSet rows = call("SUMMARY");
        if (rows == null) return summary;

        try (rows) {
            if (!rows.next()) return summary;
            summary.setTotalTransactions(rows.getInt("TotalTransactions"));
            summary.setPurchasedCount(rows.getInt("PurchasedCount"));
            summary.setTotalReservedUsd(decimal(rows, "TotalReservedUsd"));
            summary.setTotalShippingCost(decimal(rows, "TotalShippingCost"));
            summary.setBanksCount(rows.getInt("BanksCount"));
            summary.setReferrersCount(rows.getInt("ReferrersCount"));
            return summary;
        } catch (SQLException exception) {
            throw new DatabaseException(PROCEDURE, "map dashboard summary", exception);
        }
    }

    /**
     * يعيد تجميع الحجوزات حسب النوع من dbo.sp_Dashboard (إجراء BY_TYPE).
     *
     * @return قائمة صفوف لوحة التحكم حسب النوع
     */
    public List<DashboardRow> byType() { return rows("BY_TYPE"); }

    /**
     * يعيد تجميع الحجوزات حسب الحالة من dbo.sp_Dashboard (إجراء BY_STATUS).
     *
     * @return قائمة صفوف لوحة التحكم حسب الحالة
     */
    public List<DashboardRow> byStatus() { return rows("BY_STATUS"); }

    /**
     * يعيد أعلى المصارف من dbo.sp_Dashboard (إجراء TOP_BANKS).
     *
     * @return قائمة صفوف أعلى المصارف
     */
    public List<DashboardRow> topBanks() { return rows("TOP_BANKS"); }

    private List<DashboardRow> rows(String action) {
        List<DashboardRow> result = new ArrayList<>();
        ResultSet rows = call(action);
        if (rows == null) return result;

        try (rows) {
            while (rows.next()) {
                result.add(new DashboardRow(rows.getString("Label"), decimal(rows, "Value"),
                        rows.getInt("Reservations")));
            }
            return result;
        } catch (SQLException exception) {
            throw new DatabaseException(PROCEDURE, "map dashboard rows", exception);
        }
    }

    private ResultSet call(String action) {
        if (dashboardProcedureMissing) return null;
        try {
            return DatabaseHelper.rows(PROCEDURE, action);
        } catch (DatabaseException exception) {
            if (!isMissingDashboardProcedure(exception)) throw exception;
            dashboardProcedureMissing = true;
            System.err.println("تنبيه: dbo.sp_Dashboard غير موجود؛ ستظهر مؤشرات لوحة التحكم فارغة.");
            return null;
        }
    }

    private static boolean isMissingDashboardProcedure(Throwable error) {
        for (Throwable current = error; current != null; current = current.getCause()) {
            if (current instanceof SQLException
                    && current.getMessage() != null
                    && current.getMessage().contains("Could not find stored procedure")) return true;
        }
        return false;
    }

    private static BigDecimal decimal(ResultSet row, String column) throws SQLException {
        Object value = row.getObject(column);
        if (value instanceof BigDecimal) return (BigDecimal) value;
        if (value instanceof Number) return BigDecimal.valueOf(((Number) value).doubleValue());
        String text = value == null ? "" : value.toString().trim();
        return text.isBlank() ? BigDecimal.ZERO : new BigDecimal(text);
    }
}
