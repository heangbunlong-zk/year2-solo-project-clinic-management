package co.cultivate;

import co.cultivate.Config.DbConfig;
import co.cultivate.model.Doctor;
import co.cultivate.model.Appointment;
import co.cultivate.service.DoctorService;
import co.cultivate.service.DoctorServiceImpl;
import co.cultivate.service.AppointmentService;
import co.cultivate.service.AppointmentServiceImpl;
import co.cultivate.util.InputUtil;
import co.cultivate.util.ViewUtil;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class MainProject {

    public static void main(String[] args) {

        DbConfig.init();

        DoctorService doctorService = new DoctorServiceImpl();
        AppointmentService appointmentService = new AppointmentServiceImpl();

        boolean running = true;

        while (running) {

            // ===== MAIN MENU =====
            ViewUtil.printMainMenu();
            int mainChoice = InputUtil.inputInt("Enter menu");

            switch (mainChoice) {

                // ================= DOCTOR MANAGEMENT =================
                case 1 -> {
                    boolean doctorMenu = true;


                    while (doctorMenu) {
                        ViewUtil.printDoctorMenu();
                        ViewUtil.printMenu();
                        int choice = InputUtil.inputInt("Enter menu");

                        switch (choice) {

                            case 1 -> {
                                List<Doctor> doctorList = doctorService.findAll();
                                ViewUtil.printDoctorList(doctorList);
                            }

                            case 2 -> {
                                String keyword = InputUtil.inputString("Search doctor by(ID) or (Specialization)");
                                ViewUtil.printDoctorList(
                                        doctorService.search(keyword)
                                );
                            }

                            case 3 -> {
                                Doctor doctor = new Doctor();
                                doctor.setFullName(InputUtil.inputDoctorName());
                                doctor.setSpecialization(InputUtil.inputSpecialization());
                                doctor.setPhone(InputUtil.inputPhone());
                                doctor.setEmail(InputUtil.inputEmail());
                                doctor.setRoomNumber(InputUtil.inputRoomNumber());
                                doctor.setWorkingDays(InputUtil.inputWorkingDays());
                                doctor.setWorkingHours(InputUtil.inputWorkingHours());

                                doctorService.save(doctor);
                                ViewUtil.printHeader("✅ Doctor added successfully!");
                            }

                                case 4 -> {
                                    int id = InputUtil.inputDoctorId();
                                    Doctor doctor = doctorService.findById(id);

                                    if (doctor == null) {
                                        ViewUtil.printHeader("❌ Doctor not found");
                                        break;
                                    }

                                    doctor.setFullName(
                                            InputUtil.inputOptional("Full Name", doctor.getFullName())
                                    );

                                    doctor.setSpecialization(
                                            InputUtil.inputOptional("Specialization", doctor.getSpecialization())
                                    );

                                    doctor.setPhone(
                                            InputUtil.inputOptional("Phone", doctor.getPhone())
                                    );

                                    doctor.setEmail(
                                            InputUtil.inputOptional("Email", doctor.getEmail())
                                    );

                                    doctor.setRoomNumber(
                                            InputUtil.inputOptional("Room Number", doctor.getRoomNumber())
                                    );

                                    doctor.setWorkingDays(
                                            InputUtil.inputOptional("Working Days", doctor.getWorkingDays())
                                    );

                                    doctor.setWorkingHours(
                                            InputUtil.inputOptional("Working Hours", doctor.getWorkingHours())
                                    );

                                    doctorService.update(doctor);
                                    ViewUtil.printHeader("✅ Doctor updated successfully!");
                                }




                                case 5 -> {
                                int id = InputUtil.inputDoctorId();
                                if (InputUtil.confirm("Confirm delete?")) {
                                    doctorService.deleteById(id);
                                    ViewUtil.printHeader("🗑 Doctor deleted");
                                }
                            }

                            case 0 -> doctorMenu = false;
                            default -> System.out.println("❌ Invalid choice");
                        }
                    }
                }

                // ================= APPOINTMENT MANAGEMENT =================
                case 2 -> {
                    boolean appointmentMenu = true;

                    while (appointmentMenu) {
                        ViewUtil.printAppointmentMenu();
                        int choice = InputUtil.inputInt("Enter menu");

                        switch (choice) {

                            case 1 -> {
                                ViewUtil.printAppointmentList(
                                        appointmentService.findAll()
                                );
                            }

                            case 2 -> {
                                String keyword = InputUtil.inputString("Search appointment by Name");
                                ViewUtil.printAppointmentList(
                                        appointmentService.search(keyword)
                                );
                            }

                            case 3 -> {
                                Appointment ap = new Appointment();
                                ap.setDoctorId(InputUtil.inputDoctorId());
                                ap.setPatientName(InputUtil.inputString("Patient name"));
                                ap.setPatientGender(InputUtil.inputString("Gender"));
                                ap.setPatientPhone(InputUtil.inputPhone());
                                ap.setAppointmentDate(InputUtil.inputDate());
                                ap.setAppointmentTime(InputUtil.inputTime());

                                appointmentService.save(ap);
                                ViewUtil.printHeader("✅ Appointment added!");
                            }

                            case 4 -> {
                                int id = InputUtil.inputInt("Appointment ID");
                                Appointment ap = appointmentService.findById(id);

                                if (ap == null) {
                                    ViewUtil.printHeader("❌ Appointment not found");
                                    break;
                                }

                                ap.setPatientName(
                                        InputUtil.inputOptional("Patient name", ap.getPatientName())
                                );

                                ap.setPatientGender(
                                        InputUtil.inputOptional("Gender", ap.getPatientGender())
                                );

                                ap.setPatientPhone(
                                        InputUtil.inputOptional("Phone", ap.getPatientPhone())
                                );

                                System.out.print("Appointment Date [" + ap.getAppointmentDate() + "]: ");
                                String dateInput = InputUtil.readLine();
                                if (!dateInput.isEmpty()) {
                                    ap.setAppointmentDate(LocalDate.parse(dateInput));
                                }

                                System.out.print("Appointment Time [" + ap.getAppointmentTime() + "]: ");
                                String timeInput = InputUtil.readLine();
                                if (!timeInput.isEmpty()) {
                                    ap.setAppointmentTime(LocalTime.parse(timeInput));
                                }

                                appointmentService.update(ap);
                                ViewUtil.printHeader("✅ Appointment updated!");
                            }


                            case 5 -> {
                                int id = InputUtil.inputInt("Appointment ID");
                                appointmentService.deleteById(id);
                                ViewUtil.printHeader("🗑 Appointment deleted");
                            }

                            case 0 -> appointmentMenu = false;
                            default -> System.out.println("❌ Invalid choice");
                        }
                    }
                }

                case 0 -> {
                    running = false;
                    System.out.println("👋 Goodbye!");
                }

                default -> System.out.println("❌ Invalid menu");
            }
        }
    }
}
