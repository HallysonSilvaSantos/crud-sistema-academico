package org.crudsistemaacademico;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/menu-principal.fxml"));
        Scene scene = new Scene(loader.load(), 900, 600); // tamanho inicial

        primaryStage.setTitle("Sistema Acadêmico");
        primaryStage.setScene(scene);

        // mesmo padrão para todas as janelas
        primaryStage.setMinWidth(900);
        primaryStage.setMinHeight(600);
        primaryStage.setResizable(true); // permite expandir/maximizar

        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
