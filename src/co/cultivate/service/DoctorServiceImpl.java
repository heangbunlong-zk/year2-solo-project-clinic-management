package co.cultivate.service;

import co.cultivate.dao.DoctorDao;
import co.cultivate.dao.DoctorDaoImpl;
import co.cultivate.model.Doctor;

import java.sql.SQLException;
import java.util.List;

import static co.cultivate.util.InputUtil.inputString;

public class DoctorServiceImpl implements DoctorService {

    private final DoctorDao doctorDao;

//    public DoctorServiceImpl() {
//        this.doctorDao = new DoctorDaoImpl();
//    }


    @Override
    public Doctor findById(int id) {
        try {
            return doctorDao.findById(id);
        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public List<Doctor> search(String keyword) {
        try {
            return doctorDao.searchByNameOrSpecialization(keyword);
        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public boolean update(Doctor doctor) {
        try {
            int affected = doctorDao.update(doctor);
            if (affected == 0) {
                throw new RuntimeException("❌ Doctor not found");
            }
            return true;
        } catch (SQLException e) {
            throw new RuntimeException("❌ Failed to update doctor", e);
        }
    }

//
//    @Override
//    public boolean updateDoctor(Doctor doctor) {
//        try {
//            return doctorDao.update(doctor) > 0;
//        } catch (SQLException e) {
//            System.out.println("❌ Update doctor failed: " + e.getMessage());
//            return false;
//        }
//    }
//


    public DoctorServiceImpl(){
        doctorDao = new DoctorDaoImpl();
    }

    @Override
    public void save(Doctor doctor) {
        try {
            int affectedRow = doctorDao.save(doctor);
            if (affectedRow < 1)
                throw new RuntimeException("Save operation failed");
        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public List<Doctor> findAll() {
        try {
            return doctorDao.findAll();
        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage());
        }
    }
//

    @Override
    public void deleteById(int id) {
        int affected = doctorDao.deleteById(id);

        if (affected == 0) {
            throw new RuntimeException("❌ Doctor not found or already deleted");
        }

        System.out.println("✅ Doctor deleted successfully");
    }

    public static String inputEmailValidated() {
        while (true) {
            String email = inputString("Enter Email");
            if (email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
                return email;
            }
            System.out.println("❌ Invalid email format");
        }
    }




}
