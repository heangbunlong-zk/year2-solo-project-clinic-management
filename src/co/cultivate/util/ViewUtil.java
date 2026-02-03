package co.cultivate.util;

import co.cultivate.model.Doctor;
import co.cultivate.model.Appointment;
import org.nocrala.tools.texttablefmt.BorderStyle;

import org.nocrala.tools.texttablefmt.CellStyle;
import org.nocrala.tools.texttablefmt.Table;

import java.util.List;

public class ViewUtil {

    // ================= MAIN MENU =================
    public static void printMainMenu() {
        CellStyle cellStyle = new CellStyle(CellStyle.HorizontalAlign.center);
        Table table = new Table(1, BorderStyle.UNICODE_ROUND_BOX_WIDE);
        table.setColumnWidth(0, 60, 120);

        table.addCell("Clinic Management System", cellStyle);
        table.addCell("1) Doctor Management", cellStyle);
        table.addCell("2) Appointment Management", cellStyle);
        table.addCell("0) Exit", cellStyle);

        print(table.render(), true);
    }


    // -----------doctor menu--------
    public static void printMenu() {
        CellStyle cellStyle = new CellStyle(CellStyle.HorizontalAlign.center);
        Table table = new Table(1, BorderStyle.UNICODE_ROUND_BOX_WIDE);
        table.setColumnWidth(0, 60, 120);
        table.addCell("Clinic Management - Doctor Menu", cellStyle);
        table.addCell("1) List Doctors  2) Search  3) Add New  4) Update", cellStyle);
        table.addCell("5) Delete  0) Exit", cellStyle);
        print(table.render(), true);
    }

    // ================= APPOINTMENT MENU =================
    public static void printAppointmentMenu() {
        CellStyle cellStyle = new CellStyle(CellStyle.HorizontalAlign.center);
        Table table = new Table(1, BorderStyle.UNICODE_ROUND_BOX_WIDE);
        table.setColumnWidth(0, 60, 120);
        table.addCell("Appointment Management Menu", cellStyle);
        table.addCell("1) List  2) Search  3) Add  4) Update", cellStyle);
        table.addCell("5) Delete  0) Back", cellStyle);
        print(table.render(), true);
    }

    public static void print(String text, boolean isNewLine) {
        if (isNewLine)
            System.out.println(text);
        else
            System.out.print(text);
    }

    public static void printHeader(String text) {
        Table table = new Table(1, BorderStyle.UNICODE_ROUND_BOX_WIDE);
        table.addCell(text);
        print(table.render(), true);
    }

    // ================= Doctor Table =================
    public static void printDoctorList(List<Doctor> doctorList) {

        Table table = new Table(10, BorderStyle.UNICODE_ROUND_BOX_WIDE);

        table.addCell("ID");
        table.addCell("FULL NAME");
        table.addCell("SPECIALIZATION");
        table.addCell("PHONE");
        table.addCell("EMAIL");
        table.addCell("ROOM");
        table.addCell("WORKING TIME");
        table.addCell("createAdd");
        table.addCell("updateAt");
        table.addCell("isdeleted");


        for (Doctor doctor : doctorList) {
            table.addCell(String.valueOf(doctor.getDoctorId()));
            table.addCell(doctor.getFullName());
            table.addCell(doctor.getSpecialization());
            table.addCell(doctor.getPhone());
            table.addCell(doctor.getEmail());
            table.addCell(doctor.getRoomNumber());
            table.addCell(doctor.getWorkingDays() + " | " + doctor.getWorkingHours());
            table.addCell(
                    doctor.getCreatedAt() != null
                            ? doctor.getCreatedAt().toString()
                            : "-"
            );

            table.addCell(
                    doctor.getUpdatedAt() != null
                            ? doctor.getUpdatedAt().toString()
                            : "-"
            );

            table.addCell(String.valueOf(doctor.getIsDeleted()));
        }

        System.out.println(table.render());
    }




    // ... existing methods

    public static void printAppointmentList(List<Appointment> appointmentList) {
        if (appointmentList == null || appointmentList.isEmpty()) {
            printHeader("❌ No appointments found!");
            return;
        }

        Table table = new Table(10, BorderStyle.UNICODE_ROUND_BOX_WIDE);

        table.addCell("ID");
        table.addCell("DOCTOR ID");
        table.addCell("PATIENT NAME");
        table.addCell("GENDER");
        table.addCell("PHONE");
        table.addCell("DATE");
        table.addCell("TIME");
        table.addCell("CREATED AT");
        table.addCell("UPDATED AT");
        table.addCell("DELETED");

        for (Appointment a : appointmentList) {
            table.addCell(String.valueOf(a.getAppointmentId()));
            table.addCell(String.valueOf(a.getDoctorId()));
            table.addCell(a.getPatientName());
            table.addCell(a.getPatientGender());
            table.addCell(a.getPatientPhone());
            table.addCell(a.getAppointmentDate().toString());
            table.addCell(a.getAppointmentTime().toString());
            table.addCell(String.valueOf(a.getCreatedAt()));
            table.addCell(String.valueOf(a.getUpdatedAt()));
            table.addCell(String.valueOf(a.getIsDeleted()));
        }

        print(table.render(), true);
    }

    public static void printDoctorMenu() {
        // Optional: could merge with printMenu() for simplicity
    }
}

