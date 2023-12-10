package com.snake.snakegamev2;

import javafx.application.Application;
import javafx.stage.Stage;

import java.io.IOException;

public class SnakeMain extends Application
{
    @Override
    public void start(Stage primaryStage) throws IOException
    {
        // Model
        Model model = new Model();

        // View
        View view = new View();

        // Controller
        Controller controller = new Controller();

        // Initialising game...
        view.initialise(model, controller, primaryStage);
    }

    public static void main(String[] args) {
        launch();
    }
}