package co.cultivate.dao;

import co.cultivate.Config.DbConfig;
import co.cultivate.model.Appointment;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AppointmentDaoImpl implements AppointmentDao {

    private final Connection conn;

    public AppointmentDaoImpl() {
        conn = DbConfig.getInstance();
    }

    @Override
    public List<Appointment> findAll() throws SQLException {
        String sql = "SELECT * FROM appointments WHERE is_deleted = false ORDER BY appointment_date, appointment_time";
        List<Appointment> list = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Appointment a = new Appointment();
                a.setAppointmentId(rs.getInt("appointment_id"));
                a.setDoctorId(rs.getInt("doctor_id"));
                a.setPatientName(rs.getString("patient_name"));
                a.setPatientGender(rs.getString("patient_gender"));
                a.setPatientPhone(rs.getString("patient_phone"));
                a.setAppointmentDate(rs.getDate("appointment_date").toLocalDate());
                a.setAppointmentTime(rs.getTime("appointment_time").toLocalTime());
                a.setCreatedAt(rs.getTimestamp("created_at"));
                a.setUpdatedAt(rs.getTimestamp("updated_at"));
                a.setIsDeleted(rs.getBoolean("is_deleted"));

                list.add(a);
            }
        }
        return list;
    }


    @Override
    public int save(Appointment a) throws SQLException {

        final String SQL = """
            INSERT INTO appointments
            (doctor_id, patient_name, patient_gender, patient_phone,
             appointment_date, appointment_time, is_deleted)
            VALUES (?, ?, ?, ?, ?, ?, false)
        """;

        try (PreparedStatement ps = conn.prepareStatement(SQL)) {
            ps.setInt(1, a.getDoctorId());
            ps.setString(2, a.getPatientName());
            ps.setString(3, a.getPatientGender());
            ps.setString(4, a.getPatientPhone());
            ps.setDate(5, Date.valueOf(a.getAppointmentDate()));
            ps.setTime(6, Time.valueOf(a.getAppointmentTime()));

            return ps.executeUpdate();
        }
    }

    @Override
    public List<Appointment> findByDoctorId(int doctorId, int limit, int offset) throws SQLException {

        final String SQL = """
            SELECT *
            FROM appointments
            WHERE doctor_id = ?
              AND is_deleted = false
            ORDER BY appointment_date, appointment_time
            LIMIT ? OFFSET ?
        """;

        try (PreparedStatement ps = conn.prepareStatement(SQL)) {

            ps.setInt(1, doctorId);
            ps.setInt(2, limit);
            ps.setInt(3, offset);

            ResultSet rs = ps.executeQuery();
            List<Appointment> list = new ArrayList<>();

            while (rs.next()) {
                Appointment a = new Appointment();
                a.setAppointmentId(rs.getInt("appointment_id"));
                a.setDoctorId(rs.getInt("doctor_id"));
                a.setPatientName(rs.getString("patient_name"));
                a.setPatientGender(rs.getString("patient_gender"));
                a.setPatientPhone(rs.getString("patient_phone"));
                a.setAppointmentDate(rs.getDate("appointment_date").toLocalDate());
                a.setAppointmentTime(rs.getTime("appointment_time").toLocalTime());

                list.add(a);
            }
            return list;
        }
    }

    @Override
    public int countByDoctorId(int doctorId) throws SQLException {

        final String SQL = """
            SELECT COUNT(*)
            FROM appointments
            WHERE doctor_id = ?
              AND is_deleted = false
        """;

        try (PreparedStatement ps = conn.prepareStatement(SQL)) {
            ps.setInt(1, doctorId);
            ResultSet rs = ps.executeQuery();
            rs.next();
            return rs.getInt(1);
        }
    }

    @Override
    public int deleteById(int appointmentId) {

        final String SQL = """
            UPDATE appointments
            SET is_deleted = true,
                updated_at = CURRENT_TIMESTAMP
            WHERE appointment_id = ?
              AND is_deleted = false
        """;

        try (PreparedStatement ps = conn.prepareStatement(SQL)) {
            ps.setInt(1, appointmentId);
            return ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("❌ Failed to delete appointment");
        }
    }

    @Override
    public int update(Appointment a) throws SQLException {

        final String SQL = """
            UPDATE appointments
            SET patient_name = ?,
                patient_gender = ?,
                patient_phone = ?,
                appointment_date = ?,
                appointment_time = ?,
                updated_at = CURRENT_TIMESTAMP
            WHERE appointment_id = ?
              AND is_deleted = FALSE
        """;

        try (PreparedStatement ps = conn.prepareStatement(SQL)) {
            ps.setString(1, a.getPatientName());
            ps.setString(2, a.getPatientGender());
            ps.setString(3, a.getPatientPhone());
            ps.setDate(4, Date.valueOf(a.getAppointmentDate()));
            ps.setTime(5, Time.valueOf(a.getAppointmentTime()));
            ps.setInt(6, a.getAppointmentId());

            return ps.executeUpdate();
        }
    }
    @Override
    public Appointment findById(int id) throws SQLException {
        String sql = "SELECT * FROM appointments WHERE appointment_id = ? AND is_deleted = false";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Appointment a = new Appointment();
                a.setAppointmentId(rs.getInt("appointment_id"));
                a.setDoctorId(rs.getInt("doctor_id"));
                a.setPatientName(rs.getString("patient_name"));
                a.setPatientGender(rs.getString("patient_gender"));
                a.setPatientPhone(rs.getString("patient_phone"));
                a.setAppointmentDate(rs.getDate("appointment_date").toLocalDate());
                a.setAppointmentTime(rs.getTime("appointment_time").toLocalTime());
                a.setCreatedAt(rs.getTimestamp("created_at"));
                a.setUpdatedAt(rs.getTimestamp("updated_at"));
                a.setIsDeleted(rs.getBoolean("is_deleted"));

                return a;
            }
        }
        return null;
    }

    @Override
    public List<Appointment> search(String keyword) throws SQLException {
        String sql = "SELECT * FROM appointments WHERE patient_name ILIKE ? AND is_deleted = false";
        List<Appointment> list = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + keyword + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Appointment a = new Appointment();
                a.setAppointmentId(rs.getInt("appointment_id"));
                a.setDoctorId(rs.getInt("doctor_id"));
                a.setPatientName(rs.getString("patient_name"));
                a.setPatientGender(rs.getString("patient_gender"));
                a.setPatientPhone(rs.getString("patient_phone"));
                a.setAppointmentDate(rs.getDate("appointment_date").toLocalDate());
                a.setAppointmentTime(rs.getTime("appointment_time").toLocalTime());
                list.add(a);
            }
        }
        return list;
    }
}