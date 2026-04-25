package com.example.ics108_project;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.util.ArrayList;

public class UserMyRequestsScene {
    // Creating the necessary components
    VBox vBox = new VBox(20);
    BorderPane hcontainer = new BorderPane();
    Scene scene = new Scene(vBox,500,500);
    ListView notificationListView = new ListView<>();
    Label backToSearchLabel = new Label("Back");
    ArrayList<String> requestsArray = new ArrayList<>();
    public UserMyRequestsScene(Stage mainStage,Scene searchScene){
        // adding the components to the panes
        vBox.getChildren().addAll(notificationListView, hcontainer);

        vBox.setPadding(new Insets(20)); // adding some padding
        vBox.setAlignment(Pos.TOP_CENTER);  // Top Center the contents of the VBox
        backToSearchLabel.setAlignment(Pos.BOTTOM_LEFT);
        // Let ListView grow vertically
        VBox.setVgrow(notificationListView, Priority.ALWAYS);
        notificationListView.setMaxHeight(Double.MAX_VALUE);

        hcontainer.setBottom(backToSearchLabel); // put the label in the left

        // applying css styles
        scene.getStylesheets().add("style2.css");
        notificationListView.getStyleClass().addAll("listView");
        backToSearchLabel.getStyleClass().add("sign-out-label");


        backToSearchLabel.setOnMouseClicked( e-> mainStage.setScene(searchScene)); // go back to search scene
    }
    //to add info to the listview
    public void addInfo(String roomInfo){ // to add rooms to the listView
        notificationListView.getItems().add(roomInfo);
    }

    public Scene getScene(){ // to access the scene from outside
        return scene;
    }
}
