package com.example.ics108_project.utill;

import javafx.stage.Stage;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

//storing unique userNames and their values in hashmap.
public class UsersDataBase {
    static HashMap <String,UserInfo> dataMap = new HashMap<>();

    public UsersDataBase(String filePath)throws Exception{
        FileInputStream readingFile = new FileInputStream(filePath);
        Scanner scnr = new Scanner(readingFile);
        while (scnr.hasNext()) {
            String[] userInfo = scnr.next().split("\\|");
            //userName
            String data1 = userInfo[0].trim();
            //password
            String data2 = userInfo[1].trim();
            //role
            String data3 = userInfo[2].trim();
            UserInfo userInfoClass = new UserInfo(data2,data3);
            dataMap.put(data1,userInfoClass);
        }
        readingFile.close();
    }

    // This constructor is used to initialize the database and save data when the application closes.
    public UsersDataBase(Stage mainStage, String filePath) throws Exception {
            this(filePath);
            mainStage.setOnCloseRequest(e->{
                try {
                    FileOutputStream writingFile = new FileOutputStream(filePath);
                    PrintWriter printWriter = new PrintWriter(writingFile);

                    // The keys represent the userIds
                    ArrayList<String> keys = new ArrayList<>(dataMap.keySet());

                    // The values represent the other information
                    ArrayList<UserInfo> values = new ArrayList<>(dataMap.values());

                    for (int i = 0; i < dataMap.size(); i++) {
                        printWriter.println(keys.get(i)+ "|" + values.get(i));
                    }
                    printWriter.close();
                    writingFile.close();
                } catch (Exception ex) {
                    throw new RuntimeException(ex);
                }
            });
        }


    public HashMap getDataMap(){
        return dataMap;
    }
}
