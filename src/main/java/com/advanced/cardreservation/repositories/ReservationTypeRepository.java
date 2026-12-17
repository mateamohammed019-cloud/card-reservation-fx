package com.advanced.cardreservation.repositories;

import com.advanced.cardreservation.db.DatabaseHelper;
import com.advanced.cardreservation.db.DatabaseException;
import com.advanced.cardreservation.models.ReservationAction;
import com.advanced.cardreservation.models.ReservationType;

import java.util.ArrayList;
import java.util.List;
import java.sql.ResultSet;
import java.sql.SQLException;

/** مستودع أنواع الحجز عبر dbo.sp_ReservationTypes. */
public final class ReservationTypeRepository {

    private static final String PROCEDURE = "dbo.sp_ReservationTypes";

    public List<ReservationType> findAll() {
        return query(ReservationAction.GET_ALL.name());
    }

    public List<ReservationType> search(String name) {
        return query(ReservationAction.FILTER.name(), null, name);
    }

    public void save(ReservationType type) {
        ReservationAction action = type.isNew() ? ReservationAction.ADD : ReservationAction.EDIT;
        DatabaseHelper.execute(PROCEDURE, action.name(), type.getId(), type.getName());
    }

    public void delete(int id) {
        DatabaseHelper.execute(PROCEDURE, ReservationAction.DELETE.name(), id);
    }

    private static List<ReservationType> query(Object... parameters) {
        try (ResultSet rows = DatabaseHelper.rows(PROCEDURE, parameters)) {
            return toList(rows);
        } catch (SQLException exception) {
            throw new DatabaseException(PROCEDURE, "read reservation types", exception);
        }
    }

    private static List<ReservationType> toList(ResultSet rows) throws SQLException {
        List<ReservationType> result = new ArrayList<>();
        while (rows.next()) {
            ReservationType type = new ReservationType();
            type.setId(rows.getInt("TypeId"));
            type.setName(rows.getString("Name"));
            type.setReservationsCount(rows.getInt("ReservationsCount"));
            result.add(type);
        }
        return result;
    }
}
