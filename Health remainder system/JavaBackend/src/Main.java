public class Main {

    public static void main(String[] args) {

        System.out.println("==================================");
        System.out.println("      MEDI HEALTH REMINDER");
        System.out.println("==================================");

        // Login
        if (Login.checkLogin("doctor@medi.com", "1234")) {
            System.out.println("Doctor Login Successful!\n");
        } else {
            System.out.println("Login Failed!");
            return;
        }

        // Add Patient
        Patient.addPatient(
                "Ramesh",
                45,
                "Male",
                "9876543210",
                "Fever");

        // View Patients
        System.out.println("\n===== Patient List =====");
        PatientList.viewPatients();

        // Add Medicine
        Medicine.addMedicine(
                "Ramesh",
                "Dolo 650",
                "1 Tablet",
                "Twice a Day",
                "2026-07-01",
                "08:00:00",
                5);

        // View Medicines
        System.out.println("\n===== Medicine List =====");
        MedicineList.viewMedicines();

        // Add Reminder
        Reminder.addReminder(
                "Ramesh",
                "Dolo 650",
                "2026-07-01",
                "08:00:00");

        // View Reminders
        System.out.println("\n===== Reminder List =====");
        ReminderList.viewReminders();

        System.out.println("\n==================================");
        System.out.println(" Project Demo Completed ");
        System.out.println("==================================");

    }
}