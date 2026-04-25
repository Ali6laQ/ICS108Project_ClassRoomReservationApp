package com.example.ics108_project.utill;

import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

public class NotificationBell extends Pane  {

    private final Label notificationLabel;

    public NotificationBell() {
        // Load your bell image with red dot
        ImageView bellIcon = new ImageView(new Image("notification.png"));
        bellIcon.setFitWidth(64);
        bellIcon.setFitHeight(64);
        notificationLabel = new Label("");
        notificationLabel.setStyle("-fx-text-fill: white;" +
                "-fx-font-size: 12px;" +
                "-fx-font-weight: bold;"
                );
        bellIcon.setOnMouseEntered(e -> {
            bellIcon.setStyle(
                    "       -fx-scale-x: 1.1;" +
                            "-fx-scale-y: 1.1;" +
                            "-fx-effect: dropshadow(gaussian, gray, 10, 0.5, 0, 0);" +
                            "-fx-cursor: hand;"
            );
            notificationLabel.setStyle(" -fx-scale-x: 1.1;" +
                                         "-fx-scale-y: 1.1;" +
                    "-fx-effect: dropshadow(gaussian, gray, 10, 0.5, 0, 0);");
        });

        bellIcon.setOnMouseExited(e -> {
            bellIcon.setStyle(""); // Clear style
            notificationLabel.setStyle("");
        });


        // Add to pane
        getChildren().addAll(bellIcon, notificationLabel);

        // Position the label manually
        notificationLabel.setLayoutX(45);
        notificationLabel.setLayoutY(2);
    }
    public void setNotificationCount(int count) {
        notificationLabel.setText(String.valueOf(count));
        notificationLabel.setVisible(count > 0);
    }
}
