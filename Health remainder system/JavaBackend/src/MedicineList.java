import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class MedicineList {

    public static void viewMedicines() {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM medicine";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("---------------------------------------------------------------");
            System.out.println("ID\tPatient\tMedicine\tDosage\tFrequency\tTime");
            System.out.println("---------------------------------------------------------------");

            while (rs.next()) {

                System.out.println(
                        rs.getInt("medicine_id") + "\t" +
                        rs.getString("patient_name") + "\t" +
                        rs.getString("medicine_name") + "\t" +
                        rs.getString("dosage") + "\t" +
                        rs.getString("frequency") + "\t" +
                        rs.getString("reminder_time")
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