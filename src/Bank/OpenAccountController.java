package Bank;

import java.io.IOException;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class OpenAccountController {

    @FXML
    private TextField txtCustomerID;

    @FXML
    private TextField txtFirstName;

    @FXML
    private TextField txtLastName;

    @FXML
    private TextField txtAddress;

    @FXML
    private TextField txtPhone;

    @FXML
    private TextField txtEmail;

    @FXML
    private ComboBox<String> cmbAccountType;

    @FXML
    public void initialize() {

        cmbAccountType.setItems(
                FXCollections.observableArrayList(
                        "Savings Account",
                        "Investment Account",
                        "Cheque Account"));
    }

    @FXML
    private void createAccount() {

        try {

            Customer customer =
                    new Customer(
                            txtCustomerID.getText(),
                            txtFirstName.getText(),
                            txtLastName.getText(),
                            cmbAccountType.getValue());

            BankData.customers.add(customer);

            CustomerDAO.addCustomer(customer);

            System.out.println(
                    "Customer Added Successfully");

            System.out.println(
                    "Customer ID: "
                    + customer.getCustomerID());

            System.out.println(
                    "Customer Name: "
                    + customer.getFirstName()
                    + " "
                    + customer.getLastName());

            System.out.println(
                    "Account Type: "
                    + customer.getAccountType());

        } catch(Exception e) {

            e.printStackTrace();
        }
    }

    @FXML
    private void clear() {

        txtCustomerID.clear();
        txtFirstName.clear();
        txtLastName.clear();
        txtAddress.clear();
        txtPhone.clear();
        txtEmail.clear();

        cmbAccountType.setValue(null);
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

        stage.setScene(new Scene(root));
        stage.show();
    }
}