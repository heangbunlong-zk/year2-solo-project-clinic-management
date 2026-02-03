package co.cultivate.util;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Scanner;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class InputUtil {

    private static final Scanner scanner = new Scanner(System.in);

    // ================= BASIC INPUT =================

    public static String inputString(String label) {
        System.out.print(label + ": ");
        return scanner.nextLine().trim();
    }

    public static int inputInt(String label) {
        while (true) {
            try {
                System.out.print(label + ": ");
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("❌ Please enter a valid number!");
            }
        }
    }
    public static int inputDoctorId() {
        while (true) {
            System.out.print("Enter Doctor ID (0 to cancel): ");
            String input = scanner.nextLine().trim();

            if (input.equals("0")) {
                return 0;
            }

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("❌ Please enter a valid number!");
            }
        }
    }

    public static String inputOptional(String label, String oldValue) {
        System.out.print(label + " [" + oldValue + "]: ");
        String input = readLine();
        return input.isBlank() ? oldValue : input;
    }



    // ================= DOCTOR INPUT =================

    public static String inputDoctorName() {
        return inputString("Enter Doctor Full Name");
    }

    public static String inputSpecialization() {
        return inputString("Enter Specialization");
    }

    public static String inputPhone() {
        return inputString("Enter Phone Number");
    }

    public static String inputEmail() {
        return inputString("Enter Email");
    }

    public static String inputRoomNumber() {
        return inputString("Enter Room Number");
    }

    public static String inputWorkingDays() {
        return inputString("Enter Working Days (e.g. Mon-Fri)");
    }

    public static String inputWorkingHours() {
        return inputString("Enter Working Hours (e.g. 08:00-17:00)");
    }





    // ================= CONFIRMATION =================

    public static boolean confirm(String message) {
        System.out.print(message + " (y/n): ");
        String input = scanner.nextLine().trim().toLowerCase();
        return input.equals("y") || input.equals("yes");
    }

    public static LocalTime inputTime() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");

        while (true) {
            String input = inputString("Enter time (HH:mm)"); // reuse your existing inputString method
            try {
                return LocalTime.parse(input, formatter);
            } catch (DateTimeParseException e) {
                System.out.println("❌ Invalid time format. Please enter in HH:mm format (e.g., 08:30).");
            }
        }
    }

    public static LocalDate inputDate() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        while (true) {
            String input = inputString("Enter date (YYYY-MM-DD)"); // reuse your existing inputString method
            try {
                return LocalDate.parse(input, formatter);
            } catch (DateTimeParseException e) {
                System.out.println("❌ Invalid date format. Please enter in YYYY-MM-DD format.");
            }
        }
    }


    // Read full line (String)
    public static String readLine() {
        return scanner.nextLine().trim();
    }

    public static int readInt() {
        while (true) {
            try {
                String input = scanner.nextLine();
                return Integer.parseInt(input.trim());
            } catch (NumberFormatException e) {
                System.out.print("❌ Please enter a valid number: ");
            }
        }
    }
}
