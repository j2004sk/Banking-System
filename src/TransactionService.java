import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class TransactionService {

    public static void addTransaction(String accNo, String type, double amt) throws Exception {
        Connection con = DBConnection.getConnection();

        String sql = "INSERT INTO transactions(account_number,txn_type,amount) VALUES(?,?,?)";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, accNo);
        ps.setString(2, type);
        ps.setDouble(3, amt);
        ps.executeUpdate();
    }

    public static void showHistory(String accNo) throws Exception {
        Connection con = DBConnection.getConnection();

        String sql = "SELECT * FROM transactions WHERE account_number=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, accNo);
        ResultSet rs = ps.executeQuery();

        System.out.println("---- Transaction History ----");
        while (rs.next()) {
            System.out.println(
                rs.getString("txn_type") + " | " +
                rs.getDouble("amount") + " | " +
                rs.getTimestamp("txn_date")
            );
        }
    }
}
