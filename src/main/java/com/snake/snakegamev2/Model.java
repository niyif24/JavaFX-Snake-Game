package com.snake.snakegamev2;

import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class Model
{
    // view
    View view;

    // controller
    Controller controller;

    private Snake snake;
    private Food food;

    private int gameWidth;
    private int gameHeight;


    // GETTERS
    public int getGameWidth() { return gameWidth; }
    public int getGameHeight() { return gameHeight; }
    public Snake getSnake() { return snake; }
    public Food getFood() { return food; }

    // SETTERS
    public void setGameWidth(int x) { gameWidth = x; }
    public void setGameHeight(int y) { gameHeight = y; }
    public void setSnake(Snake s) { snake = s; }
    public void setFood(Food f) { food = f; }

    public void initialise(Controller controller, View view, String name)
    {
        this.controller = controller;
        this.view = view;
        this.snake = new Snake(100, 100, name);
        this.gameWidth = 600;
        this.gameHeight = 400;
        this.food = new Food(gameWidth, gameHeight);
    }
}
