package Bank;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class TransactionDAO {

    public static void addTransaction(
            Transaction transaction) {

        try {

            Connection conn =
                    DBConnection.getConnection();

            String sql =
                    "INSERT INTO TransactionHistory "
                    + "(TransactionID, "
                    + "CustomerID, "
                    + "TransactionDate, "
                    + "TransactionType, "
                    + "Amount, "
                    + "Description) "
                    + "VALUES (?, ?, ?, ?, ?, ?)";

            PreparedStatement pst =
                    conn.prepareStatement(sql);

            pst.setString(
                    1,
                    transaction.getTransactionID());

            pst.setString(
                    2,
                    transaction.getCustomerID());

            pst.setString(
                    3,
                    transaction.getDate());

            pst.setString(
                    4,
                    transaction.getType());

            pst.setDouble(
                    5,
                    transaction.getAmount());

            pst.setString(
                    6,
                    transaction.getDescription());

            pst.executeUpdate();

            pst.close();
            conn.close();

            System.out.println(
                    "Transaction Saved To Database");

        } catch(Exception e) {

            e.printStackTrace();
        }
    }
}