package com.example.ics108_project.utill;

import javafx.stage.Stage;

import java.io.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Scanner;

public class RequestsDataBase {
    static ArrayList<Requests> requestsArrayList = new ArrayList<>();

    public RequestsDataBase(String filePath) throws IOException { // reading
        FileInputStream readingFile = null;
        try {
            readingFile = new FileInputStream(filePath);
        } catch (FileNotFoundException ex) {
            throw new RuntimeException(ex);
        }
        Scanner scnr = new Scanner(readingFile);
        while (scnr.hasNext()){
            String[] data = scnr.nextLine().split("\\|");
            String user = data[0].trim();
            String roomLocation = data[1].trim();
            String roomNum = data[2].trim();
            LocalDateTime startTime = LocalDateTime.parse(data[3].trim());
            LocalDateTime endTime = LocalDateTime.parse(data[4].trim());
            String roomID = roomLocation + " | " + roomNum;
            requestsArrayList.add(new Requests(user,roomID,startTime,endTime));
        }
    }

    public RequestsDataBase(Stage stage, String filePath) throws IOException {
        this(filePath);
        stage.setOnCloseRequest(e->{
            try {
                FileOutputStream writingFile = new FileOutputStream(filePath);
                PrintWriter printWriter = new PrintWriter(writingFile);
                for (int i = 0; i < requestsArrayList.size(); i++) {
                    Requests request = requestsArrayList.get(i);
                    printWriter.println(request.toString());
                }
                printWriter.close();
                writingFile.close();

            } catch (Exception ex) {
                throw new RuntimeException(ex);
            }


        });
    }

    public static void addRequest(Requests request){
        requestsArrayList.add(request);
    }

    public static ArrayList<Requests> getRequestsArrayList() {
        return requestsArrayList;
    }
    public static int requestsNum(){ return requestsArrayList.size(); }
}
