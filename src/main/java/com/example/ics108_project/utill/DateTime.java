package com.example.ics108_project.utill;

import javafx.geometry.HPos;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;

import java.time.LocalDate;
import java.time.LocalTime;

public class DateTime {
     DatePicker startDatePicker = new DatePicker();
     ComboBox<Integer> startHour = new ComboBox<>();
     ComboBox<Integer> startMinute = new ComboBox<>();
     DatePicker endDatePicker = new DatePicker();
     ComboBox<Integer> endHour = new ComboBox<>();
     ComboBox<Integer> endMinute = new ComboBox<>();

     Label startLabel = new Label("Start:");
     Label endLabel = new Label(" End:");
     Label dateLabel = new Label("Date");
     Label hourLabel = new Label("Hour");
     Label minuteLabel = new Label("Minute");

     GridPane pane = new GridPane();

    public DateTime(){
        // adding elements
        pane.add(dateLabel,1,0);
        pane.add(minuteLabel,3,0);
        pane.add(hourLabel,2,0);
        pane.add(startLabel,0,1);
        pane.add(startDatePicker,1,1);
        pane.add(startHour,2,1);
        pane.add(startMinute,3,1);
        pane.add(endLabel,0,2);
        pane.add(endDatePicker,1,2);
        pane.add(endMinute,3,2);
        pane.add(endHour,2,2);

        // setting gaps
        pane.setVgap(10);
        pane.setHgap(10);

        //position the labels
        GridPane.setHalignment(minuteLabel, HPos.CENTER);
        GridPane.setHalignment(hourLabel, HPos.CENTER);


        // adding the hours and minutes
        for (int i = 0; i < 24; i++) {
            startHour.getItems().add(i);
            endHour.getItems().add(i);
        }
        for (int i = 1; i < 60 ; i++) {
            startMinute.getItems().add(i);
            endMinute.getItems().add(i);
        }

        //setting default values
        startDatePicker.setValue(LocalDate.now());
        endDatePicker.setValue(LocalDate.now());
        startMinute.setValue(LocalTime.now().getMinute());
        endMinute.setValue(LocalTime.now().getMinute());
        startHour.setValue(LocalTime.now().getHour());
        endHour.setValue(LocalTime.now().getHour()+1);

        // style the labels
        startLabel.setStyle("-fx-font-weight: bold;");
        endLabel.setStyle("-fx-font-weight: bold;");
        dateLabel.setStyle("-fx-font-weight: bold;");
        minuteLabel.setStyle("-fx-font-weight: bold;");
        hourLabel.setStyle("-fx-font-weight: bold;");


    }

    public GridPane getPane() {
        return pane;
    }

    public DatePicker getStartDatePicker() {
        return startDatePicker;
    }

    public ComboBox<Integer> getStartHour() {
        return startHour;
    }

    public ComboBox<Integer> getStartMinute() {
        return startMinute;
    }

    public DatePicker getEndDatePicker() {
        return endDatePicker;
    }

    public ComboBox<Integer> getEndHour() {
        return endHour;
    }

    public ComboBox<Integer> getEndMinute() {
        return endMinute;
    }

    public Label getStartLabel() {
        return startLabel;
    }

    public Label getEndLabel() {
        return endLabel;
    }

    public Label getDateLabel() {
        return dateLabel;
    }

    public Label getHourLabel() {
        return hourLabel;
    }

    public Label getMinuteLabel() {
        return minuteLabel;
    }
}
