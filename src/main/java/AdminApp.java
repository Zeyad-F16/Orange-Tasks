import java.sql.*;
import java.util.Scanner;

public class AdminApp {
    public static void main(String[] args) {
        String url = "jdbc:mariadb://localhost:3306/admins";
        String user = "root";
        String pass = "root";

        try (Connection conn = DriverManager.getConnection(url, user, pass);
             Scanner sc = new Scanner(System.in)) {

//            String insert = "INSERT INTO admin (name, email, password) VALUES (?, ?, ?)";
//            try (PreparedStatement p = conn.prepareStatement(insert)) {
//                p.setString(1, "Ali");
//                p.setString(2, "ali@example.com");
//                p.setString(3, "123");
//                p.executeUpdate();
//
//                p.setString(1, "Omar");
//                p.setString(2, "omar@example.com");
//                p.setString(3, "456");
//                p.executeUpdate();
//
//                p.setString(1, "Sara");
//                p.setString(2, "sara@example.com");
//                p.setString(3, "789");
//                p.executeUpdate();
//            }

            System.out.print("Enter the ID: ");
            int id = sc.nextInt();
            String select = "SELECT * FROM admin WHERE id = ?";
            try (PreparedStatement p = conn.prepareStatement(select)) {
                p.setInt(1, id);
                ResultSet rs = p.executeQuery();
                if (rs.next()) {
                    System.out.println("ID: " + rs.getInt("id"));
                    System.out.println("Name: " + rs.getString("name"));
                    System.out.println("Email: " + rs.getString("email"));
                    System.out.println("Password: " + rs.getString("password"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
