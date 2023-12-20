package com.snake.snakegamev2;

import javafx.animation.AnimationTimer;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.stage.Stage;
import java.awt.*;
import java.io.File;
import java.util.List;
import java.util.Map;

/**
 * Controller component of MVC design pattern, handles game logic and functionality
 *
 * @author Niyi Fakoyede
 */
public class Controller {
    private Model model;
    private View view;
    private boolean changed = false;

    /**
     * Initialise the controller object responsible for handling game logic and functionality
     *
     * @param model Model component
     * @param view View component
     */
    public void initialise(Model model, View view)
    {
        this.model = model;
        this.view = view;
    }

    /**
     * Handles keys presses by the user
     *
     * @param keyCode Identify which key was pressed
     */
    public void keyPressed(KeyCode keyCode) {
        Snake snake = model.getSnake();
        // Checks the key
        switch (keyCode)
        {
            case UP -> {
                if (!snake.getDown() && !model.getPaused()) { // making sure the snake does not turn 180 degrees
                    snake.setUp(true);
                    snake.setLeft(false);
                    snake.setRight(false);
                    snake.setRotate(270);
                }
            }
            case DOWN -> { // making sure the snake does not turn 180 degrees
                if (!snake.getUp() && !model.getPaused()) {
                    snake.setDown(true);
                    snake.setLeft(false);
                    snake.setRight(false);
                    snake.setRotate(90);
                }
            }
            case LEFT -> { // making sure the snake does not turn 180 degrees
                if (!snake.getRight() && !model.getPaused()) {
                    snake.setUp(false);
                    snake.setDown(false);
                    snake.setLeft(true);
                    snake.setRotate(180);
                }
            }
            case RIGHT -> { // making sure the snake does not turn 180 degrees
                if (!snake.getLeft() && !model.getPaused()) {
                    snake.setUp(false);
                    snake.setDown(false);
                    snake.setRight(true);
                    snake.setRotate(0);
                }
            }
            case P -> { // pauses game
                AnimationTimer gameLoop = view.getGameLoop();
                boolean paused = model.getPaused();
                if(!paused){
                    gameLoop.stop();
                    model.setPaused(true);
                    view.pausedView();
                }
                else{
                    model.setPaused(false);
                    view.pausedView();
                    gameLoop.start();
                }
            }
            default -> {
            }
        }
    }

    /**
     *  Allows for the snake to move
     */
    public void move()
    {
        Snake snake = model.getSnake();
        int difference;
        // Allows the snake to move
        if (snake.getUp())
        {
            difference = snake.getY_coord() - snake.getSpeed_XY();
            snake.setY_coord(difference);
        } else if (snake.getDown())
        {
            difference = snake.getY_coord() + snake.getSpeed_XY();
            snake.setY_coord(difference);
        } else if (snake.getLeft())
        {
            difference = snake.getX_coord() - snake.getSpeed_XY();
            snake.setX_coord(difference);

        } else if (snake.getRight())
        {
            difference = snake.getX_coord() + snake.getSpeed_XY();
            snake.setX_coord(difference);
        }

        eatenBody(snake);
        outOfBounds();
    }

    /**
     * Checks if the food has been eaten by the snake
     *
     * @param snake Snake Object
     */
    public void eatenFood(Snake snake)
    {
        Food food = model.getFood();

        // check if the bounds of the rectangles (food and snake) intersect
        if (snake.getRectangle().getBoundsInParent().intersects(food.getRectangle().getBoundsInParent()) && food.getAlive() && snake.getAlive())
        {
            playSound(model.getFoodSoundPath(), false);
            food.setAlive(false);
            snake.setLength(snake.getLength() + 1);
            snake.setScore(snake.getScore() + 1);
            handleScore(snake);

            // increasing the speed of snake every 10 points
            if(snake.getScore() % 10 == 0 && snake.getAlive()) { snake.setSpeed_XY( snake.getSpeed_XY() + 1 ); }
        }
    }

