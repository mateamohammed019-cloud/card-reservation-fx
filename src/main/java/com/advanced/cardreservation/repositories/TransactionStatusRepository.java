package com.advanced.cardreservation.repositories;

import com.advanced.cardreservation.db.DatabaseHelper;
import com.advanced.cardreservation.db.DatabaseException;
import com.advanced.cardreservation.models.ReservationAction;
import com.advanced.cardreservation.models.TransactionStatus;

import java.util.ArrayList;
import java.util.List;
import java.sql.ResultSet;
import java.sql.SQLException;

/** مستودع حالات المعاملة عبر dbo.sp_TransactionStatuses. */
public final class TransactionStatusRepository {

    private static final String PROCEDURE = "dbo.sp_TransactionStatuses";

    public List<TransactionStatus> findAll() {
        return query(ReservationAction.GET_ALL.name());
    }

    public List<TransactionStatus> search(String name) {
        return query(ReservationAction.FILTER.name(), null, name);
    }

    public void save(TransactionStatus status) {
        ReservationAction action = status.isNew() ? ReservationAction.ADD : ReservationAction.EDIT;
        DatabaseHelper.execute(PROCEDURE, action.name(), status.getId(), status.getName());
    }

    public void delete(int id) {
        DatabaseHelper.execute(PROCEDURE, ReservationAction.DELETE.name(), id);
    }

    private static List<TransactionStatus> query(Object... parameters) {
        try (ResultSet rows = DatabaseHelper.rows(PROCEDURE, parameters)) {
            return toList(rows);
        } catch (SQLException exception) {
            throw new DatabaseException(PROCEDURE, "read transaction statuses", exception);
        }
    }

    private static List<TransactionStatus> toList(ResultSet rows) throws SQLException {
        List<TransactionStatus> result = new ArrayList<>();
        while (rows.next()) {
            TransactionStatus status = new TransactionStatus();
            status.setId(rows.getInt("StatusId"));
            status.setName(rows.getString("Name"));
            status.setReservationsCount(rows.getInt("ReservationsCount"));
            result.add(status);
        }
        return result;
    }
}
