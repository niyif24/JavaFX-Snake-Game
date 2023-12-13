package com.snake.snakegamev2;


/**
 * Model component of the MVC design pattern
 *
 * @author Niyi Fakoyede
 */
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

    private int[] highscore;
    private boolean paused;


    // GETTERS
    public int getGameWidth() { return gameWidth; }
    public int getGameHeight() { return gameHeight; }
    public Snake getSnake() { return snake; }
    public Food getFood() { return food; }
    public int[] getHighscore() { return highscore; }
    public boolean getPaused() { return paused; }

    // SETTERS
    public void setGameWidth(int x) { gameWidth = x; }
    public void setGameHeight(int y) { gameHeight = y; }
    public void setSnake(Snake s) { snake = s; }
    public void setFood(Food f) { food = f; }
    public void setHighscore (int x) { highscore[0] = x; }
    public void setPaused(boolean b) { paused = b; }

    /**
     * Initialise the model object responsible for storing all the data and state of the game
     *
     * @param controller Handles game logic and functionality
     * @param view Provides the UI for the game
     */
    public void initialise(Controller controller, View view)
    {
        this.controller = controller;
        this.view = view;
        this.snake = new Snake(100, 100);
        this.gameWidth = 600;
        this.gameHeight = 400;
        this.food = new Food(gameWidth, gameHeight);
        this.paused = false;
    }
}
