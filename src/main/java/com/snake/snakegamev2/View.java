package com.snake.snakegamev2;

import com.snake.snakegamev2.Controller;
import javafx.animation.AnimationTimer;
import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.TextInputDialog;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.scene.control.Button;
import java.awt.*;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * View component of MVC design pattern
 *
 * @author Niyi Fakoyede
 */
public class View extends SnakeMain {
    // Model
    Model model;
    // Controller
    Controller controller;

    private AnimationTimer gameLoop;
    private Scene scene;
    private BorderPane root; // no getter or setter method
    private Canvas canvas; // no getter or setter method
    private HBox hBox; // no getter or setter method
    private Stage stage; // no getter or setter method
    private Label scoreLabel; // no setter method
    private Label highscoreLabel; // no setter method
    private Button restartButton = new Button("Restart Game");
    private String enteredName = "";

    /* UI layout:
       stage -> scene -> BorderPane(root) -> nodes(canvas, hBox) -> Game objects(snake, food)
     */

    // Load the image
    private Image background = ImageUtil.images.get("UI-background"); // no getter or setter method
    private Image fail = ImageUtil.images.get("game-scene-01"); // no getter or setter method

    // GETTERS
    public AnimationTimer getGameLoop() { return gameLoop; }
    public Scene getScene() { return scene; }
    public Label getScoreLabel() { return scoreLabel; }
    public Label getHighscoreLabel() { return highscoreLabel; }
    public String getEnteredName() { return enteredName; }

    // SETTERS
    public void setScene(Scene s) { scene = s; }

