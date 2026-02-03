package co.cultivate.dao;

import co.cultivate.model.Doctor;

import java.sql.SQLException;
import java.util.List;

public interface DoctorDao {

    //cheak doctor by code
    //boolean existsByCode(String code) throws SQLException;

    // Update existing record by code
    int update(Doctor doctor) throws SQLException;


    //add a new
    int save(Doctor doctor) throws SQLException;




    List<Doctor> findAll() throws SQLException;


    //search
    List<Doctor> searchByNameOrSpecialization(String keyword) throws SQLException;


    Doctor findById(int id) throws SQLException;

    // delete
    int deleteById(int id);

}
