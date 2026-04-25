package com.example.ics108_project;

import com.example.ics108_project.utill.*;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;

public class UserReservationScene {
    // Creating the necessary components
    VBox vBox = new VBox(20);
    BorderPane hcontainer = new BorderPane();
    Scene scene = new Scene(vBox,500,500);
    ListView notificationListView = new ListView<>();
    Button requestBtn = new Button("Request");
    Label backToSearchLabel = new Label("Back");
    ArrayList<String> requestsArray = new ArrayList<>();

    public UserReservationScene(Stage mainStage, Scene searchScene, LocalDateTime startTime, LocalDateTime EndTime){
        // adding the components to the panes
        vBox.getChildren().addAll(notificationListView, hcontainer);

        vBox.setPadding(new Insets(20)); // adding some padding
        vBox.setAlignment(Pos.TOP_CENTER);  // Top Center the contents of the VBox
        backToSearchLabel.setAlignment(Pos.BOTTOM_LEFT);
        // Let ListView grow vertically
        VBox.setVgrow(notificationListView, Priority.ALWAYS);
        notificationListView.setMaxHeight(Double.MAX_VALUE);

        hcontainer.setBottom(backToSearchLabel); // put the label in the left
        hcontainer.setCenter(requestBtn); // put the button in the center

        // applying css styles
        scene.getStylesheets().add("style2.css");
        notificationListView.getStyleClass().addAll("listView");
        requestBtn.getStyleClass().addAll("myButton");
        requestBtn.setStyle("-fx-background-color: #27ae60;");
        requestBtn.setOnMouseEntered(e -> requestBtn.setStyle("-fx-background-color: #e0e1dd;"));
        requestBtn.setOnMouseExited(e -> requestBtn.setStyle("-fx-background-color: #27ae60;"));
        backToSearchLabel.getStyleClass().add("sign-out-label");


        backToSearchLabel.setOnMouseClicked( e-> mainStage.setScene(searchScene)); // go back to search scene




        //BackEnd//

        // to show the rooms in the given time
        LocalDateTime startOfTime = startTime;
        LocalDateTime EndOfTime = EndTime;
        HashMap<String, RoomInfo> roomMap = RoomDataBase.getRoomMap();
        for (String roomID : roomMap.keySet()){
            RoomInfo roomInfo = roomMap.get(roomID);
            LocalDateTime roomST =  roomInfo.getStartTime();
            LocalDateTime roomET =  roomInfo.getEndTime();

            if((startOfTime.isAfter(roomST) || startOfTime.isEqual(roomST)) && (EndOfTime.isBefore(roomET) || EndOfTime.isEqual(roomET))){
                notificationListView.getItems().add(roomID + " | " + roomInfo);
            }
        }


    requestBtn.setOnAction(e->{
        String selectedItem = (String) notificationListView.getSelectionModel().getSelectedItem();
        requestsArray.add((String) notificationListView.getSelectionModel().getSelectedItem());
        notificationListView.getItems().remove(notificationListView.getSelectionModel().getSelectedItem());

        if(selectedItem != null){
            String[] listOfInfo = selectedItem.split("\\|");
            String location = listOfInfo[0].trim();
            String roomNumber = listOfInfo[1].trim();
            String roomID = location +" | " + roomNumber;
            String user = Session.getLoggedInUsername();
            Requests request = new Requests(user,roomID,startOfTime,EndOfTime);
            String currentUser = Session.getLoggedInUsername();
            ArrayList<Requests> requestsArrayList = RequestsDataBase.getRequestsArrayList();
            requestsArrayList.add(request);

        }

    });

    }
    public void addInfo(String roomInfo){ // to add rooms to the listView
        notificationListView.getItems().add(roomInfo);
    }
    public Scene getScene(){ // to access the scene from outside
        return scene;
    }
    public void clearInfo() {notificationListView.getItems().clear();}

}
