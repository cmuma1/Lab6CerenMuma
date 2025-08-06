package application;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import lotto.LottoTask;

public class MainApp extends Application {

    private TextField minField, maxField, countField;
    private Label resultLabel;

    @Override
    public void start(Stage primaryStage) {
        Label minLabel = new Label("Minimum number:");
        minField = new TextField("0");

        Label maxLabel = new Label("Maximum number:");
        maxField = new TextField("100");

        Label countLabel = new Label("Quantity of balls:");
        countField = new TextField("6");

        Button runButton = new Button("Generate Lotto Numbers");
        runButton.setOnAction(e -> runLotto());

        resultLabel = new Label("Your lotto numbers are:");

        VBox root = new VBox(10, minLabel, minField, maxLabel, maxField,
                countLabel, countField, runButton, resultLabel);

        Scene scene = new Scene(root, 400, 300);

        primaryStage.setTitle("Quick Pick Lotto");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void runLotto() {
        resultLabel.setText("Running...");
        int min = Integer.parseInt(minField.getText());
        int max = Integer.parseInt(maxField.getText());
        int count = Integer.parseInt(countField.getText());

        for (int i = 1; i <= 5; i++) {
            int runNumber = i;
            Thread t = new Thread(() -> {
                LottoTask task = new LottoTask(runNumber, min, max, count);
                task.run();
                if (runNumber == 5) {  // show last run numbers
                    Platform.runLater(() ->
                        resultLabel.setText("Your lotto numbers are: " + task.getNumbersString())
                    );
                }
            });
            t.start();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}

