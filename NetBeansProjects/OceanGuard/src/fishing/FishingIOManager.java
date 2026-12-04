/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fishing;
import java.io.File;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 *
 * @author jubal_zfmw2w2
 */
public class FishingIOManager {

    // Save fishing records
    public void saveRecords(ArrayList<FishingActivity> records) {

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
            JOptionPane.showMessageDialog(null,
                    "Error saving fishing records.");
        }
    }

    // Load fishing records
    public void loadRecords(ArrayList<FishingActivity> records) {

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
                                species, quantity, location,
                                date, limit);
                    } else {
                        activity = new RecreationalFishing(
                                species, quantity, location,
                                date, limit);
                    }

                    records.add(activity);
                }
            }

            reader.close();

        } catch (IOException | NumberFormatException e) {
            JOptionPane.showMessageDialog(null,
                    "Error loading fishing records.");
        }
    }

    // Save registered boats
    public void saveBoats(ArrayList<FishingBoat> boats) {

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
            JOptionPane.showMessageDialog(null,
                    "Error saving boats.");
        }
    }

    // Load registered boats
    public void loadBoats(ArrayList<FishingBoat> boats) {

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
            JOptionPane.showMessageDialog(null,
                    "Error loading boats.");
        }
    }
}
