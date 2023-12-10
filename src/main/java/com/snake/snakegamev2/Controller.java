package com.snake.snakegamev2;

import javafx.animation.AnimationTimer;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.image.Image;
import javafx.scene.canvas.GraphicsContext;
import javafx.stage.Stage;

import java.awt.*;
import java.util.List;

public class Controller
{
    private Model model;
    private View view;

    public void initialise(Model model, View view)
    {
        this.model = model;
        this.view = view;
    }

    // acknowledging button presses
    public void keyPressed(KeyCode keyCode)
    {
        Snake snake = model.getSnake();
        // Checks the key
        switch (keyCode)
        {
            case UP -> {
                if (!snake.getDown()) { // making sure the snake does not turn 180 degrees
                    snake.setUp(true);
                    snake.setLeft(false);
                    snake.setRight(false);
                    snake.setRotate(270);
                }
            }
            case DOWN -> { // making sure the snake does not turn 180 degrees
                if (!snake.getUp()) {
                    snake.setDown(true);
                    snake.setLeft(false);
                    snake.setRight(false);
                    snake.setRotate(90);
                }
            }
            case LEFT -> { // making sure the snake does not turn 180 degrees
                if (!snake.getRight()) {
                    snake.setUp(false);
                    snake.setDown(false);
                    snake.setLeft(true);
                    snake.setRotate(180);
                }
            }
            case RIGHT -> { // making sure the snake does not turn 180 degrees
                if (!snake.getLeft()) {
                    snake.setUp(false);
                    snake.setDown(false);
                    snake.setRight(true);
                    snake.setRotate(0);
                }
            }
            default -> {
            }
        }
    }

    // allows snake to move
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
        System.out.println("Xcord:" + snake.getX_coord() + "ycord:" + snake.getY_coord());

        eatenBody(snake);
        outOfBounds();
    }
    public void eatenFood(Snake snake)
    {
        Food food = model.getFood();
        // check if the bounds of the rectangles (food and snake) intersect
        if (snake.getRectangle().getBoundsInParent().intersects(food.getRectangle().getBoundsInParent()) && food.getAlive() && snake.getAlive())
        {
            food.setAlive(false);
            snake.setLength(snake.getLength() + 1);
            snake.setScore(snake.getScore() + 1);

            // increasing the speed of snake every 10 points
            if(snake.getScore() % 10 == 0 && snake.getAlive()) { snake.setSpeed_XY( snake.getSpeed_XY() + 1 ); }
        }
    }

    // checks if the snake has collides with itself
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
    public void outOfBounds()
    {
        Snake snake = model.getSnake();

        boolean xOut = (snake.getX_coord() <= 0 || snake.getX_coord() >= (model.getGameWidth() - snake.getWidth()));
        boolean yOut = (snake.getY_coord() <= 0 || snake.getY_coord() >= (model.getGameHeight() - snake.getHeight()));
        if (xOut || yOut) { snake.setAlive(false); }
    }
    public void handleGameOver(GraphicsContext gc)
    {
        AnimationTimer gameLoop = view.getGameLoop();

        // stops animation timer
        gameLoop.stop();
    }

    // creates a new food object is food has been eaten
    public void getNewFood()
    {
        Food food = model.getFood();

        if(!food.getAlive())
        {
            Food f = new Food(model.getGameWidth(), model.getGameHeight());
            model.setFood(f);
        }
    }
}