    /**
     * Initialise the view object responsible for providing the UI for the game
     *
     * @param model Model is used by the view to access game objects, data and state
     * @param controller Controller is used by the view to perform any functionality
     * @param primaryStage Where the UI will be displayed
     */
    public void initialise(Model model, Controller controller, Stage primaryStage)
    {
        this.model = model;
        this.controller = controller;
        this.stage = primaryStage;

        StackPane startingRoot = new StackPane();
        startingRoot.setAlignment(Pos.CENTER);

        // Load an image
        Image image = ImageUtil.images.get("main-menu");

        // Create an ImageView and set the image
        ImageView imageView = new ImageView(image);

        // Set the fit width and fit height to match the scene size
        imageView.setFitWidth(400);
        imageView.setFitHeight(300);

        // preserve the aspect ratio
        imageView.setPreserveRatio(true);

        // Create a responsive start button
        Button startButton = new Button("Start");
        startButton.setStyle("-fx-font-size: 2em;"); // Set the font size dynamically

        // Handle button click event
        startButton.setOnAction(event -> {
            // start running game view
            try {
                model.initialise(controller, this);
                controller.initialise(model, this);
                initialiseGameView();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });

        // Add the button to the startingRoot stack pane
        startingRoot.getChildren().addAll(imageView, startButton);
        displayHighScores(startingRoot);
        StackPane.setAlignment(imageView, Pos.CENTER);
        StackPane.setAlignment(startButton, Pos.CENTER);

        // Set up the scene
        Scene scene = new Scene(startingRoot, 400, 300);

        // Resize the button when the window size changes
        scene.widthProperty().addListener((observable, oldValue, newValue) -> {
            double fontSize = newValue.doubleValue() / 20; // Adjust the scaling factor as needed
            startButton.setStyle("-fx-font-size: " + fontSize + "px;");
        });

        primaryStage.setTitle("Main Menu");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    /**
     * This method provides the game view, where the users will play the game
     *
     * @throws IOException
     */
    public void initialiseGameView() throws IOException
    {
        Snake snake = model.getSnake();

        this.root = new BorderPane();
        this.scene = new Scene(root);
        this.canvas = new Canvas(model.getGameWidth(), model.getGameHeight());
        this.hBox = new HBox();
        this.scoreLabel = new Label("SCORE: "+snake.getScore());
        this.highscoreLabel = new Label("HIGH SCORE: "+model.getMapHighScore().get(1)[0]);

        canvas.setFocusTraversable(true);
        canvas.setOnKeyPressed(keyEvent -> { controller.keyPressed(keyEvent.getCode()); });

        // configuring label
        scoreLabel.setFont(Font.font("Comic Sans MS", 20));
        scoreLabel.setStyle("-fx-text-fill: white; -fx-font-weight: bold;");

        highscoreLabel.setFont(javafx.scene.text.Font.font("Comic Sans MS", 20));
        highscoreLabel.setStyle("-fx-text-fill: gold; -fx-font-weight: bold;");

        // configuring hBox
        hBox.setStyle("-fx-background-color: black;");
        hBox.setAlignment(Pos.BOTTOM_LEFT);
        hBox.getChildren().addAll(scoreLabel, highscoreLabel);
        hBox.setSpacing(10);

        // adding nodes to BorderPane
        root.setCenter(canvas);
        root.setTop(hBox);

        GraphicsContext gc = canvas.getGraphicsContext2D();

        stage.setTitle("Snake Game");
        stage.setScene(scene);
        stage.show();

        startGameLoop(gc);
    }

    /**
     * Shows the top 10 highest scores on the home screen
     */
    private void displayHighScores(StackPane stackPane)
    {
        Map<Integer, String[]> scores = model.getMapHighScore();
        String highScores = "";

        for (Integer entry :scores.keySet())
        {
            String value = String.format("%s %s\n",scores.get(entry)[1], scores.get(entry)[0]);
            highScores += value;
        }

        Label highScoreLabel = new Label(highScores);

        // configuring label
        highScoreLabel.setFont(Font.font("Comic Sans MS", 15));
        highScoreLabel.setStyle("-fx-text-fill: white; -fx-font-weight: bold;");

        stackPane.getChildren().add(highScoreLabel);
        StackPane.setAlignment(highScoreLabel, Pos.CENTER_LEFT);
    }

    /**
     * Alters the view depending on if the game is paused or not
     */
    public void pausedView()
    {
        Map<Integer, String[]> highScores = model.getMapHighScore();
        int lowestHighest = Integer.parseInt(highScores.get(highScores.size())[0]);

        // check if the game is paused and displays or removes restart button accordingly
        if(model.getPaused()){ hBox.getChildren().addAll(restartButton); }
        else { hBox.getChildren().remove(restartButton); }

        // handle button click event
        restartButton.setOnAction(e -> {

            // recording highscore of player
            if(model.getSnake().getScore() > lowestHighest ) { getPlayerName(); }

            // goes back to main menu when button is pressed reinitialising model for the new game state
            initialise(new Model(), new Controller(), stage);
        });
    }

    /**
     * Starts the game loop
     *
     * @param gc Used to draw images
     */
    public void startGameLoop(GraphicsContext gc)
    {
        Snake snake = model.getSnake();

        gameLoop = new AnimationTimer()
        {
            long lastUpdate = 0;

            @Override
            public void handle(long now)
            {
                if(lastUpdate == 0){
                    lastUpdate = now;
                }
                // update game logic
                updateView(snake);

                // every frame it redraws the game
                gc.clearRect(0, 0, model.getGameWidth(), model.getGameHeight());

                drawBackground(gc, background);

                drawFood(gc);

                drawSnake(gc, snake);

                if(!snake.getAlive())
                {
                    System.out.println("Snake not alive");
                    restartGame();
                }

                lastUpdate = now;
            }
        };
        gameLoop.start();
    }

    /**
     * Draws the snake on the board in its updated position every frame
     *
     * @param gc Used to draw images
     * @param snake Snake object
     */
    public void drawSnake(GraphicsContext gc, Snake snake)
    {
        gc.save(); // Save the current state of the GraphicsContext
        gc.translate(snake.getX_coord() + (double) snake.getWidth() / 2, snake.getY_coord() + (double) snake.getHeight() / 2);
        gc.rotate(snake.getRotate()); //  applies rotation to the canvas
        drawSnakeHead(gc, snake);
        gc.restore(); // Restore the GraphicsContext to its previous state
        drawSnakeBody(gc, snake);
    }

    /**
     * Draws the snake's head on the board in its updated position every frame
     *
     * @param gc Used to draw images
     * @param snake Snake object
     */
    public void drawSnakeHead(GraphicsContext gc, Snake snake)
    {
        Image snakeHead = ImageUtil.images.get("snake-head-right");
        gc.drawImage(snakeHead, (double) -snake.getWidth()/2, (double) -snake.getHeight()/2, snake.getWidth(), snake.getHeight());
    }

    /**
     * Draws the snake's body on the board in its updated position every frame
     *
     * @param gc Used to draw images
     * @param snake Snake object
     */
    public void drawSnakeBody(GraphicsContext gc, Snake snake)
    {
        List<Point> snakeBody = snake.getBodyPoints();
        Image snakeBodyImage = ImageUtil.images.get("snake-body");
        int snakePadding = snake.getPadding();

        snakeBody.add(0, new Point(snake.getX_coord(), snake.getY_coord()));
        int length = snakeBody.size() - 1 - snakePadding;

        if (snakeBody.size() == (snake.getLength() + 1) * snakePadding) { snakeBody.remove(snakeBody.size() - 1); }

        for (int i = snakePadding; i <= length; i += snakePadding)
        {
            Point point = snakeBody.get(i);
            gc.drawImage(snakeBodyImage, point.x, point.y, snake.getWidth(), snake.getHeight());
        }
    }

    /**
     * Displays the food images
     *
     * @param gc Used to draw images
     */
    public void drawFood(GraphicsContext gc)
    {
        Food food = model.getFood();
        gc.drawImage(food.getImage(), food.getX_coord(), food.getY_coord());
    }

    /**
     * Displays the background of the game
     *
     * @param gc Used to draw images
     * @param background The images used for the background
     */
    public void drawBackground(GraphicsContext gc, Image background)
    {
        gc.drawImage(background, 0, 0, model.getGameWidth(), model.getGameHeight());
    }

    /**
     * Updates the view about any changes to the games state for the view to act accordingly
     *
     * @param snake Snake object
     */
    public void updateView(Snake snake)
    {
        // called by animation timer every time
        controller.eatenFood(snake); // checks if the food is eaten
        controller.move(); // allows movement of snake
        controller.getNewFood(); // creating a new food object
    }

    /**
     *
     * Restarts the game and creates a new Model and Controller object
     *
     */
    public void restartGame()
    {
        controller.handleGameOver();

        // load the background image
        Image backgroundImage = ImageUtil.images.get("game-scene-01");
        ImageView backgroundImageView = new ImageView(backgroundImage);

        // create a restart button
        Button restartButton = new Button("Restart");
        restartButton.setStyle("-fx-font-size: 2em;"); // Set the font size dynamically

        // create a StackPane
        StackPane stackPane = new StackPane();

        // add a button to the StackPane
        stackPane.getChildren().addAll(backgroundImageView, restartButton);
        StackPane.setAlignment(restartButton, Pos.CENTER);

        // handle button click event
        restartButton.setOnAction(e -> {
           // goes back to main menu when button is pressed reinitialising model for the new game state
            initialise(new Model(), new Controller(), stage);
        });

        root.setCenter(null);
        // set the StackPane in the center of the BorderPane
        root.setCenter(stackPane);
    }

    /**
     * Display a pop-up screen for players who are in the top 10 highest score to enter their names.
     */
    public void getPlayerName()
    {
        Stage secondaryStage = new Stage();
        secondaryStage.setTitle("High Score");

        // create a button to trigger the input dialog
        Button button = new Button("Get User Input");

        // event handler for the button
        button.setOnAction(event -> {
            // create a TextInputDialog
            TextInputDialog dialog = new TextInputDialog("Default Value");
            dialog.setTitle("User Input Dialog");
            dialog.setHeaderText("Please enter some text:");
            dialog.setContentText("Text:");

            // show the dialog and wait for user input
            Optional<String> result = dialog.showAndWait();

            // process the user input
            result.ifPresent(text -> enteredName = text);
            secondaryStage.close();
        });

        // Set the scene
        Scene scene = new Scene(button, 300, 200);
        secondaryStage.setScene(scene);

        // Show the stage
        secondaryStage.show();
    }
}