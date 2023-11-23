module coursework.comp2013 {

    opens example;
    opens example.gameSource;
    opens example.jpgs;
    opens example.mp3;
    opens example.pngs;

    // Specifying the dependencies this module on other modules
    requires java.desktop;
    requires jlayer;

}