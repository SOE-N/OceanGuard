/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fishing;
import java.util.ArrayList;
import java.io.File;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
/**
 *
 * @author jubal_zfmw2w2
 */
public class FishingManager {

    private ArrayList<FishingActivity> records;
    private ArrayList<FishingBoat> boats;

    public FishingManager() {
        records = new ArrayList<>();
        boats = new ArrayList<>();
        loadRecords();
        loadBoats();
    }

    // Add a fishing record
    public void addRecord(FishingActivity activity) {
        records.add(activity);
        saveRecords();
    }

    // Display all fishing records
    public String displayRecords() {
        String result = "";

        for (int i = 0; i < records.size(); i++) {
            result = result + records.get(i).getDetails() + "\n\n";
        }

        return result;
    }

    // Search fishing records by species
    public String searchRecords(String species) {
        String result = "";

        for (int i = 0; i < records.size(); i++) {

            if (records.get(i).getSpecies().equalsIgnoreCase(species)) {
                result = result + records.get(i).getDetails() + "\n\n";
            }
        }

        return result;
    }

    // Delete a fishing record
    public void deleteRecord(int index) {
        if (index >= 0 && index < records.size()) {
            records.remove(index);
            saveRecords();
        }
    }

    public ArrayList<FishingActivity> getRecords() {
        return records;
    }

    // Add a boat
    public void addBoat(FishingBoat boat) {
        boats.add(boat);
        saveBoats();
    }

    // Search for a boat by ID
    public FishingBoat searchBoat(String boatId) {

        for (int i = 0; i < boats.size(); i++) {

            if (boats.get(i).getBoatId().equalsIgnoreCase(boatId)) {
                return boats.get(i);
            }
        }

        return null;
    }

    // Delete a boat
    public void deleteBoat(int index) {
        if (index >= 0 && index < boats.size()) {
            boats.remove(index);
            saveBoats();
        }
    }

    public ArrayList<FishingBoat> getBoats() {
        return boats;
    }
    
    
    // Save fishing records to a text file
    public void saveRecords() {

        try {
            FileWriter writer = new FileWriter("fishing_records.txt");

            for (int i = 0; i < records.size(); i++) {

                FishingActivity activity = records.get(i);

                String type;

                if (activity instanceof CommercialFishing) {
                    type = "Commercial";
                } else {
                    type = "Recreational";
                }

                writer.write(type + ";"
                        + activity.getSpecies() + ";"
                        + activity.getQuantity() + ";"
                        + activity.getLocation() + ";"
                        + activity.getDate() + ";"
                        + activity.getCatchLimit() + "\n");
            }

            writer.close();

        } catch (IOException e) {
            javax.swing.JOptionPane.showMessageDialog(null,
                    "Error saving fishing records.");
        }
    }
    
    
    // Load fishing records from a text file
    public void loadRecords() {

        File file = new File("fishing_records.txt");

        if (!file.exists()) {
            return;
        }

        try {
            BufferedReader reader = new BufferedReader(
                    new FileReader(file));

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(";");

                if (data.length == 6) {

                    String type = data[0];
                    String species = data[1];
                    double quantity = Double.parseDouble(data[2]);
                    String location = data[3];
                    String date = data[4];
                    double limit = Double.parseDouble(data[5]);

                    FishingActivity activity;

                    if (type.equals("Commercial")) {
                        activity = new CommercialFishing(
                                species, quantity, location, date, limit);
                    } else {
                        activity = new RecreationalFishing(
                                species, quantity, location, date, limit);
                    }

                    records.add(activity);
                }
            }

            reader.close();

        } catch (IOException | NumberFormatException e) {
            javax.swing.JOptionPane.showMessageDialog(null,
                    "Error loading fishing records.");
        }
    }
    
    
    // Save boats to a text file
    public void saveBoats() {

        try {
            FileWriter writer = new FileWriter("fishing_boats.txt");

            for (int i = 0; i < boats.size(); i++) {

                FishingBoat boat = boats.get(i);

                writer.write(boat.getBoatId() + ";"
                        + boat.getBoatName() + ";"
                        + boat.getOwnerName() + "\n");
            }

            writer.close();

        } catch (IOException e) {
            javax.swing.JOptionPane.showMessageDialog(null,
                    "Error saving boats.");
        }
    }
    
    
    // Load boats from a text file
    public void loadBoats() {

        File file = new File("fishing_boats.txt");

        if (!file.exists()) {
            return;
        }

        try {
            BufferedReader reader = new BufferedReader(
                    new FileReader(file));

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(";");

                if (data.length == 3) {

                    FishingBoat boat = new FishingBoat(
                            data[0], data[1], data[2]);

                    boats.add(boat);
                }
            }

            reader.close();

        } catch (IOException e) {
            javax.swing.JOptionPane.showMessageDialog(null,
                    "Error loading boats.");
        }
    }
}
