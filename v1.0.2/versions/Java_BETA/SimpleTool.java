import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.io.File;
import java.io.IOException;

public class SimpleTool extends Application {

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Simple Tool");

        VBox layout = new VBox(10);
        layout.setAlignment(Pos.CENTER);

        // Creating buttons for menu options
        Button taskManagerButton = new Button("Start Task Manager");
        Button registryButton = new Button("Start Registry Editor");
        Button explorerButton = new Button("Start File Explorer");
        Button cmdButton = new Button("Start Command Prompt");
        Button restartExplorerButton = new Button("Restart Explorer");
        Button shutdownButton = new Button("Shutdown PC");
        Button closeButton = new Button("Close Program");
        Button creatorInfoButton = new Button("Get Information About Creator");
        Button restartPCButton = new Button("Restart PC");
        Button restartAppButton = new Button("Restart Program");
        Button exitButton = new Button("Exit Without Action");

        // Button actions
        taskManagerButton.setOnAction(e -> executeCommand("taskmgr.exe"));
        registryButton.setOnAction(e -> executeCommand("regedit.exe"));
        explorerButton.setOnAction(e -> executeCommand("explorer.exe"));
        cmdButton.setOnAction(e -> executeCommand("cmd.exe"));
        restartExplorerButton.setOnAction(e -> executeCommand("taskkill", "/f", "/im", "explorer.exe", "&&", "start", "explorer.exe"));
        shutdownButton.setOnAction(e -> executeCommand("shutdown", "-s", "-t", "10"));
        closeButton.setOnAction(e -> {
            System.out.println("See you later...");
            primaryStage.close();
        });
        creatorInfoButton.setOnAction(e -> {
            System.out.println("Creator info goes here...");
        });
        restartPCButton.setOnAction(e -> executeCommand("shutdown", "-r", "-t", "10"));
        restartAppButton.setOnAction(e -> restartApp(primaryStage));
        exitButton.setOnAction(e -> primaryStage.close());

        // Adding buttons to layout
        layout.getChildren().addAll(taskManagerButton, registryButton, explorerButton, cmdButton, restartExplorerButton,
                shutdownButton, closeButton, creatorInfoButton, restartPCButton, restartAppButton, exitButton);

        // Set up the scene
        Scene scene = new Scene(layout, 300, 400);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    // Method to execute system commands (using a list of arguments)
    private void executeCommand(String... command) {
        try {
            ProcessBuilder processBuilder = new ProcessBuilder(command);
            processBuilder.start();
        } catch (IOException e) {
            System.err.println("Error executing command: " + String.join(" ", command));
            e.printStackTrace();
        }
    }

    // Method to restart the app
    private void restartApp(Stage stage) {
        try {
            String javaBin = System.getProperty("java.home") + "/bin/java";
            File currentJar = new File(SimpleTool.class.getProtectionDomain().getCodeSource().getLocation().toURI());
            if (!currentJar.getName().endsWith(".jar")) {
                System.out.println("Not running as a JAR. Restart functionality will not work.");
                return;
            }
            ProcessBuilder builder = new ProcessBuilder(javaBin, "-jar", currentJar.getPath());
            builder.start();
            stage.close(); // Close the current application
        } catch (IOException e) {
            System.err.println("Error restarting application.");
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
