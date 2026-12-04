/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fishing;
import java.util.ArrayList;
/**
 *
 * @author jubal_zfmw2w2
 */
  public class FishingManager {

    private ArrayList<FishingActivity> records;
    private ArrayList<FishingBoat> boats;
    private FishingIOManager ioManager;

    public FishingManager() {
        records = new ArrayList<>();
        boats = new ArrayList<>();
        ioManager = new FishingIOManager();

        ioManager.loadRecords(records);
        ioManager.loadBoats(boats);
    }

    // Add a fishing record
    public void addRecord(FishingActivity activity) {
        records.add(activity);
        ioManager.saveRecords(records);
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

    // Delete a fishing record by index
    public void deleteRecord(int index) {

        if (index >= 0 && index < records.size()) {
            records.remove(index);
            ioManager.saveRecords(records);
        }
    }

    // Delete the selected fishing activity
    public void deleteRecord(FishingActivity activity) {

        if (records.contains(activity)) {
            records.remove(activity);
            ioManager.saveRecords(records);
        }
    }

    public ArrayList<FishingActivity> getRecords() {
        return records;
    }

    // Add a boat
    public void addBoat(FishingBoat boat) {
        boats.add(boat);
        ioManager.saveBoats(boats);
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
            ioManager.saveBoats(boats);
        }
    }

    public ArrayList<FishingBoat> getBoats() {
        return boats;
    }
}