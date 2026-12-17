package com.advanced.cardreservation.repositories;

import com.advanced.cardreservation.db.DatabaseHelper;
import com.advanced.cardreservation.db.DatabaseException;
import com.advanced.cardreservation.models.QuotaType;
import com.advanced.cardreservation.models.ReservationAction;
import java.util.ArrayList;
import java.util.List;
import java.sql.ResultSet;
import java.sql.SQLException;

public final class QuotaTypeRepository {
    private static final String PROCEDURE = "dbo.sp_QuotaTypes";
    public List<QuotaType> findAll() { return query(ReservationAction.GET_ALL.name()); }
    public void save(QuotaType item) {
        DatabaseHelper.execute(PROCEDURE, item.isNew() ? ReservationAction.ADD.name() : ReservationAction.EDIT.name(),
                item.getId(), item.getYear(), item.getNumber(), item.getBeneficiaryCategory());
    }
    public void delete(int id) { DatabaseHelper.execute(PROCEDURE, ReservationAction.DELETE.name(), id); }
    private static List<QuotaType> query(Object... parameters) {
        try (ResultSet rows = DatabaseHelper.rows(PROCEDURE, parameters)) {
            return map(rows);
        } catch (SQLException exception) {
            throw new DatabaseException(PROCEDURE, "read quota types", exception);
        }
    }
    private static List<QuotaType> map(ResultSet rows) throws SQLException {
        List<QuotaType> result = new ArrayList<>();
        while (rows.next()) {
            QuotaType q = new QuotaType(); q.setId(rows.getInt("QuotaTypeId")); q.setYear(rows.getInt("QuotaYear"));
            q.setNumber(rows.getInt("QuotaNumber")); q.setBeneficiaryCategory(rows.getString("BeneficiaryCategory"));
            q.setDisplayName(rows.getString("DisplayName")); q.setReservationsCount(rows.getInt("ReservationsCount")); result.add(q);
        }
        return result;
    }
}
