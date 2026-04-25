package com.example.ics108_project.utill;

import javafx.stage.Stage;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;


// Like usersDataBase we needed a Rooms dataBase to store Rooms when closing the application.
public class RoomDataBase {
    static HashMap<String, RoomInfo> roomMap = new HashMap<>();

    //load the rooms
    public RoomDataBase(String filePath) throws Exception { // to read from the file
        FileInputStream readingFile = new FileInputStream(filePath);
        Scanner scnr = new Scanner(readingFile);
        while (scnr.hasNext()) {
            String[] data = scnr.nextLine().split("\\|");
            String roomLocation = data[0].trim();
            String roomNum = data[1].trim();
            String capacity = data[2].trim();
            LocalDateTime start = LocalDateTime.parse(data[3].trim());
            LocalDateTime end = LocalDateTime.parse(data[4].trim());
            String reservedState = data[5].trim();

            String roomID = roomLocation + " | " + roomNum;
            RoomInfo info = new RoomInfo(capacity, start, end);
            roomMap.put(roomID, info);
        }
        readingFile.close();

    }

    //save the rooms
    public RoomDataBase(Stage mainStage, String filePath) throws Exception {
        this(filePath);
        mainStage.setOnCloseRequest(e->{
            try {
                FileOutputStream writingFile = new FileOutputStream(filePath);
                PrintWriter printWriter = new PrintWriter(writingFile);

                // The keys represent the userIds
                ArrayList<String> keys = new ArrayList<>(roomMap.keySet());

                // The values represent the other information
                ArrayList<RoomInfo> values = new ArrayList<>(roomMap.values());

                for (int i = 0; i < roomMap.size(); i++) {
                    String roomID = keys.get(i);
                    RoomInfo info = roomMap.get(roomID);

                    printWriter.println(roomID + " | " +
                            info.getCapacity() + " | " +
                            info.getStartTime() + " | " +
                            info.getEndTime() + " | " +
                            info.getReservedState());

                }
                printWriter.close();
            } catch (Exception ex) {
                throw new RuntimeException(ex);
            }
        });
    }
    public RoomDataBase(){}



    public static HashMap<String, RoomInfo> getRoomMap() {return roomMap;}
}