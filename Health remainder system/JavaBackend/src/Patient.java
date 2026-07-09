
import java.sql.Connection;
import java.sql.PreparedStatement;

public class Patient {

    public static void addPatient(String name, int age,
                                  String gender,
                                  String phone,
                                  String disease) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO patient(patient_name, age, gender, phone, disease) VALUES(?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, gender);
            ps.setString(4, phone);
            ps.setString(5, disease);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Patient Added Successfully!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}