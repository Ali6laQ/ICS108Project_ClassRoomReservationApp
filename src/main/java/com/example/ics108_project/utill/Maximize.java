package com.example.ics108_project.utill;

import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.layout.*;

public class Maximize {
    public Maximize(Pane pane) {
        for (Node child : pane.getChildren()) {
            // Set growing priority if it's an HBox
            if (child instanceof Region) {
                if (pane instanceof HBox) {
                    HBox.setHgrow(child, Priority.ALWAYS); // Horizontal growth
                }
                // Set growing priority if it's a VBox
                else if (pane instanceof VBox) {
                    VBox.setVgrow(child, Priority.ALWAYS); // Vertical growth
                }
//                ((Region) child).setMaxHeight(Double.MAX_VALUE);
//                ((Region) child).setMaxWidth(Double.MAX_VALUE);
                if (child instanceof Button){
                    ((Button) child).setMaxHeight(100);
                }
            }
            if ( child instanceof Pane){
                new Maximize((Pane) child);
            }
        }
    }
}
