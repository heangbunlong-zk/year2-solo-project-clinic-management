package co.cultivate.service;

import co.cultivate.model.Doctor;

import java.util.List;

public interface DoctorService {

   // void updateByCode(String code, Doctor doctor);

    boolean update(Doctor doctor);

   // boolean updateDoctor(Doctor doctor);

    void save(Doctor doctor);

    List<Doctor> findAll();

    List<Doctor> search(String keyword);

    void deleteById(int id);

    //update
    Doctor findById(int id);

}
