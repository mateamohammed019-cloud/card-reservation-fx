package com.advanced.cardreservation.repositories;

import com.advanced.cardreservation.db.DatabaseHelper;
import com.advanced.cardreservation.db.DatabaseException;
import com.advanced.cardreservation.models.Bank;
import com.advanced.cardreservation.models.ReservationAction;

import java.time.LocalDate;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/** مستودع المصارف عبر dbo.sp_Banks. */
public final class BankRepository {

    private static final String PROCEDURE = "dbo.sp_Banks";

    public List<Bank> findAll() {
        return query(ReservationAction.GET_ALL.name());
    }

    public List<Bank> search(String bankName, LocalDate from, LocalDate to) {
        return query(
                ReservationAction.FILTER.name(),
                null,       // BankId
                bankName,
                null,       // Notes
                from,
                to);
    }

    public void save(Bank bank) {
        ReservationAction action = bank.isNew() ? ReservationAction.ADD : ReservationAction.EDIT;
        DatabaseHelper.execute(PROCEDURE,
                action.name(),
                bank.getId(),
                bank.getBankName(),
                bank.getNotes());
    }

    public void delete(int id) {
        DatabaseHelper.execute(PROCEDURE, ReservationAction.DELETE.name(), id);
    }

    private static List<Bank> query(Object... parameters) {
        try (ResultSet rows = DatabaseHelper.rows(PROCEDURE, parameters)) {
            return toList(rows);
        } catch (SQLException exception) {
            throw new DatabaseException(PROCEDURE, "read banks", exception);
        }
    }

    private static List<Bank> toList(ResultSet rows) throws SQLException {
        List<Bank> result = new ArrayList<>();
        while (rows.next()) {
            Bank bank = new Bank();
            bank.setId(rows.getInt("BankId"));
            bank.setBankName(rows.getString("BankName"));
            bank.setNotes(rows.getString("Notes"));
            java.sql.Timestamp createdAt = rows.getTimestamp("CreatedAt");
            bank.setCreatedAt(createdAt == null ? null : createdAt.toLocalDateTime());
            bank.setReservationsCount(rows.getInt("ReservationsCount"));
            result.add(bank);
        }
        return result;
    }

}
