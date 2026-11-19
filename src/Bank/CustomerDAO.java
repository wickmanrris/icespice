package Bank;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class CustomerDAO {

    public static void addCustomer(
            Customer customer) {

        try {

            Connection conn =
                    DBConnection.getConnection();

            String sql =
                    "INSERT INTO Customer "
                    + "(CustomerID, FirstName, LastName, AccountType, Balance) "
                    + "VALUES (?, ?, ?, ?, ?)";

            PreparedStatement pst =
                    conn.prepareStatement(sql);

            pst.setString(
                    1,
                    customer.getCustomerID());

            pst.setString(
                    2,
                    customer.getFirstName());

            pst.setString(
                    3,
                    customer.getLastName());

            pst.setString(
                    4,
                    customer.getAccountType());

            pst.setDouble(
                    5,
                    customer.getBalance());

            pst.executeUpdate();

            pst.close();
            conn.close();

            System.out.println(
                    "Customer Saved To Database");

        } catch(Exception e) {

            e.printStackTrace();
        }
    }
}