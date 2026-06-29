package ec.edu.espoch.calculadora4;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import java.io.IOException;
 
public class App extends Application {
 
    private static Scene scene;
 
    @Override
    public void start(Stage stage) throws IOException {
        Parent root = loadFXML("InterfasCalculadora");
 
        if (root instanceof StackPane) {
            StackPane sp = (StackPane) root;
            sp.setPrefWidth(Double.MAX_VALUE);
            sp.setPrefHeight(Double.MAX_VALUE);
        }
 
        scene = new Scene(root);
        stage.setTitle("Calculadora - ESPOCH");
        stage.setMaximized(true);
        stage.setScene(scene);
        stage.show();
 
        scene.widthProperty().addListener((o, ov, nv) -> root.prefWidth(nv.doubleValue()));
        scene.heightProperty().addListener((o, ov, nv) -> root.prefHeight(nv.doubleValue()));
    }
 
    static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }
 
    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        return fxmlLoader.load();
    }
 
    public static void main(String[] args) {
        launch();
    }
}