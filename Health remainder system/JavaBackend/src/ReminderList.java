import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ReminderList {

    public static void viewReminders() {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM reminder";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("------------------------------------------------------------");
            System.out.println("Patient\tMedicine\tDate\t\tTime\tStatus");
            System.out.println("------------------------------------------------------------");

            while (rs.next()) {

                System.out.println(
                        rs.getString("patient_name") + "\t" +
                        rs.getString("medicine_name") + "\t" +
                        rs.getDate("reminder_date") + "\t" +
                        rs.getTime("reminder_time") + "\t" +
                        rs.getString("status")
                );

            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

}