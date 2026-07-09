import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class PatientList {

    public static void viewPatients() {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM patient";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("----------------------------------------------");
            System.out.println("ID\tName\tAge\tGender\tPhone\tDisease");
            System.out.println("----------------------------------------------");

            while (rs.next()) {

                System.out.println(
                        rs.getInt("patient_id") + "\t" +
                        rs.getString("patient_name") + "\t" +
                        rs.getInt("age") + "\t" +
                        rs.getString("gender") + "\t" +
                        rs.getString("phone") + "\t" +
                        rs.getString("disease")
                );

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

}