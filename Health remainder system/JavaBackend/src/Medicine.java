import java.sql.Connection;
import java.sql.PreparedStatement;

public class Medicine {

    public static void addMedicine(String patientName,
                                   String medicineName,
                                   String dosage,
                                   String frequency,
                                   String startDate,
                                   String reminderTime,
                                   int duration) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO medicine(patient_name, medicine_name, dosage, frequency, start_date, reminder_time, duration) VALUES (?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, patientName);
            ps.setString(2, medicineName);
            ps.setString(3, dosage);
            ps.setString(4, frequency);
            ps.setString(5, startDate);
            ps.setString(6, reminderTime);
            ps.setInt(7, duration);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Medicine Added Successfully!");
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}