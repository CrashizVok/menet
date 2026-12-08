package com.example.demo;

import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.stage.FileChooser;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.ResourceBundle;
import java.util.Scanner;

public class HelloController implements Initializable {
    static ArrayList<Felvonulas> data = new ArrayList<>();

    ObservableList<>

    @FXML
    protected void exit() {
        System.exit(0);
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        for (Felvonulas line : data){
            System.out.println(line);
        }

    }

    @FXML
    public void open(){
        FileChooser chooser = new FileChooser();
        chooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter(
                        "CSV fájlok", "*.csv"
                )
        );

        File selectedFile = chooser.showOpenDialog(HelloApplication.scene.getWindow());
        if (selectedFile != null) {
            try (Scanner scanner = new Scanner(
                    new File(String.valueOf(selectedFile)),
                    StandardCharsets.UTF_8
            )) {
                if (scanner.hasNextLine()) {
                    scanner.nextLine();
                }

                while (scanner.hasNextLine()) {
                    Felvonulas felv = new Felvonulas();

                    String line = scanner.nextLine();
                    String[] fields = line.split(";", -1);
                    System.out.println(Arrays.toString(fields));
                    felv.setDemonstration_id(Integer.parseInt(fields[0]));
                    felv.setDemonstration_name(fields[1]);
                    felv.setDate(fields[2]);
                    felv.setCount(Integer.parseInt(fields[3]));
                    felv.setParty(fields[4]);
                    felv.setLeader_name(fields[5]);
                    felv.setAttendant_name(fields[6]);

                    data.add(felv);
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }


    }
}

