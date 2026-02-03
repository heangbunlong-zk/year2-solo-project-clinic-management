package co.cultivate.dao;

import co.cultivate.model.Appointment;

import java.sql.SQLException;
import java.util.List;

public interface AppointmentDao {


    List<Appointment> findAll() throws SQLException;

    int save(Appointment a) throws SQLException;

    List<Appointment> findByDoctorId(int doctorId, int limit, int offset) throws SQLException;

    int countByDoctorId(int doctorId) throws SQLException;

    int deleteById(int appointmentId);

    int update(Appointment a) throws SQLException;

    Appointment findById(int id) throws SQLException;

    List<Appointment> search(String keyword) throws SQLException;
}
