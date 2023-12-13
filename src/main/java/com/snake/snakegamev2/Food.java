package com.snake.snakegamev2;

import javafx.scene.image.Image;
import javafx.scene.shape.Rectangle;
import java.util.Random;

/**
 * Food game object
 *
 * @author Niyi Fakoyede
 */

public class Food
{
    private int x_coord;
    private int y_coord;
    private Image image;
    private int width;
    private int height;

    // refers to whether a food or snake object is active
    private boolean isAlive;

    // GETTERS

    public int getX_coord() { return x_coord; }

    public int getY_coord() { return y_coord; }

    public Image getImage() { return image; }

    public int getWidth() { return width; }

    public int getHeight() { return height; }

    public boolean getAlive() { return isAlive; }
    public Rectangle getRectangle()  {return new Rectangle(x_coord, y_coord, width, height);}


    // SETTERS
    public void setX_coord(int x) { x_coord = x; }
    public void setY_coord(int y) { y_coord = y; }
    public void setImage(Image i) { image = i;}
    public void setWidth(int w) { width = w; }
    public void setHeight(int h) { height = h; }
    public void setAlive (boolean x) { isAlive = x; }

    /**
     * Constructor method of food object
     *
     * @param gameWidth Used to get the range to place the food in a random X co-ordinate
     * @param gameHeight Used to get the range place the food in a random Y co-ordinate
     */
    public Food(int gameWidth, int gameHeight)
    {
        this.isAlive = true;

        this.image = ImageUtil.images.get(String.valueOf(new Random().nextInt(16)));

        this.width = (int) image.getWidth();
        this.height = (int) image.getHeight();

        Random random = new Random();

        // Setting random position for the food to be placed
        this.x_coord = (random.nextInt(gameWidth - width));
        this.y_coord = (random.nextInt(gameHeight - height));
    }
}
