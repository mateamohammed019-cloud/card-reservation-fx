package com.advanced.cardreservation.repositories;

import com.advanced.cardreservation.db.DatabaseHelper;
import com.advanced.cardreservation.db.DatabaseException;
import com.advanced.cardreservation.models.Referrer;
import com.advanced.cardreservation.models.ReservationAction;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.sql.ResultSet;
import java.sql.SQLException;

/** مستودع المحيلين عبر dbo.sp_Referrers. */
public final class ReferrerRepository {

    private static final String PROCEDURE = "dbo.sp_Referrers";

    public List<Referrer> findAll() {
        return query(ReservationAction.GET_ALL.name());
    }

    public List<Referrer> search(String fullName, String phone, LocalDate from, LocalDate to) {
        return query(
                ReservationAction.FILTER.name(),
                null,       // ReferrerId
                fullName,
                phone,
                null,       // Notes
                from,
                to);
    }

    public void save(Referrer referrer) {
        ReservationAction action = referrer.isNew() ? ReservationAction.ADD : ReservationAction.EDIT;
        DatabaseHelper.execute(PROCEDURE,
                action.name(),
                referrer.getId(),
                referrer.getFullName(),
                referrer.getPhone(),
                referrer.getNotes());
    }

    public void delete(int id) {
        DatabaseHelper.execute(PROCEDURE, ReservationAction.DELETE.name(), id);
    }

    private static List<Referrer> query(Object... parameters) {
        try (ResultSet rows = DatabaseHelper.rows(PROCEDURE, parameters)) {
            return toList(rows);
        } catch (SQLException exception) {
            throw new DatabaseException(PROCEDURE, "read referrers", exception);
        }
    }

    private static List<Referrer> toList(ResultSet rows) throws SQLException {
        List<Referrer> result = new ArrayList<>();
        while (rows.next()) {
            Referrer referrer = new Referrer();
            referrer.setId(rows.getInt("ReferrerId"));
            referrer.setFullName(rows.getString("FullName"));
            referrer.setPhone(rows.getString("Phone"));
            referrer.setNotes(rows.getString("Notes"));
            java.sql.Timestamp createdAt = rows.getTimestamp("CreatedAt");
            referrer.setCreatedAt(createdAt == null ? null : createdAt.toLocalDateTime());
            referrer.setReservationsCount(rows.getInt("ReservationsCount"));
            result.add(referrer);
        }
        return result;
    }
}
