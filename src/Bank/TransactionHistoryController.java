package Bank;

import java.io.IOException;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class TransactionHistoryController {

    @FXML
    private TableView<Transaction> tblTransactions;

    @FXML
    private TableColumn<Transaction, String> colTransactionID;

    @FXML
    private TableColumn<Transaction, String> colType;

    @FXML
    private TableColumn<Transaction, Double> colAmount;

    @FXML
    public void initialize() {

        colTransactionID.setCellValueFactory(
                new PropertyValueFactory<>("transactionID"));

        colType.setCellValueFactory(
                new PropertyValueFactory<>("type"));

        colAmount.setCellValueFactory(
                new PropertyValueFactory<>("amount"));

        ObservableList<Transaction> transactions =
                FXCollections.observableArrayList(
                        BankData.transactions);

        tblTransactions.setItems(transactions);
    }

    @FXML
    private void back(ActionEvent event)
            throws IOException {

        Parent root = FXMLLoader.load(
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