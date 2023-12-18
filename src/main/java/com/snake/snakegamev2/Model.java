package com.snake.snakegamev2;


import java.io.*;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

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

    private int gameWidth; // no setter method
    private int gameHeight; // no setter method

    private int[] dummyHighscore; // no getter or setter method
    private boolean paused;

    private static Map<Integer, String[]> highScores = new HashMap<>();

    // GETTERS
    public int getGameWidth() { return gameWidth; }
    public int getGameHeight() { return gameHeight; }
    public Snake getSnake() { return snake; }
    public Food getFood() { return food; }
    public Map<Integer, String[]> getMapHighScore() { return highScores; }
    public boolean getPaused() { return paused; }

    // SETTERS
    public void setSnake(Snake s) { snake = s; }
    public void setFood(Food f) { food = f; }
    public void setPaused(boolean b) { paused = b; }

    /**
     * Model Constructor, on instantiation reads in games high scores
     */
    public Model() { readInHighScore(); }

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

    /**
     * Writes top 10 highest scores to highscores text file
     */
    public void writeToHighScore()
    {
        String line;
        String filePath = "com" + File.separator + "snake" + File.separator + "snakegamev2" + File.separator + "highscores.txt";

        try (FileWriter fileWriter = new FileWriter("src/main/java/com/snake/snakegamev2/highscores.txt");
             BufferedWriter bufferedWriter = new BufferedWriter(fileWriter)) {

            // Iterate through the entries using entrySet()
            for (Integer entry : highScores.keySet()) {
                String[] values = highScores.get(entry);
                line = String.format("%s,%s", values[0], values[1]);

                bufferedWriter.write(line);
                bufferedWriter.newLine(); // new line for each entry
            }

        } catch (IOException e) {
            e.printStackTrace(); // Handle the exception based on your application's needs
        }
    }

    /**
     * Reads in top 10 highest scores from highscores text file
     */
    public void readInHighScore()
    {
        int count = 1;
        String line;

        try (FileReader fileReader = new FileReader("src/main/java/com/snake/snakegamev2/highscores.txt");
             BufferedReader bufferedReader = new BufferedReader(fileReader)) {

            while ((line = bufferedReader.readLine()) != null) {
                // splitting up the string into score and name
                String[] scoreAndName = line.split(",");
                highScores.put(count++, scoreAndName);

            }

        } catch (IOException e) {
            e.printStackTrace(); // Handle the exception based on your application's needs
        }
    }
}
