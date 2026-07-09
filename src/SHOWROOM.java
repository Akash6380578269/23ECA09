import java.sql.*;
import java.util.*;

public class SHOWROOM {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String url = "jdbc:mysql://localhost:3306/SHOWROOM1";
        String username = "root";
        String password = "Akash@123";
        try{
            Connection con=DriverManager.getConnection(url, username,password);
            while(true){
                System.out.println("Enter the Choice");
                System.out.println("1. Insert");
                System.out.println("2. GetVechicle");
                System.out.println("3. GetVechicle By id");
                System.out.println("4. GetVechicle By Brand");
                System.out.println("5. Udate Vechicle");
                System.out.println("6. Delete Vechicle");
                System.out.println("0. Exit");

                int choice= sc.nextInt();

                switch(choice) {

                    case 0:
                        con.close();
                        sc.close();
                        System.out.println("stops");
                        System.exit(0);
                        break;

                    case 1:
                        String sql = "INSERT INTO vehicle VALUES(?, ?, ?, ?)";

                        PreparedStatement ps = con.prepareStatement(sql);
                        System.out.println("Enter vid");
                        int id = sc.nextInt();
                        // sc.nextLine();
                        System.out.println("year");
                        int year = sc.nextInt();
                        sc.nextLine();
                        System.out.println("Enter Vname");
                        String vname = sc.nextLine();
                        System.out.println("Enter brand");
                        String brand = sc.nextLine();

                        ps.setInt(1, id);
                        ps.setInt(2, year);
                        ps.setString(3, vname);
                        ps.setString(4, brand);
                        int row = ps.executeUpdate();
                        System.out.print(row);

                        ps.close();
                       // con.close();
                        break;

                    case 2:
                        Statement stmt = con.createStatement();
                        ResultSet rs = stmt.executeQuery("SELECT * FROM vehicle");

                        while (rs.next()) {
                            System.out.println(
                                    rs.getInt(1) + " " +
                                            rs.getInt(2) + " " +
                                            rs.getString(3) + " " +
                                            rs.getString(4)
                            );
                        }

                        rs.close();
                        stmt.close();
                        //con.close();
                        break;

                    case 3:
                        sql = " SELECT * From vehicle " +
                                "where vehicle_id=?";

                        ps = con.prepareStatement(sql);
                        System.out.println("Enter vid");
                        id = sc.nextInt();
                        ps.setInt(1, id);
                        rs=ps.executeQuery();
                        while (rs.next()) {
                            System.out.println(
                                    rs.getInt(1) + " " +
                                            rs.getInt(2) + " " +
                                            rs.getString(3) + " " +
                                            rs.getString(4)
                            );
                        }

                        rs.close();
                        //stmt.close();
                       // con.close();
                        break;



                    case 4:
                        sql = " SELECT * From vehicle " +
                                "where brand=?";

                        ps = con.prepareStatement(sql);
                        System.out.println("Enter brand");
                        sc.nextLine();
                        brand = sc.nextLine();
                        ps.setString(1, brand);
                        rs=ps.executeQuery();
                        while (rs.next()) {
                            System.out.println(
                                    rs.getInt(1) + " " +
                                            rs.getInt(2) + " " +
                                            rs.getString(3) + " " +
                                            rs.getString(4)
                            );
                        }

                        rs.close();
                        //stmt.close();
                       // con.close();
                        break;

                    case 5:
                        sql = "UPDATE vehicle\n" +
                                "SET brand = ?\n" +
                                "WHERE vehicle_id= ?";

                        ps = con.prepareStatement(sql);
                        System.out.println("Enter id");
                        id=sc.nextInt();
                        sc.nextLine();
                        System.out.println("brand");
                        brand=sc.nextLine();
                        ps.setInt(2, id);
                        ps.setString(1, brand);


                         row=ps.executeUpdate();
                        System.out.println(row);

                        ps.close();
                      //  con.close();
                        break;

                    case 6:
                        sql = "delete from vehicle\n" +
                                "WHERE vehicle_id= ?";

                        ps = con.prepareStatement(sql);
                        System.out.println("Enter id");
                        id=sc.nextInt();
                        //sc.nextLine();
                        ps.setInt(1, id);
                    //    ps.setString(1, brand);


                        row=ps.executeUpdate();
                        System.out.println(row);

                        ps.close();
                        //con.close();
                        break;

                }






            }
        }
        catch (Exception e){
            e.printStackTrace();
        }

    }
}
