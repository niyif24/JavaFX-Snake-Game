package com.snake.snakegamev2;


import java.io.*;
import java.util.HashMap;
import java.util.Map;

/**
 * Model component of the MVC design pattern, mainly holds the data associated with the program
 *
 * @author Niyi Fakoyede
 */
public class Model {
    // view
    View view;

    // controller
    Controller controller;

    private Snake snake;
    private Food food;
    private int gameWidth; // no setter method
    private int gameHeight; // no setter method
    private int gameHighScore;
    private String enteredName; // no setter method
    private String gameSoundPath = "src/main/resources/frogger.mp3"; // no setter method
    private String foodSoundPath = "src/main/resources/food-eaten.mp4"; // no setter method
    private boolean paused;
    private static Map<Integer, String[]> highScores;

    // GETTERS
    public int getGameWidth() { return gameWidth; }
    public int getGameHeight() { return gameHeight; }
    public int getGameHighScore() { return gameHighScore; }
    public String getEnteredName() { return enteredName; }
    public String getGameSoundPath() { return gameSoundPath; }
    public String getFoodSoundPath() { return foodSoundPath; }
    public Snake getSnake() { return snake; }
    public Food getFood() { return food; }
    public Map<Integer, String[]> getMapHighScore() { return highScores; }
    public boolean getPaused() { return paused; }

    // SETTERS
    public void setSnake(Snake s) { snake = s; }
    public void setFood(Food f) { food = f; }
    public void setGameHighScore(int score) { gameHighScore = score; }
    public void setPaused(boolean b) { paused = b; }


    /**
     * Model Constructor, on instantiation reads in games high scores
     */
    public Model() {this.highScores = new HashMap<>();  readInHighScore(); }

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

            // setting game high score
            gameHighScore = Integer.parseInt(highScores.get(1)[0]);
        } catch (IOException e) {
            e.printStackTrace(); // Handle the exception based on your application's needs
        }
    }

    /**
     * Stores entered name of the user
     *
     * @param name Username to be entered by the user
     */
    public void setUserName(String name)
    {
        int number, count = 0;
        String nameCheck;

        if(name.trim().length() != 0) { enteredName = name; return; }
        else // the case where the user has not entered anything for there username
        {
            for (Integer entry : highScores.keySet())
            {
                if(highScores.get(entry)[1].length() < 4){ continue; }

                // grabbing name from auto generated username
                nameCheck = highScores.get(entry)[1].substring(0, 4);
                if (nameCheck.equals("User"))
                {
                    // grabbing number from auto generated username
                    number = Integer.parseInt(highScores.get(entry)[1].substring(4));
                    if(count < number) { count = number; }
                }
            }
        }
        enteredName = "User" + ++count;
        System.out.println(enteredName);
    }
}
