import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class TaskPlannerApp extends Application {

    private final ObservableList<String> tasks = FXCollections.observableArrayList();

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Task Planner");

        // List that shows all tasks
        ListView<String> taskList = new ListView<>(tasks);

        // Text field to enter a new task
        TextField taskInput = new TextField();
        taskInput.setPromptText("Write a task...");

        // Button to add task
        Button addButton = new Button("Add");
        addButton.setOnAction(e -> {
            String text = taskInput.getText().trim();
            if (!text.isEmpty()) {
                tasks.add("[ ] " + text);
                taskInput.clear();
            }
        });

        // Button to mark selected task as complete
        Button completeButton = new Button("Mark as complete");
        completeButton.setOnAction(e -> {
            int selectedIndex = taskList.getSelectionModel().getSelectedIndex();
            if (selectedIndex >= 0) {
                String currentTask = tasks.get(selectedIndex);
                if (!currentTask.startsWith("[✓]")) {
                    tasks.set(selectedIndex, currentTask.replaceFirst("\\[ \\]", "[✓]"));
                }
            }
        });

        // Button to remove selected task
        Button removeButton = new Button("Remove");
        removeButton.setOnAction(e -> {
            int selectedIndex = taskList.getSelectionModel().getSelectedIndex();
            if (selectedIndex >= 0) {
                tasks.remove(selectedIndex);
            }
        });

        // Layout
        HBox inputBox = new HBox(10, taskInput, addButton);
        HBox buttonBox = new HBox(10, completeButton, removeButton);
        VBox root = new VBox(10, taskList, inputBox, buttonBox);
        root.setPrefSize(400, 300);
        root.setStyle("-fx-padding: 10; -fx-background-color: #f4f4f4;");

        primaryStage.setScene(new Scene(root));
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
