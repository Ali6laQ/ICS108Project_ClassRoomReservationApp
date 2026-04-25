package com.example.ics108_project;

import com.example.ics108_project.utill.UsersDataBase;
import com.example.ics108_project.utill.Maximize;
import com.example.ics108_project.utill.ShowPassword;
import com.example.ics108_project.utill.UserInfo;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.File;

public class RegisterScene{
    //Creating labels
    Label registerLabel = new Label("Register");
    Label wrongInputLabel = new Label("");

    // Creating Textfields
    TextField usernameField = new TextField();
    PasswordField passwordField = new PasswordField();
    TextField visiblePasswordField = new TextField();
    TextField AdminKeyTextField = new TextField();
    PasswordField  AdminKeyPasswordField = new PasswordField();
    //Creating labels
    Label backToLoginLabel = new Label("Back to login");
    // Creating button
    Button registerBtn = new Button("Register");
    // Creating panes
    VBox pane = new VBox();
    VBox innerpane = new VBox();
    //Creating scene
    Scene scene = new Scene(pane,450,600);
    // to make space around the borders of the window
    Insets ins = new Insets(30);
    // creates checkboxes
    CheckBox adminCheckBox = new CheckBox("Register as an admin");
    CheckBox showPasswordCheckBox = new CheckBox("Show password");
    CheckBox showFieldsCheckBox = new CheckBox("Show Fields");

    UsersDataBase usersDataBase; //declaring the database


