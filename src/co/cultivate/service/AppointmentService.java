package co.cultivate.service;

import co.cultivate.model.Appointment;
import java.util.List;

public interface AppointmentService {

    List<Appointment> findAll();

    List<Appointment> search(String keyword);

    Appointment findById(int id);

    void save(Appointment appointment);

    void update(Appointment appointment);

    List<Appointment> findByDoctor(int doctorId, int page, int size);

    int totalPages(int doctorId, int size);

    void deleteById(int appointmentId);
}