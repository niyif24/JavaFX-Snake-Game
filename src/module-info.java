module coursework.comp2013 {

    opens snake;
    opens snake.gameSource;
    opens snake.jpgs;
    opens snake.mp3;
    opens snake.pngs;

    // Specifying the dependencies this module on other modules
    requires java.desktop;
    requires jlayer;

}