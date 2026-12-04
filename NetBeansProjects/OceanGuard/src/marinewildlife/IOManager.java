/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package marinewildlife;

import java.io.File;
import java.io.FileWriter;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.ArrayList;
import java.io.FileOutputStream;
import java.io.FileInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectInputStream;

/**
 *
 * @author Soe
 */

public class IOManager {

    private final String MONITORING_FILE = "monitoring.txt";
    private final String RESCUE_FILE = "rescue.txt";
    private final String VOLUNTEER_FILE = "volunteer.txt";

    

    
    // SAVE MONITORING RECORDS
    
    public void serializeMonitoring(ArrayList<Monitoring> list) {
        try (ObjectOutputStream output = new ObjectOutputStream(
                new FileOutputStream("monitoring.dat"))) {

            output.writeObject(list);
            System.out.println("Monitoring data saved to DAT file.");

        } catch (IOException e) {
            System.out.println("Error saving Monitoring DAT file: " + e.getMessage());
        }
    }
    
    // Deserialize Monitoring Objects from DAT File
    @SuppressWarnings("unchecked")
    public ArrayList<Monitoring> deserializeMonitoring() {

        File file = new File("monitoring.dat");

        if (!file.exists()) {
            return null;
        }

        try (ObjectInputStream input = new ObjectInputStream(
                new FileInputStream(file))) {

            return (ArrayList<Monitoring>) input.readObject();

        } catch (IOException | ClassNotFoundException | ClassCastException e) {
            System.out.println("Error loading Monitoring DAT file: " + e.getMessage());
            return null;
        }
    }
    
    

    
    // SAVE RESCUE REPORTS
    
    public void serializeRescueReports(ArrayList<RescueReport> list) {
        try (ObjectOutputStream output = new ObjectOutputStream(
                new FileOutputStream("rescue.dat"))) {

            output.writeObject(list);
            System.out.println("Rescue Reports saved to DAT file.");

        } catch (IOException e) {
            System.out.println("Error saving Rescue DAT file: " + e.getMessage());
        }
    }
    
    // Deserialize RescueReport Objects from DAT File
    @SuppressWarnings("unchecked")
    public ArrayList<RescueReport> deserializeRescueReports() {

        File file = new File("rescue.dat");

        if (!file.exists()) {
            return null;
        }

        try (ObjectInputStream input = new ObjectInputStream(
                new FileInputStream(file))) {

            return (ArrayList<RescueReport>) input.readObject();

        } catch (IOException | ClassNotFoundException | ClassCastException e) {
            System.out.println("Error loading Rescue DAT file: " + e.getMessage());
            return null;
        }
    }
    

    
    
    // SAVE VOLUNTEER RECORDS
    
    public void serializeVolunteers(ArrayList<Volunteer> list) {
        try (ObjectOutputStream output = new ObjectOutputStream(
                new FileOutputStream("volunteer.dat"))) {

            output.writeObject(list);
            System.out.println("Volunteer data saved to DAT file.");

        } catch (IOException e) {
            System.out.println("Error saving Volunteer DAT file: " + e.getMessage());
        }
    }
    
    //Deserialize Volunteer Objects from DAT File
    @SuppressWarnings("unchecked")
    public ArrayList<Volunteer> deserializeVolunteers() {

        File file = new File("volunteer.dat");

        if (!file.exists()) {
            return null;
        }

        try (ObjectInputStream input = new ObjectInputStream(
                new FileInputStream(file))) {

            return (ArrayList<Volunteer>) input.readObject();

        } catch (IOException | ClassNotFoundException | ClassCastException e) {
            System.out.println("Error loading Volunteer DAT file: " + e.getMessage());
            return null;
        }
    }
    

    

    
    
    
    // Helper method to extract a value from a labelled line
    private String getFieldValue(String line, String label) throws IOException {

        if (line == null || !line.startsWith(label)) {
            throw new IOException("Invalid file format. Expected: " + label);
        }

        return line.substring(label.length());
    }
}

