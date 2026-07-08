import java.sql.*;

public class EmployeeDemo {

    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/COMPANY";
        String username = "root";
        String password = "Akash@123";

        try {
           //  Class.forName("com.mysql.cj.jdbc.Driver");
             Connection con = DriverManager.getConnection(url, username , password);
             System.out.println("Connection Succesfully!");
             String sql = "SELECT * FROM Employee WHERE emp_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1,101);

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                System.out.println(
                                rs.getInt("emp_id") + " " +
                                rs.getString("name") + " " +
                                rs.getInt("salary") + " " +
                                rs.getInt("dept_id")
                );
            }

            rs.close();
            ps.close();
            con.close();

        } catch (SQLException ex) {
            throw new RuntimeException(ex);
        }


    }

    }

