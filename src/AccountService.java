import java.sql.*;
import java.util.UUID;

public class AccountService {

    public static String createAccount(int userId) throws Exception {
        Connection con = DBConnection.getConnection();
        String accNo = "ACC" + UUID.randomUUID().toString().substring(0, 8);

        String sql = "INSERT INTO accounts(user_id,account_number,balance) VALUES(?,?,0)";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, userId);
        ps.setString(2, accNo);
        ps.executeUpdate();

        System.out.println("Account created: " + accNo);
        return accNo;
    }

    public static void deposit(String accNo, double amt) throws Exception {
        Connection con = DBConnection.getConnection();

        String sql = "UPDATE accounts SET balance = balance + ? WHERE account_number=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setDouble(1, amt);
        ps.setString(2, accNo);
        ps.executeUpdate();

        TransactionService.addTransaction(accNo, "DEPOSIT", amt);
        System.out.println("Deposit successful");
    }

    public static void withdraw(String accNo, double amt) throws Exception {
        Connection con = DBConnection.getConnection();

        String check = "SELECT balance FROM accounts WHERE account_number=?";
        PreparedStatement ps = con.prepareStatement(check);
        ps.setString(1, accNo);
        ResultSet rs = ps.executeQuery();
        rs.next();

        if (rs.getDouble("balance") >= amt) {
            String sql = "UPDATE accounts SET balance = balance - ? WHERE account_number=?";
            ps = con.prepareStatement(sql);
            ps.setDouble(1, amt);
            ps.setString(2, accNo);
            ps.executeUpdate();

            TransactionService.addTransaction(accNo, "WITHDRAW", amt);
            System.out.println("Withdrawal successful");
        } else {
            System.out.println("Insufficient balance");
        }
    }

    public static void checkBalance(String accNo) throws Exception {
        Connection con = DBConnection.getConnection();

        String sql = "SELECT balance FROM accounts WHERE account_number=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, accNo);
        ResultSet rs = ps.executeQuery();
        rs.next();

        System.out.println("Balance: ₹" + rs.getDouble("balance"));
    }
}
