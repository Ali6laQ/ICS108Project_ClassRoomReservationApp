package com.example.ics108_project;

import com.example.ics108_project.utill.*;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.io.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;

public class MainAdminScene {

    ListView<String> listView = new ListView<>(); // creating a new listview

    //Creating labels
    Label signOutLabel = new Label("Sign Out");

    // creating panes
    VBox pane = new VBox();
    HBox buttonsContainer = new HBox();
    HBox textFieldsContainer = new HBox();
    HBox signOutContainer = new HBox(10);

    Scene scene = new Scene(pane,1100,600); // creating scene

    // Creating textfileds
    TextField roomNumberTextField = new TextField();
    TextField roomBuildingTextField = new TextField();
    TextField roomCapacityTextField = new TextField();


    // Creating buttons
    Button addBtn = new Button("Add");
    Button editBtn = new Button("Edit");
    Button removeBtn = new Button("Remove");

    DateTime dateTime = new DateTime(); // show the date and time selection

    NotificationBell notificationBell = new NotificationBell(); // show the notification bell

    AdminNotificationStage adminNotification = new AdminNotificationStage(); // shows the notification window

    public MainAdminScene (Stage stage,Scene loginScene){

        //adding the elements
        signOutContainer.getChildren().addAll(signOutLabel,notificationBell);
        pane.getChildren().addAll(listView,textFieldsContainer,buttonsContainer,signOutContainer);
        textFieldsContainer.getChildren().addAll(roomNumberTextField,roomBuildingTextField,roomCapacityTextField,dateTime.getPane());
        buttonsContainer.getChildren().addAll(addBtn,editBtn,removeBtn);

        notificationBell.setScaleX(0.7);
        notificationBell.setScaleY(0.7);
        pane.setPadding(new Insets(30)); // setting padding

        //Alignments
        textFieldsContainer.setAlignment(Pos.CENTER);
        buttonsContainer.setAlignment(Pos.CENTER);
        signOutContainer.setAlignment(Pos.CENTER_LEFT);


        //set margins
        VBox.setMargin(listView, new Insets(0,0,30,0));
        VBox.setMargin(textFieldsContainer, new Insets(0,0,20,0));
        HBox.setMargin(roomNumberTextField, new Insets(0,20,0,0));
        HBox.setMargin(roomBuildingTextField, new Insets(0,20,0,0));
        HBox.setMargin(roomCapacityTextField, new Insets(0,20,0,0));
        HBox.setMargin(addBtn, new Insets(0,20,0,0));
        HBox.setMargin(editBtn, new Insets(0,20,0,0));
        HBox.setMargin(removeBtn, new Insets(0,20,0,0));

        // Change textFields width
        roomNumberTextField.setPrefWidth(200);
        roomBuildingTextField.setPrefWidth(200);
        roomCapacityTextField.setPrefWidth(200);


        // Change buttons dimensions
        addBtn.setPrefHeight(20);
        addBtn.setPrefWidth(90);
        editBtn.setPrefHeight(20);
        editBtn.setPrefWidth(90);
        removeBtn.setPrefHeight(20);
        removeBtn.setPrefWidth(90);

        //// apply styling
        roomNumberTextField.setPromptText("Room number");
        roomBuildingTextField.setPromptText("Room Location");
        roomCapacityTextField.setPromptText("Room Capacity");
        scene.getStylesheets().add("style2.css");
        signOutLabel.getStyleClass().add("sign-out-label");
        listView.getStyleClass().addAll("listView","list-cell");
        addBtn.getStyleClass().addAll("myButton","addButton");
        editBtn.getStyleClass().addAll("myButton","editButton");
        removeBtn.getStyleClass().addAll("myButton","removeButton");
        roomNumberTextField.getStyleClass().add("textFields");
        roomCapacityTextField.getStyleClass().add("textFields");
        roomBuildingTextField.getStyleClass().add("textFields");



        // Let ListView grow vertically
        VBox.setVgrow(listView, Priority.ALWAYS);
        listView.setMaxHeight(Double.MAX_VALUE);

        // Make text fields and dateTime pane grow horizontally
        HBox.setHgrow(roomNumberTextField, Priority.ALWAYS);
        roomNumberTextField.setMaxWidth(Double.MAX_VALUE);

        HBox.setHgrow(roomBuildingTextField, Priority.ALWAYS);
        roomBuildingTextField.setMaxWidth(Double.MAX_VALUE);

        HBox.setHgrow(roomCapacityTextField, Priority.ALWAYS);
        roomCapacityTextField.setMaxWidth(Double.MAX_VALUE);

    // go back to the login menu
    signOutLabel.setOnMouseClicked(
            e-> {
                stage.setScene(loginScene);
            }
    );

        // Change the cursor when hover over the label
        signOutLabel.setOnMouseEntered( e-> signOutLabel.setCursor(Cursor.HAND));
        signOutLabel.setOnMouseExited(e-> signOutLabel.setCursor(Cursor.DEFAULT));

    notificationBell.setOnMouseClicked(
            e-> {
                adminNotification.getStage().show();
            }
    );


        //BackEnd//
        HashMap<String,RoomInfo> roomMap = RoomDataBase.getRoomMap();
        addBtn.setOnAction(e->{
            addRoom();

        });

        removeBtn.setOnAction(e->{
            removeRoom();
        });

        editBtn.setOnAction(e-> {
            editRoom();
        });

        //to save and load the room info in the file rooms.txt
        String file = new File("src/main/resources/rooms.txt").toString(); // to solve absolute path problem
        try {
            RoomDataBase roomDataBase = new RoomDataBase(stage,file);
            for (String roomID: roomMap.keySet()){
                RoomInfo roomInfo = roomMap.get(roomID);
                listView.getItems().add(roomID +" | " + roomInfo);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        String file2 = new File("src/main/resources/requests.txt").toString(); // to solve absolute path problem
        try {
            RequestsDataBase requestsDataBase = new RequestsDataBase(stage,file2);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        int requestsNum = RequestsDataBase.requestsNum();
        notificationBell.setNotificationCount(requestsNum);


    }

    // Access the scene from other classes
    public Scene getScene(){
        return scene;
    }

    HashMap<String,RoomInfo> roomMap = RoomDataBase.getRoomMap();
    public void addRoom(){
        String capacity = roomCapacityTextField.getText();
        LocalDate startDate = dateTime.getStartDatePicker().getValue();
        int startHour = dateTime.getStartHour().getValue();
        int startMinute = dateTime.getStartMinute().getValue();
        LocalDate endDate = dateTime.getEndDatePicker().getValue();
        int endHour = dateTime.getEndHour().getValue();
        int endMinute = dateTime.getEndMinute().getValue();
        LocalDateTime startTime = startDate.atTime(startHour,startMinute);
        LocalDateTime endTime = endDate.atTime(endHour,endMinute);
        RoomInfo roomInfo = new RoomInfo(capacity,startTime, endTime);

        String roomNumber =  "Room: " + roomNumberTextField.getText();
        String roomLocation = "Building: " +roomBuildingTextField.getText();
        String roomID = roomLocation +" | "+ roomNumber;
        String roomFullInfo = roomID + " | " + roomInfo;

        if (!RoomDataBase.getRoomMap().containsKey(roomID)) {
            listView.getItems().add(roomFullInfo);
            roomMap.put(roomID,roomInfo);
        }

    }

    public void removeRoom(){
        String selectedItem = listView.getSelectionModel().getSelectedItem();

        if (selectedItem != null) {
            String[] listOfInfo = selectedItem.split("\\|");
            String location = listOfInfo[0].trim();
            String roomNumber = listOfInfo[1].trim();
            String roomID = location +" | " + roomNumber;
            listView.getItems().remove(selectedItem);
            roomMap.remove(roomID);
        }
    }



    public void editRoom() {
        String oldItem = listView.getSelectionModel().getSelectedItem();

        if (oldItem != null) {
            // Extract old room ID from selected item
            String[] listOfInfo = oldItem.split("\\|");
            String oldLocation = listOfInfo[0].trim();
            String oldRoomNumber = listOfInfo[1].trim();
            String oldRoomID = oldLocation + " | " + oldRoomNumber;

            // Get new values
            String capacity = roomCapacityTextField.getText();
            LocalDate startDate = dateTime.getStartDatePicker().getValue();
            int startHour = dateTime.getStartHour().getValue();
            int startMinute = dateTime.getStartMinute().getValue();
            LocalDate endDate = dateTime.getEndDatePicker().getValue();
            int endHour = dateTime.getEndHour().getValue();
            int endMinute = dateTime.getEndMinute().getValue();
            LocalDateTime startTime = startDate.atTime(startHour,startMinute);
            LocalDateTime endTime = endDate.atTime(endHour,endMinute);
            RoomInfo roomInfo = new RoomInfo(capacity,startTime, endTime);

            String newRoomNumber =  "Room: " + roomNumberTextField.getText();
            String newRoomLocation = "Building: " + roomBuildingTextField.getText();
            String newRoomID = newRoomLocation + " | " + newRoomNumber;
            String newRoomFullInfo = newRoomID + " | " + roomInfo;

            // Replace in ListView and roomMap
            int index = listView.getItems().indexOf(oldItem);
            listView.getItems().set(index, newRoomFullInfo);

            // remove old key, then add new one
            roomMap.remove(oldRoomID);
            roomMap.put(newRoomID, roomInfo);
        }
    }


}
