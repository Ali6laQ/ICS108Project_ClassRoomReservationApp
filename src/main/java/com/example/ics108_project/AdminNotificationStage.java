package com.example.ics108_project;

import com.example.ics108_project.utill.NotificationBell;
import com.example.ics108_project.utill.Requests;
import com.example.ics108_project.utill.RequestsDataBase;
import com.example.ics108_project.utill.RoomDataBase;
import javafx.beans.Observable;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

public class AdminNotificationStage {
    // Creating the necessary components
    Stage adminNotiStage = new Stage();
    VBox vBox = new VBox(20);
    HBox buttonsContainer = new HBox(20);
    Scene scene = new Scene(vBox,500,500);
    ListView<Requests> notificationListView = new ListView<>();
    Label infoLabel = new Label();
    Button acceptBtn = new Button("Accept");
    Button declineBtn = new Button("Decline");

    ArrayList<String> acceptedArray = new ArrayList<>();
    ArrayList<String> declinedArray = new ArrayList<>();

    public AdminNotificationStage(){
        adminNotiStage.setTitle("Requests"); //setting the title of the stage
        // adding the components to the panes
        buttonsContainer.getChildren().addAll(acceptBtn,declineBtn);
        vBox.getChildren().addAll(notificationListView,buttonsContainer);

        vBox.setPadding(new Insets(20)); // adding some padding
        vBox.setAlignment(Pos.TOP_CENTER);  // Top Center the contents of the VBox
        buttonsContainer.setAlignment(Pos.CENTER); // Center the buttons

        // Let ListView grow vertically
        VBox.setVgrow(notificationListView, Priority.ALWAYS);
        notificationListView.setMaxHeight(Double.MAX_VALUE);

        // applying css styles
        scene.getStylesheets().add("style2.css");
        notificationListView.getStyleClass().addAll("listView");
        acceptBtn.getStyleClass().addAll("myButton");
        acceptBtn.setStyle("-fx-background-color: #27ae60;");
        acceptBtn.setOnMouseEntered(e -> acceptBtn.setStyle("-fx-background-color: #e0e1dd;"));
        acceptBtn.setOnMouseExited(e -> acceptBtn.setStyle("-fx-background-color: #27ae60;"));
        declineBtn.getStyleClass().addAll("myButton");
        declineBtn.setStyle("-fx-background-color: #c1121f;");
        declineBtn.setOnMouseEntered(e -> declineBtn.setStyle("-fx-background-color: #e0e1dd;"));
        declineBtn.setOnMouseExited(e -> declineBtn.setStyle("-fx-background-color: #c1121f;"));



        adminNotiStage.setScene(scene); //setting the scene in the stage


        //BackEnd//

        String file = new File("src/main/resources/requests.txt").toString(); // to solve absolute path problem

        try {
            RequestsDataBase requestsDataBase = new RequestsDataBase(adminNotiStage,file);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }


        //show the requests in admin notification listview
        notificationListView.getItems().clear();
        ArrayList<Requests> requestsArrayList = RequestsDataBase.getRequestsArrayList();
        for (Requests request : requestsArrayList){
            notificationListView.getItems().add(request);
        }

        acceptBtn.setOnAction(
                e-> { // accept the request
                    Requests selectedItem = (Requests) notificationListView.getSelectionModel().getSelectedItem();
                    if (selectedItem != null) {
                        selectedItem.accept();
                        notificationListView.refresh();
                    }

                }
        );

        declineBtn.setOnAction(
                e-> {
                    Requests selectedItem = (Requests) notificationListView.getSelectionModel().getSelectedItem();
                    if (selectedItem != null) {
                        selectedItem.reject();
                        notificationListView.refresh();
                    }
                }
        );



    }

    public Stage getStage(){ // to access the stage from outside
        return adminNotiStage;
    }
}
