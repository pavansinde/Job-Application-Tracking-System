import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class JobDAO {

    public void addJob(String company, String role, String location) {
        String query = "INSERT INTO jobs (company_name, job_role, location) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, company);
            ps.setString(2, role);
            ps.setString(3, location);

            ps.executeUpdate();
            System.out.println("Job added successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewJobs() {
        String query = "SELECT * FROM jobs";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                System.out.println(
                    rs.getInt("job_id") + " | " +
                    rs.getString("company_name") + " | " +
                    rs.getString("job_role") + " | " +
                    rs.getString("location")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
