module com.snake.snakegamev2 {

    // Specifying the dependence of other modules this module has
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;
    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;
    requires com.almasb.fxgl.all;
    requires java.desktop;
    requires javafx.media;

    exports com.snake.snakegamev2;
}

/*

Package:

Definition: A package in Java is a mechanism for organizing and grouping related classes and interfaces.
It provides a way to encapsulate classes into a single namespace, preventing naming conflicts and improving code organization.

Purpose: Packages help in modularizing code, enhancing code readability, and facilitating better code maintenance.
They also provide access control by defining visibility boundaries.

Syntax: Packages are declared at the beginning of a Java source file using the package keyword.

Module:

Definition: In Java 9 and later versions, modules were introduced as a higher-level organizational structure for code.
A module is a collection of packages grouped together, along with additional metadata, such as dependencies and access controls.

Purpose: Modules aim to address issues related to code encapsulation, maintainability, and dependency management.
They allow developers to define explicit dependencies between different parts of the code.

Syntax: Modules are declared using the module keyword in a module-info.java file, which is specific to Java modules. For example:

 */