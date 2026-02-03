package co.cultivate.service;

import co.cultivate.dao.AppointmentDao;
import co.cultivate.dao.AppointmentDaoImpl;
import co.cultivate.model.Appointment;

import java.sql.SQLException;
import java.util.List;

public class AppointmentServiceImpl implements AppointmentService {

    private final AppointmentDao dao = new AppointmentDaoImpl();

    @Override
    public List<Appointment> findAll() {
        try {
            return dao.findAll();
        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public List<Appointment> search(String keyword) {
        try {
            return dao.search(keyword);
        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public Appointment findById(int id) {
        try {
            return dao.findById(id);
        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public void update(Appointment appointment) {
        try {
            int affected = dao.update(appointment);
            if (affected < 1) throw new RuntimeException("❌ Failed to update appointment");
        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public void save(Appointment appointment) {
        try {
            int affected = dao.save(appointment);
            if (affected < 1) throw new RuntimeException("❌ Failed to save appointment");
        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public List<Appointment> findByDoctor(int doctorId, int page, int size) {
        try {
            int offset = (page - 1) * size;
            return dao.findByDoctorId(doctorId, size, offset);
        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public int totalPages(int doctorId, int size) {
        try {
            int total = dao.countByDoctorId(doctorId);
            return (int) Math.ceil((double) total / size);
        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public void deleteById(int id) {
        int affected = dao.deleteById(id);
        if (affected < 1) throw new RuntimeException("❌ Appointment not found or already deleted");
    }
}
