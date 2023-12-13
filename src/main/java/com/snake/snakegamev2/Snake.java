package com.snake.snakegamev2;

import javafx.scene.image.Image;
import javafx.scene.shape.Rectangle;
import java.awt.*;
import java.util.LinkedList;
import java.util.List;

/**
 * Snake game object
 *
 * @author Niyi Fakoyede
 */

public class Snake
{
    private int x_coord;
    private int y_coord;
    private Image image;
    private int width;
    private int height;
    private boolean isAlive;
    private int speed_XY;
    private int length;
    private int rotate = 0;
    private int padding;
    private int score = 0;
    private List<Point> bodyPoints;
    private boolean up, down, left, right = true;

    // GETTERS
    public int getX_coord() { return x_coord; }
    public int getY_coord() { return y_coord; }
    public Image getImage() { return image; }
    public int getWidth() { return width; }
    public int getHeight() { return height; }
    public boolean getAlive() { return isAlive; }
    public int getSpeed_XY() { return speed_XY; }
    public int getLength() { return length; }
    public int getRotate() { return rotate; }
    public int getPadding() { return padding; }
    public int getScore() { return score; }
    public List<Point> getBodyPoints() { return bodyPoints; }
    public boolean getUp() { return up; }
    public boolean getDown() { return down; }
    public boolean getLeft() { return left; }
    public boolean getRight() { return right; }
    public Rectangle getRectangle()  { return new Rectangle(x_coord, y_coord, width, height); }


    // SETTERS
    public void setX_coord(int x) { x_coord = x; }
    public void setY_coord(int y) { y_coord = y; }
    public void setImage(Image i) { image = i; }
    public void setWidth(int w) { width = w; }
    public void setHeight(int h) { height = h; }
    public void setAlive(boolean alive) { isAlive = alive; }
    public void setSpeed_XY(int speed) { speed_XY = speed; }
    public void setLength(int l) { length = l; }
    public void setRotate(int r) { rotate = r; }
    public void setPadding(int n) { padding = n; }
    public void setScore(int s) { score = s; }
    public void setBodyPoints(List<Point> bp) { bodyPoints = bp; }
    public void setUp(boolean u) { up = u; }
    public void setDown(boolean d) { down = d; }
    public void setLeft(boolean l) { left = l; }
    public void setRight(boolean r) { right = r; }

    /**
     * Constructor method of snake object
     *
     * @param x Initial X co-ordinate of snake
     * @param y Initial Y co-ordinate of snake
     */
    public Snake(int x, int y)
    {
        this.isAlive = true;
        // snake heads x and y coords
        this.x_coord = x;
        this.y_coord = y;
        this.image = ImageUtil.images.get("snake-body");
        this.width = (int) image.getWidth();
        this.height = (int) image.getHeight();
        this.bodyPoints =  new LinkedList<>();

        this.speed_XY = 4;
        this.length = 1;

        this.padding = width / speed_XY;
    }
}
