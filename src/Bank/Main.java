package Bank;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        System.out.println(
        Main.class.getResource("/Resources/Login.fxml"));
        FXMLLoader loader = new FXMLLoader(
        Main.class.getResource("/Resources/Login.fxml"));

        Scene scene =
                new Scene(loader.load());

        stage.setTitle("Banking System");

        stage.setScene(scene);

        stage.show();
    }

    public static void main(String[] args) {

        launch(args);

    }
}