    public RegisterScene(Stage mainStage,Scene loginScene){

        // adding components
        innerpane.getChildren().addAll(usernameField,passwordField,visiblePasswordField,AdminKeyTextField,AdminKeyPasswordField,showPasswordCheckBox,showFieldsCheckBox,wrongInputLabel);
        pane.getChildren().addAll(registerLabel,innerpane,registerBtn,adminCheckBox,backToLoginLabel);


        // setting the padding
        pane.setPadding(ins);
        // enable the grow and set Alignment
        Maximize maximize = new Maximize(pane); // enables the elements to grow when maximize
        pane.setAlignment(Pos.TOP_CENTER);
        innerpane.setAlignment(Pos.CENTER_LEFT);
        wrongInputLabel.setAlignment(Pos.CENTER);
        wrongInputLabel.setMaxWidth(Double.MAX_VALUE);

        // setting the margins
        VBox.setMargin(registerLabel, new Insets(0, 0, 100, 0));
        VBox.setMargin(usernameField, new Insets(0, 0, 20, 0));
        VBox.setMargin(passwordField, new Insets(0, 0, 20, 0));
        VBox.setMargin(visiblePasswordField, new Insets(0, 0, 20, 0));
        VBox.setMargin(AdminKeyTextField, new Insets(0, 0, 20, 0));
        VBox.setMargin(AdminKeyPasswordField, new Insets(0, 0, 20, 0));
        VBox.setMargin(showPasswordCheckBox, new Insets(0, 0, 20, 0));
        VBox.setMargin(showFieldsCheckBox, new Insets(0, 0, 20, 0));
        VBox.setMargin(wrongInputLabel, new Insets(0,0,15,0));
        VBox.setMargin(registerBtn, new Insets(0, 0, 25, 0));
        VBox.setMargin(adminCheckBox, new Insets(0, 0, 20, 0));

        // Making somethings invisible initially
        visiblePasswordField.setManaged(false);
        visiblePasswordField.setVisible(false);
        AdminKeyTextField.setManaged(false);
        AdminKeyTextField.setVisible(false);
        AdminKeyPasswordField.setManaged(false);
        AdminKeyPasswordField.setVisible(false);
        showFieldsCheckBox.setManaged(false);
        showFieldsCheckBox.setVisible(false);
        wrongInputLabel.setManaged(false);


        // Change the width of the textfields and button
        usernameField.setPrefWidth(250);
        passwordField.setPrefWidth(250);
        registerBtn.setPrefWidth(250);
        AdminKeyTextField.setPrefWidth(250);

        // Change the height of the textfields and buttons
        usernameField.setPrefHeight(35);
        passwordField.setPrefHeight(35);
        registerBtn.setPrefHeight(35);
        AdminKeyTextField.setPrefHeight(35);


        // more styling for the fields
        usernameField.setPromptText("Enter your Username");
        passwordField.setPromptText("Enter your Password");
        visiblePasswordField.setPromptText("Enter your Password");
        AdminKeyTextField.setPromptText("Enter admin key");
        AdminKeyPasswordField.setPromptText("Enter admin key");



        // applying the styles from the css file
        pane.getStylesheets().add("style.css");
        registerLabel.getStyleClass().add("welcome-label");
        backToLoginLabel.getStyleClass().add("underlined-label");
        wrongInputLabel.getStyleClass().add("error-label");

        // to go back to the login screen
        backToLoginLabel.setOnMouseClicked(
                e -> {
                    mainStage.setScene(loginScene);
                }
        );

        // make the admin key field visible when the checkbox is active and make showFieldsCheckBox visible instead of show password
        adminCheckBox.setOnAction(
                e -> {
                    if (adminCheckBox.isSelected()){
                        AdminKeyPasswordField.setVisible(true);
                        AdminKeyPasswordField.setManaged(true);
                        VBox.setMargin(registerLabel, new Insets(0, 0, 60, 0));
                        showFieldsCheckBox.setManaged(true);
                        showFieldsCheckBox.setVisible(true);
                        showPasswordCheckBox.setManaged(false);
                        showPasswordCheckBox.setVisible(false);
                        if (showFieldsCheckBox.isSelected()) {
                            AdminKeyTextField.setVisible(true);
                            AdminKeyTextField.setManaged(true);
                            AdminKeyPasswordField.setVisible(false);
                            AdminKeyPasswordField.setManaged(false);
                        }
                    }
                    else {
                        AdminKeyTextField.setVisible(false);
                        AdminKeyTextField.setManaged(false);
                        AdminKeyPasswordField.setVisible(false);
                        AdminKeyPasswordField.setManaged(false);
                        VBox.setMargin(registerLabel, new Insets(0, 0, 100, 0));
                        showFieldsCheckBox.setManaged(false);
                        showFieldsCheckBox.setVisible(false);
                        showPasswordCheckBox.setManaged(true);
                        showPasswordCheckBox.setVisible(true);
                    }
                }
        );

        showPasswordCheckBox.selectedProperty().bindBidirectional(showFieldsCheckBox.selectedProperty()); //syncs the two check boxes
        ShowPassword showPassword = new ShowPassword(showPasswordCheckBox,visiblePasswordField,passwordField); // creates ShowPassword object to add it to showPasswordCheckBox
        ShowPassword showPasswordByShowFields = new ShowPassword(showFieldsCheckBox,visiblePasswordField,passwordField); // creates ShowPassword object to add it to showFieldsCheckBox
        ShowPassword showAdminKey = new ShowPassword(showFieldsCheckBox,AdminKeyTextField,AdminKeyPasswordField);
        showPasswordCheckBox.setOnAction(showPassword); // shows the password when showPasswordCheckBox is pressed

        // show the password and admin key when the showFieldsCheckBox is pressed
        showFieldsCheckBox.setOnAction(
                e-> {
                    showPasswordByShowFields.handle(e);
                    showAdminKey.handle(e);
                }
        );



        //BackEnd//
        String file = new File("src/main/resources/users.txt").toString(); // to solve absolute path problem
        try {
            usersDataBase = new UsersDataBase(mainStage,file);
            registerBtn.setOnAction(e-> {
                String username = usernameField.getText().trim();
                String password = passwordField.getText().trim();
                UserInfo userInfoClass = null;
                if (!usersDataBase.getDataMap().containsKey(username) && !username.isEmpty() && !password.isEmpty()) {
                    if (adminCheckBox.isSelected() && AdminKeyTextField.getText().equals("admin")) {
                        userInfoClass = new UserInfo(password, "admin");
                        wrongInputLabel.setText("");
                        wrongInputLabel.setManaged(false);
                        usersDataBase.getDataMap().put(username, userInfoClass);
                        mainStage.setScene(loginScene);
                    }
                    else if (adminCheckBox.isSelected() && !AdminKeyTextField.getText().equals("admin")) {
                        wrongInputLabel.setText("wrong admin Key");
                        wrongInputLabel.setManaged(true);
                    }
                    else {
                        userInfoClass = new UserInfo(password, "user");
                        wrongInputLabel.setText("");
                        wrongInputLabel.setManaged(false);
                        usersDataBase.getDataMap().put(username, userInfoClass);
                        mainStage.setScene(loginScene);
                    }
                }
                else {
                    wrongInputLabel.setText("Username is taken");
                    wrongInputLabel.setManaged(true);
                }
            });
        }
        catch (Exception e) {
            throw new RuntimeException(e);
        }











    }

    public Scene getScene(){
        return scene; // to show this window
    }
}
