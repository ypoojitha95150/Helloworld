import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class HelloWorldApp1 extends Application {

    @Override
    public void start(Stage primaryStage) {
        Label helloLabel = createHelloLabel();

        BorderPane rootLayout = new BorderPane();
        rootLayout.setCenter(helloLabel);
        rootLayout.setStyle("-fx-background-color: yellow;");

        Scene scene = new Scene(rootLayout, 400, 200);

        primaryStage.setTitle("JavaFX GUI - Hello World");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private Label createHelloLabel() {
        Label label = new Label("Hello, World!");
        label.setStyle("-fx-font-size: 24px; -fx-text-fill: blue; -fx-font-family: 'Times New Roman';");
        return label;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
