import java.sql.*;
import java.util.Scanner;

public class UserService {

    public static int registerUser() throws Exception {
        Scanner sc = new Scanner(System.in);
        Connection con = DBConnection.getConnection();

        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.print("Password: ");
        String pass = sc.nextLine();

        String sql = "INSERT INTO users(name,email,password) VALUES(?,?,?)";
        PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
        ps.setString(1, name);
        ps.setString(2, email);
        ps.setString(3, pass);
        ps.executeUpdate();

        ResultSet rs = ps.getGeneratedKeys();
        rs.next();
        int userId = rs.getInt(1);

        System.out.println("Registration successful!");
        return userId;
    }

    public static int loginUser() throws Exception {
        Scanner sc = new Scanner(System.in);
        Connection con = DBConnection.getConnection();

        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.print("Password: ");
        String pass = sc.nextLine();

        String sql = "SELECT user_id FROM users WHERE email=? AND password=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, email);
        ps.setString(2, pass);

        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            return rs.getInt("user_id");
        }
        return -1;
    }
}
