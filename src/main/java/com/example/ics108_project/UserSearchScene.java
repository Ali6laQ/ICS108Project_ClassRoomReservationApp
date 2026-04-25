package com.example.ics108_project;

import com.example.ics108_project.utill.DateTime;
import com.example.ics108_project.utill.RoomDataBase;
import com.example.ics108_project.utill.RoomInfo;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.File;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class UserSearchScene {
    // Creating the necessary components
    Label searchLabel = new Label("Search");
    Label myRequestsLabel = new Label("My Requests");
    Label signOutLabel = new Label("Sign Out");
    DateTime dateTime = new DateTime();
    Button searchBtn = new Button("Submit");
    VBox vBox = new VBox(20);

    HBox labelsContainer = new HBox(250,signOutLabel,myRequestsLabel);
    Scene scene = new Scene(vBox);


    LocalDateTime startTime;
    LocalDateTime endTime;

    public UserSearchScene(Stage mainStage, Scene loginScene){
        vBox.getChildren().addAll(searchLabel,dateTime.getPane(),searchBtn, labelsContainer);
        vBox.setPadding(new Insets(20)); // adding some padding
        vBox.setAlignment(Pos.TOP_CENTER);  // Top Center the contents of the VBox
        //applying styles
        searchLabel.setId("searchLabel");
        scene.getStylesheets().add("style3.css");
        searchBtn.setId("Searchbutton");
        myRequestsLabel.setId("myRequestsLabel");
        signOutLabel.setId("myRequestsLabel");

        //enables my requests label
        UserMyRequestsScene userMyRequests = new UserMyRequestsScene(mainStage,scene);
        myRequestsLabel.setOnMouseClicked(e-> mainStage.setScene(userMyRequests.getScene()));

        //for submit button

        searchBtn.setOnAction(e-> { // to pass the time to the request screen
            LocalDate startDate = dateTime.getStartDatePicker().getValue();
            LocalDate endDate = dateTime.getEndDatePicker().getValue();
            LocalDate startDate1 = dateTime.getStartDatePicker().getValue();
            int startHour = dateTime.getStartHour().getValue();
            int startMinute = dateTime.getStartMinute().getValue();
            LocalDate endDate1 = dateTime.getEndDatePicker().getValue();
            int endHour = dateTime.getEndHour().getValue();
            int endMinute = dateTime.getEndMinute().getValue();
            startTime = startDate.atTime(startHour,startMinute);
            endTime = endDate.atTime(endHour,endMinute);
            String file = new File("src/main/resources/rooms.txt").toString(); // to solve absolute path problem
            try {
                RoomDataBase roomDataBase = new RoomDataBase(file);
            } catch (Exception ex) {
                throw new RuntimeException(ex);
            }
            UserReservationScene userReservationPanel = new UserReservationScene(mainStage,scene,startTime,endTime);
            mainStage.setScene(userReservationPanel.getScene());
        });

        //enables the sign out label
        signOutLabel.setOnMouseClicked(e-> mainStage.setScene(loginScene));







    }

    public Scene getScene() {
        return scene;
    }

    public LocalDateTime getStartTime(){
        return startTime;
    }

    public LocalDateTime getEndTime(){
        return endTime;
    }
}
