package co.cultivate.dao;

import co.cultivate.Config.DbConfig;

import co.cultivate.dao.DoctorDao;
import co.cultivate.model.Doctor;

import javax.print.Doc;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DoctorDaoImpl implements DoctorDao {

    private final Connection conn;
    public DoctorDaoImpl(){
        conn = DbConfig.getInstance();
    }
    // ================= FIND ALL =================




    @Override
    public Doctor findById(int id) throws SQLException {
        final String SQL = """
        SELECT *
        FROM doctors
        WHERE doctor_id = ?
          AND is_deleted = false
    """;

        try (PreparedStatement pstmt = conn.prepareStatement(SQL)) {
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                Doctor doctor = new Doctor();
                doctor.setDoctorId(rs.getInt("doctor_id"));
                doctor.setFullName(rs.getString("full_name"));
                doctor.setSpecialization(rs.getString("specialization"));
                doctor.setPhone(rs.getString("phone"));
                doctor.setEmail(rs.getString("email"));
                doctor.setRoomNumber(rs.getString("room_number"));
                doctor.setWorkingDays(rs.getString("working_days"));
                doctor.setWorkingHours(rs.getString("working_hours"));
                doctor.setCreatedAt(rs.getTimestamp("created_at"));
                doctor.setUpdatedAt(rs.getTimestamp("updated_at"));
                doctor.setIsDeleted(rs.getBoolean("is_deleted"));

                return doctor;
            } else {
                return null; // doctor not found
            }
        }
    }


    @Override
    public List<Doctor> searchByNameOrSpecialization(String keyword) throws SQLException {
        final String SQL = """
        SELECT *
        FROM doctors
        WHERE (full_name ILIKE ? OR specialization ILIKE ?)
          AND is_deleted = false
    """;

        try (PreparedStatement pstmt = conn.prepareStatement(SQL)) {
            String likeKeyword = "%" + keyword + "%";
            pstmt.setString(1, likeKeyword);
            pstmt.setString(2, likeKeyword);

            ResultSet rs = pstmt.executeQuery();

            List<Doctor> doctorList = new ArrayList<>();
            while (rs.next()) {
                Doctor doctor = new Doctor();
                doctor.setDoctorId(rs.getInt("doctor_id"));
                doctor.setFullName(rs.getString("full_name"));
                doctor.setSpecialization(rs.getString("specialization"));
                doctor.setPhone(rs.getString("phone"));
                doctor.setEmail(rs.getString("email"));
                doctor.setRoomNumber(rs.getString("room_number"));
                doctor.setWorkingDays(rs.getString("working_days"));
                doctor.setWorkingHours(rs.getString("working_hours"));
                doctor.setCreatedAt(rs.getTimestamp("created_at"));
                doctor.setUpdatedAt(rs.getTimestamp("updated_at"));
                doctor.setIsDeleted(rs.getBoolean("is_deleted"));

                doctorList.add(doctor);
            }
            return doctorList;
        }
    }
    @Override
    public int update(Doctor doctor) throws SQLException {

        final String SQL = """
        UPDATE doctors
        SET full_name = ?,
            specialization = ?,
            phone = ?,
            email = ?,
            room_number = ?,
            working_days = ?,
            working_hours = ?,
            updated_at = CURRENT_TIMESTAMP
        WHERE doctor_id = ?
          AND is_deleted = FALSE
    """;

        try (PreparedStatement ps = conn.prepareStatement(SQL)) {

            ps.setString(1, doctor.getFullName());
            ps.setString(2, doctor.getSpecialization());
            ps.setString(3, doctor.getPhone());
            ps.setString(4, doctor.getEmail());
            ps.setString(5, doctor.getRoomNumber());
            ps.setString(6, doctor.getWorkingDays());
            ps.setString(7, doctor.getWorkingHours());
            ps.setInt(8, doctor.getDoctorId());

            return ps.executeUpdate();
        }
    }



    @Override
    public int save(Doctor doctor) throws SQLException {

        final String SQL = """
        INSERT INTO doctors (
            full_name, specialization, phone, email,
            room_number, working_days, working_hours, is_deleted
        )
        VALUES (?, ?, ?, ?, ?, ?, ?, ?)
    """;

        try (PreparedStatement pstmt = conn.prepareStatement(SQL)) {
            pstmt.setString(1, doctor.getFullName());
            pstmt.setString(2, doctor.getSpecialization());
            pstmt.setString(3, doctor.getPhone());
            pstmt.setString(4, doctor.getEmail());
            pstmt.setString(5, doctor.getRoomNumber());
            pstmt.setString(6, doctor.getWorkingDays());
            pstmt.setString(7, doctor.getWorkingHours());
            pstmt.setBoolean(8, false);

            return pstmt.executeUpdate();
        }
    }


    @Override
    public List<Doctor> findAll() throws SQLException{

        Statement stmt = conn.createStatement();



        // s5 excute SQL or Query
        final String SQL = """
                SELECT *
                FROM doctors WHERE is_deleted = false
                """;
        ResultSet rs = stmt.executeQuery(SQL);

        // S6: process Resultset

        List<Doctor> doctorList = new ArrayList<>();
        while (rs.next()){
            Doctor doctor = new Doctor();
            doctor.setDoctorId(rs.getInt("doctor_id"));
            doctor.setFullName(rs.getString("full_name"));
            doctor.setSpecialization(rs.getString("specialization"));
            doctor.setPhone(rs.getString("phone"));
            doctor.setEmail(rs.getString("email"));
            doctor.setRoomNumber(rs.getString("room_number"));
            doctor.setWorkingDays(rs.getString("working_days"));
            doctor.setWorkingHours(rs.getString("working_hours"));
            doctor.setCreatedAt(rs.getTimestamp("created_at"));
            doctor.setUpdatedAt(rs.getTimestamp("updated_at"));
            doctor.setIsDeleted(rs.getBoolean("is_deleted"));


            doctorList.add(doctor);

        }

        return doctorList;
    }


    @Override
    public int deleteById(int id) {

        final String SQL = """
        UPDATE doctors
        SET is_deleted = TRUE,
            updated_at = CURRENT_TIMESTAMP
        WHERE doctor_id = ?
          AND is_deleted = FALSE
    """;

        try (PreparedStatement ps = conn.prepareStatement(SQL)) {
            ps.setInt(1, id);
            return ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("❌ Failed to delete doctor");
        }
    }
}
