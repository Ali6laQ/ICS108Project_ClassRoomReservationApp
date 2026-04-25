package com.example.ics108_project.utill;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.CheckBox;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class ShowPassword implements EventHandler<ActionEvent> {
    CheckBox showPasswordCheckBox;
    TextField visiblePasswordField;
    PasswordField passwordField;
    TextField visibleAdminKeyTextField;
    PasswordField invisibleAdminKeyTextField;
    public ShowPassword(CheckBox showPasswordCheckBox , TextField visiblePasswordField , PasswordField passwordField){
        this.showPasswordCheckBox = showPasswordCheckBox;
        this.visiblePasswordField = visiblePasswordField;
        this.passwordField = passwordField;

        visiblePasswordField.textProperty().bindBidirectional(passwordField.textProperty());
        visiblePasswordField.setManaged(false);
        visiblePasswordField.setVisible(false);
    }



    @Override
    public void handle(ActionEvent actionEvent) {

        if (showPasswordCheckBox.isSelected()) {
            visiblePasswordField.setManaged(true);
            visiblePasswordField.setVisible(true);
            passwordField.setManaged(false);
            passwordField.setVisible(false);


        } else {
            visiblePasswordField.setManaged(false);
            visiblePasswordField.setVisible(false);
            passwordField.setManaged(true);
            passwordField.setVisible(true);

        }
    }
    }

