import java.sql.*;
public class ATM {

    private Connection con;
    private int userId;
    private int accountId;

    public ATM() {
        con = DBConnection.getConnection();
    }

    // LOGIN ---------------------------------
    public boolean login(String username, String pin) {
        try {
            String q = "SELECT * FROM users WHERE username=? AND pin=?";
            PreparedStatement ps = con.prepareStatement(q);
            ps.setString(1, username);
            ps.setString(2, pin);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                userId = rs.getInt("user_id");

                // Get account_id
                q = "SELECT account_id FROM accounts WHERE user_id=?";
                ps = con.prepareStatement(q);
                ps.setInt(1, userId);
                rs = ps.executeQuery();

                if (rs.next()) {
                    accountId = rs.getInt("account_id");
                }

                return true;
            }

        } catch (Exception e) {
            System.out.println(e);
        }
        return false;
    }

    // CHECK BALANCE --------------------------
    public double checkBalance() {
        try {
            String q = "SELECT balance FROM accounts WHERE account_id=?";
            PreparedStatement ps = con.prepareStatement(q);
            ps.setInt(1, accountId);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getDouble("balance");
            }
        } catch (Exception e) { }
        return 0;
    }

    // DEPOSIT --------------------------------
    public void deposit(double amount) {
        try {
            String q = "UPDATE accounts SET balance = balance + ? WHERE account_id=?";
            PreparedStatement ps = con.prepareStatement(q);
            ps.setDouble(1, amount);
            ps.setInt(2, accountId);
            ps.executeUpdate();

            saveTransaction("DEPOSIT", amount);
            System.out.println("Deposit Successful!");
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // WITHDRAW -------------------------------
    public void withdraw(double amount) {
        try {
            if (checkBalance() >= amount) {
                String q = "UPDATE accounts SET balance = balance - ? WHERE account_id=?";
                PreparedStatement ps = con.prepareStatement(q);
                ps.setDouble(1, amount);
                ps.setInt(2, accountId);
                ps.executeUpdate();

                saveTransaction("WITHDRAW", amount);
                System.out.println("Withdrawal Successful!");

            } else {
                System.out.println("Insufficient Balance!");
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // TRANSACTION HISTORY --------------------
    public void transactionHistory() {
        try {
            String q = "SELECT * FROM transactions WHERE account_id=?";
            PreparedStatement ps = con.prepareStatement(q);
            ps.setInt(1, accountId);
            ResultSet rs = ps.executeQuery();

            System.out.println("\n--- Transaction History ---");
            while (rs.next()) {
                System.out.println(
                    rs.getInt("trans_id") + " | " +
                    rs.getString("type") + " | " +
                    rs.getDouble("amount") + " | " +
                    rs.getTimestamp("date")
                );
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }
 // CHANGE PIN ---------------------------------------
    public void changePin(String oldPin, String newPin) {
        try {
            // Verify old pin
            String q = "SELECT * FROM users WHERE user_id=? AND pin=?";
            PreparedStatement ps = con.prepareStatement(q);
            ps.setInt(1, userId);
            ps.setString(2, oldPin);

            ResultSet rs = ps.executeQuery();

            if (!rs.next()) {
                System.out.println("Old PIN is incorrect!");
                return;
            }

            // Update new pin
            q = "UPDATE users SET pin=? WHERE user_id=?";
            ps = con.prepareStatement(q);
            ps.setString(1, newPin);
            ps.setInt(2, userId);
            ps.executeUpdate();

            System.out.println("PIN changed successfully!");
        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }


    // SAVE TRANSACTION -----------------------
    private void saveTransaction(String type, double amount) {
        try {
            String q = "INSERT INTO transactions(account_id, type, amount) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(q);
            ps.setInt(1, accountId);
            ps.setString(2, type);
            ps.setDouble(3, amount);
            ps.executeUpdate();
        } catch (Exception e) { }
    }
}
