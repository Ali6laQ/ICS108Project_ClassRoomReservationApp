package com.example.ics108_project;

import com.example.ics108_project.utill.*;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.File;
import java.util.HashMap;
//import java.lang.classfile.Label;

public class LoginScreen extends Application {
    // Creating needed labels
    Label welcomeLabel = new Label("Welcome!");
    Label registerLabel = new Label("I don't have an account");
    Label wrongInputLabel = new Label("");

    // Creating TextFields
    TextField usernameField = new TextField();
    PasswordField passwordField = new PasswordField();
    TextField visiblePasswordField = new TextField();


    // Creating Buttons
    Button loginBtn = new Button("Login");

    // Creating panes
    VBox pane = new VBox();
    VBox innerpane = new VBox();

    //Creating scene
    Scene scene = new Scene(pane,450,600);

    // to make space around the borders of the window
    Insets ins = new Insets(30);

    // to make a checkbox
    CheckBox showPasswordCheckBox = new CheckBox("Show password");


    @Override
    public void start(Stage stage) throws Exception {
        stage.setTitle("Classroom Reservation System"); // setting a title

        // adding the components to the panes
        innerpane.getChildren().addAll(usernameField,passwordField,visiblePasswordField,showPasswordCheckBox, wrongInputLabel);
        pane.getChildren().addAll(welcomeLabel,innerpane,loginBtn,registerLabel);

        // setting the padding
        pane.setPadding(ins);
        // make every element at the center
        pane.setAlignment(Pos.TOP_CENTER);
        innerpane.setAlignment(Pos.CENTER);

        VBox.setMargin(welcomeLabel, new Insets(10, 0, 90, 0));
        VBox.setMargin(usernameField, new Insets(20, 0, 20, 0));
        VBox.setMargin(passwordField, new Insets(0, 0, 30, 0));
        VBox.setMargin(visiblePasswordField, new Insets(0, 0, 30, 0));
        VBox.setMargin(showPasswordCheckBox, new Insets(0,0,15,0));
        VBox.setMargin(wrongInputLabel, new Insets(0,0,15,0));
        VBox.setMargin(loginBtn, new Insets(0, 0, 40, 0));

        // Change the width of the textfields and button
        usernameField.setPrefWidth(250);
        passwordField.setPrefWidth(250);
        loginBtn.setPrefWidth(250);

        // Change the height of the textfields and button
        usernameField.setPrefHeight(35);
        passwordField.setPrefHeight(35);
        loginBtn.setPrefHeight(35);


        // more styling for the fields
        usernameField.setPromptText("Enter your Username");
        passwordField.setPromptText("Enter your Password");
        visiblePasswordField.setPromptText("Enter your Password");
        // apply the css styling
        scene.getStylesheets().add("style.css");
        registerLabel.getStyleClass().add("underlined-label");
        welcomeLabel.getStyleClass().add("welcome-label");
        usernameField.getStyleClass().add("username-textField");
        passwordField.getStyleClass().add("password-textField");
        wrongInputLabel.getStyleClass().add("error-label");

        //to make show password checkbox work
        showPasswordCheckBox.setOnAction(new ShowPassword(showPasswordCheckBox,visiblePasswordField,passwordField));

        // make the wrongInput label initially invisible
        wrongInputLabel.setManaged(false);

        // to switch to the register window
        registerLabel.setOnMouseClicked(
                e -> {
                    RegisterScene registerScene = new RegisterScene(stage,scene);
                    stage.setScene(registerScene.getScene());
                    usernameField.setText("");
                    passwordField.setText("");
                }
        );





        //BackEnd//

        loginBtn.setOnAction(e-> {
            String file = new File("src/main/resources/users.txt").toString();// to solve absolute path problem
            UsersDataBase usersDataBase = null;
            try {
                usersDataBase = new UsersDataBase(file);
            } catch (Exception ex) {
                throw new RuntimeException(ex);
            }
            String username = usernameField.getText().trim();
            String password = passwordField.getText().trim();

            // getting the saved values from the map that has the file data
            HashMap<String, UserInfo> dataMap = usersDataBase.getDataMap();

            // all these if statements to check if the entered data ( userName , password , adminKey ) is valid or not.
            // if not then the system will tell the user that it is not correct data.
            if (!username.isEmpty() && !password.isEmpty()) {
                if (!dataMap.containsKey(username)) {
                    wrongInputLabel.setText("wrong username or password");
                    wrongInputLabel.setManaged(true);
                }
                if (dataMap.containsKey(username)&& !dataMap.get(username).getPassword().equals(password)) {
                    wrongInputLabel.setText("wrong username or password");
                    wrongInputLabel.setManaged(true);
                }
                if (dataMap.containsKey(username)&& dataMap.get(username).getPassword().equals(password)&& dataMap.get(username).getRole().equals("admin")) {
                    stage.setScene(new MainAdminScene(stage, scene).getScene());
                    wrongInputLabel.setManaged(false);
                    wrongInputLabel.setText("");
                    Session.setLoggedInUsername(username);
                }
                if (dataMap.containsKey(username)&& dataMap.get(username).getPassword().equals(password)&& dataMap.get(username).getRole().equals("user")) {
                    stage.setScene(new UserSearchScene(stage, scene).getScene());
                    wrongInputLabel.setManaged(false);
                    wrongInputLabel.setText("");
                    Session.setLoggedInUsername(username);
                }
            }
        });





        // Makes components expand to fill available space
        Maximize maximize = new Maximize(pane);
        // Setting the scene and showing the window
        stage.setScene(scene);
        stage.show();

    }

    public static void main(String[] args) {
        launch();
    }
}