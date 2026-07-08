import java.sql.*;

public class TestJDBC {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/COMPANY";
        String username = "root";
        String password = "Akash@123";

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connect to Database
            Connection con = DriverManager.getConnection(url, username, password);

            System.out.println("Connected Successfully!");

            Statement stmt = con.createStatement();

            ResultSet rs = stmt.executeQuery("SELECT * FROM Employee");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("emp_id") + " " +
                                rs.getString("name") + " " +
                                rs.getInt("salary") + " " +
                                rs.getInt("dept_id")
                );
            }

            rs.close();
            stmt.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}