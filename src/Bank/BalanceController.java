package Bank;

import java.io.IOException;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class BalanceController {

    @FXML
    private TextField txtAccountNumber;

    @FXML
    private Label lblBalance;

    @FXML
    private void search() {

        String customerID =
                txtAccountNumber.getText();

        for (Customer customer :
                BankData.customers) {

            if (customer.getCustomerID()
                    .equals(customerID)) {

                lblBalance.setText(
                        "P" +
                        customer.getBalance());

                return;
            }
        }

        lblBalance.setText(
                "Customer Not Found");
    }

    @FXML
    private void back(ActionEvent event)
            throws IOException {

        Parent root = FXMLLoader.load(
                getClass().getResource(
                        "/Resources/dashboard.fxml"));

        Stage stage = (Stage) ((Node) event.getSource())
                .getScene()
                .getWindow();

        stage.setScene(new Scene(root));
        stage.show();
    }
}