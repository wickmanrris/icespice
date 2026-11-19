package Bank;

import java.io.IOException;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class WithdrawController {

    @FXML
    private TextField txtAccountNumber;

    @FXML
    private TextField txtAmount;

    @FXML
    private void withdraw() {

        try {

            String customerID =
                    txtAccountNumber.getText();

            double amount =
                    Double.parseDouble(
                            txtAmount.getText());

            for(Customer customer :
                    BankData.customers) {

                if(customer.getCustomerID()
                        .equals(customerID)) {

                    boolean success =
                            customer.withdraw(amount);

                    if(success) {

                        Transaction transaction =
                                new Transaction(
                                        "T"
                                        + (BankData.transactions.size() + 1),
                                        customerID,
                                        "19/11/2026",
                                        "Withdraw",
                                        amount,
                                        "Cash Withdrawal");

                        BankData.transactions.add(
                                transaction);

                        TransactionDAO.addTransaction(
                                transaction);

                        showAlert(
                                "Success",
                                "Withdrawal Successful\nBalance: P"
                                        + customer.getBalance());

                    } else {

                        showAlert(
                                "Error",
                                "Withdrawal Not Allowed");
                    }

                    return;
                }
            }

            showAlert(
                    "Error",
                    "Customer Not Found");

        } catch(Exception e) {

            showAlert(
                    "Error",
                    "Invalid Amount");
        }
    }

    @FXML
    private void clear() {

        txtAccountNumber.clear();
        txtAmount.clear();
    }

    @FXML
    private void back(ActionEvent event)
            throws IOException {

        Parent root =
                FXMLLoader.load(
                        getClass().getResource(
                                "/Resources/dashboard.fxml"));

        Stage stage =
                (Stage)((Node)event.getSource())
                        .getScene()
                        .getWindow();

        stage.setScene(
                new Scene(root));

        stage.show();
    }

    private void showAlert(
            String title,
            String message) {

        Alert alert =
                new Alert(
                        Alert.AlertType.INFORMATION);

        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);

        alert.showAndWait();
    }
}