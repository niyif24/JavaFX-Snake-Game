package com.snake.snakegamev2;

import javafx.animation.AnimationTimer;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import javafx.scene.control.Button;

import java.awt.*;
import java.io.IOException;
import java.util.List;

public class View
{

    // Model
    Model model;

    // Controller
    Controller controller;

    private AnimationTimer gameLoop;
    private Scene scene;
    private BorderPane root;
    private Canvas canvas;
    private HBox hBox;
    public int count=0;

    private Stage stage;

    /* UI layout:
       stage -> scene -> BorderPane(root) -> nodes(canvas, hBox) -> Game objects(snake, food)
     */

    // Load the image
    private Image background = ImageUtil.images.get("UI-background");
    private Image fail = ImageUtil.images.get("game-scene-01");

    // GETTERS
    public AnimationTimer getGameLoop() { return gameLoop; }

    public Scene getScene() { return scene; }

    public BorderPane getRoot() { return root; }

    public Canvas getCanvas() { return canvas; }

    public HBox gethBox() { return hBox; }

    public Image getBackground() { return background; }

    public Image getFail() { return fail; }

    // SETTERS
    public void setGameLoop(AnimationTimer g) { gameLoop = g; }

    public void setScene(Scene s) { scene = s; }

    public void setRoot(BorderPane r) { root = r; }

    public void setCanvas(Canvas c) { canvas = c; }

    public void sethBox(HBox v) { hBox = v; }

    public void setBackground(Image bg) { background = bg; }

    public void setFail(Image f) { fail = f; }

    public void initialise(Model model, Controller controller, Stage primaryStage)
    {
        this.model = model;
        this.controller = controller;
        this.stage = primaryStage;

        StackPane root = new StackPane();
        root.setAlignment(Pos.CENTER);

        // Create a responsive start button
        Button startButton = new Button("Start");
        startButton.setStyle("-fx-font-size: 2em;"); // Set the font size dynamically

        // Handle button click event
        startButton.setOnAction(event -> {
            // start running game view
            try {
                model.initialise(controller, this, "Jimmy");
                controller.initialise(model, this);
                initialiseGameView();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });

        // Add the button to the root stack pane
        root.getChildren().add(startButton);

        // Set up the scene
        Scene scene = new Scene(root, 400, 300);

        // Resize the button when the window size changes
        scene.widthProperty().addListener((observable, oldValue, newValue) -> {
            double fontSize = newValue.doubleValue() / 20; // Adjust the scaling factor as needed
            startButton.setStyle("-fx-font-size: " + fontSize + "px;");
        });

        primaryStage.setTitle("Main Menu");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public void initialiseGameView() throws IOException
    {
        this.root = new BorderPane();
        this.scene = new Scene(root);
        this.canvas = new Canvas(model.getGameWidth(), model.getGameHeight());
        this.hBox = new HBox();

        canvas.setFocusTraversable(true);
        canvas.setOnKeyPressed(keyEvent -> controller.keyPressed(keyEvent.getCode()));
        // Adding nodes to BorderPane
        root.setCenter(canvas);
        root.setTop(hBox);

        GraphicsContext gc = canvas.getGraphicsContext2D();

        stage.setTitle("Snake Game");
        stage.setScene(scene);
        stage.show();

        startGameLoop(gc);
    }

    public void startGameLoop(GraphicsContext gc)
    {
        Snake snake = model.getSnake();

        gameLoop = new AnimationTimer()
        {
            long lastUpdate = 0;

            @Override
            public void handle(long now)
            {
                System.out.println(model.getSnake().name);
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
                    restartGame(gc, snake);
                }

                lastUpdate = now;
            }
        };
        gameLoop.start();
    }
    public void drawSnake(GraphicsContext gc, Snake snake)
    {
        gc.save(); // Save the current state of the GraphicsContext
        gc.translate(snake.getX_coord() + (double) snake.getWidth() / 2, snake.getY_coord() + (double) snake.getHeight() / 2);
        gc.rotate(snake.getRotate()); //  applies rotation to the canvas
        drawSnakeHead(gc, snake);
        gc.restore(); // Restore the GraphicsContext to its previous state
        drawSnakeBody(gc, snake);
    }
    public void drawSnakeHead(GraphicsContext gc, Snake snake)
    {
        Image snakeHead = ImageUtil.images.get("snake-head-right");
        gc.drawImage(snakeHead, (double) -snake.getWidth()/2, (double) -snake.getHeight()/2, snake.getWidth(), snake.getHeight());
    }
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
    public void drawFood(GraphicsContext gc)
    {
        Food food = model.getFood();
        gc.drawImage(food.getImage(), food.getX_coord(), food.getY_coord());
    }
    public void drawBackground(GraphicsContext gc, Image background)
    {
        gc.drawImage(background, 0, 0, model.getGameWidth(), model.getGameHeight());
    }
    public void updateView(Snake snake)
    {
        // called by animation timer every time
        controller.eatenFood(snake); // checks if the food is eaten
        controller.move(); // allows movement of snake
        controller.getNewFood(); // creating a new food object
    }

    public void restartGame(GraphicsContext gc, Snake snake)
    {
        controller.handleGameOver(gc);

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
}
