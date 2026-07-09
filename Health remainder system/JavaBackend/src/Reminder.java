import java.sql.Connection;
import java.sql.PreparedStatement;

public class Reminder {

    public static void addReminder(String patientName,
                                   String medicineName,
                                   String reminderDate,
                                   String reminderTime) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO reminder(patient_name, medicine_name, reminder_date, reminder_time) VALUES(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, patientName);
            ps.setString(2, medicineName);
            ps.setString(3, reminderDate);
            ps.setString(4, reminderTime);

            int rows = ps.executeUpdate();

            if(rows > 0){
                System.out.println("Reminder Added Successfully!");
            }

            ps.close();
            con.close();

        } catch(Exception e){
            e.printStackTrace();
        }
    }
}