    /**
     * Updates the score the game accordingly
     *
     * @param snake Snake object
     */
    private void handleScore(Snake snake)
    {
        Label score = view.getScoreLabel();
        Label highScore = view.getHighscoreLabel();
        Map<Integer, String[]> highScores = model.getMapHighScore();
        int lowestHighest = Integer.parseInt(highScores.get(highScores.size())[0]);

        // checking if player a reached top 10 scores
        if(snake.getScore() > lowestHighest) { changed = true; }

        // increments snake score and high score at the same time
        System.out.printf("High score: %d%n",model.getGameHighScore());
        System.out.printf("Score: %d%n",snake.getScore());
        if(snake.getScore() == model.getGameHighScore() || model.getGameHighScore() == 0)
        {
            System.out.println("In if");
            model.setGameHighScore(snake.getScore() + 1);
            score.setText("SCORE: "+snake.getScore());
            highScore.setText("HIGH SCORE: "+snake.getScore());
        }
        else { score.setText("SCORE: "+snake.getScore()); }
    }

    /**
     * Checks if the snake has collides with itself
     *
     * @param snake Snake Object
     */
    public void eatenBody(Snake snake)
    {
        List<Point> snakeBody = snake.getBodyPoints();

        // checking every point of the snake against each other and see if they match
        for (Point point : snakeBody)
        {
            for (Point point2 : snakeBody)
            {
                if (point.equals(point2) && point != point2) { snake.setAlive(false); }
            }
        }
    }

    /**
     * Checks if the snake hits the edge of the screen
     */
    public void outOfBounds()
    {
        Snake snake = model.getSnake();

        boolean xOut = (snake.getX_coord() <= 0 || snake.getX_coord() >= (model.getGameWidth() - snake.getWidth()));
        boolean yOut = (snake.getY_coord() <= 0 || snake.getY_coord() >= (model.getGameHeight() - snake.getHeight()));
        if (xOut || yOut) { snake.setAlive(false); }
    }

    /**
     * Stops the game loop and performs after gameplay management
     */
    public void handleGameOver()
    {
        Snake snake = model.getSnake();
        AnimationTimer gameLoop = view.getGameLoop();

        // checking if we need to update high score leaderboard
        if(changed) { handleHighScore(snake); }

        // stops animation timer
        gameLoop.stop();
    }

    /**
     * Re-orders highest scores list
     * @param snake Snake object
     */
    public void handleHighScore(Snake snake)
    {
        int playerPosition = 0, snakeScore = snake.getScore();
        Map<Integer, String[]> highScores = model.getMapHighScore();
        boolean updated = false; // tells us where we need to start moving high score position
        String[] storedValue, writeValue = {};

        // re-ordering high score within hashmap
        for (int i = 1; i < highScores.size(); i++)
        {
            if(snakeScore > Integer.parseInt(highScores.get(i)[0]) && !updated)
            {
                writeValue = highScores.get(i);
                String[] newValue = {String.valueOf(snakeScore), "Placeholder"};
                playerPosition = i;
                highScores.put(i, newValue);
                updated = true;
            }

            // shifting other high scores one position
            if(updated)
            {   storedValue = highScores.get(i+1);
                highScores.put(i+1, writeValue);
                writeValue = storedValue;
            }
        }

        System.out.println(model.getEnteredName());
        highScores.get(playerPosition)[1] = model.getEnteredName();
        model.writeToHighScore();
    }

    /**
     * Creates a new food object if current food has been eaten
     */
    public void getNewFood()
    {
        Food food = model.getFood();

        if(!food.getAlive())
        {
            Food f = new Food(model.getGameWidth(), model.getGameHeight());
            model.setFood(f);
        }
    }

    /**
     * Plays game sound effects
     *
     * @param filePath path for sound to be played from
     */
    public void playSound(String filePath, boolean playAllTime)
    {
        Stage stage = view.getStage();

        Media sound = new Media(new File(filePath).toURI().toString());
        MediaPlayer mediaPlayer = new MediaPlayer(sound);

        mediaPlayer.play();

        // Start playing the sound
        if(playAllTime)
        {
            mediaPlayer.setVolume(0.1);
            mediaPlayer.setCycleCount(MediaPlayer.INDEFINITE);
            stage.setOnCloseRequest(event -> mediaPlayer.stop());
        }
    }
}