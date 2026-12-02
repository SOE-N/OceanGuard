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

/**
 *
 * @author Soe
 */

public class ConservationIOManager {

    private final String FILE_NAME = "monitoring.txt";

    // Method to save Monitoring records into a TXT file
    public void saveMonitoring(ArrayList<Monitoring> monitoringList) {

        try {
            // Create a File object
            File f = new File(FILE_NAME);

            // Create FileWriter and BufferedWriter objects
            FileWriter fw = new FileWriter(f);
            BufferedWriter bWriter = new BufferedWriter(fw);
            
            for (Monitoring monitoring : monitoringList) {

                bWriter.write(monitoring.getRecordID() + "|" +
                        monitoring.getSpecies() + "|" +
                        monitoring.getLocation() + "|" +
                        monitoring.getDate() + "|" +
                        monitoring.getNumberSeen() + "|" +
                        monitoring.getBehaviour() + "|" +
                        monitoring.getDescription());

                
                bWriter.write("\n"); 
            }

            bWriter.close();

            System.out.println("Success writing to File: " + f);

        } catch (IOException e) {
            System.out.println(e.toString());
            System.out.println("Problem writing to File");
        }
    }


    // Method to load Monitoring records from a TXT file
    public ArrayList<Monitoring> loadMonitoring() {

        ArrayList<Monitoring> monitoringList = new ArrayList<>();

        try {
            File f = new File(FILE_NAME); // Create a File object

            FileReader fr = new FileReader(f); // Create FileReader and BufferedReader objects
            BufferedReader bReader = new BufferedReader(fr);
            String line = bReader.readLine(); // Read the first line      
            while (line != null) { // Continue reading until the end of the file  
                String[] data = line.split("\\|", -1); // Separate the values using |

                // Create a Monitoring object
                Monitoring monitoring = new Monitoring(
                        Integer.parseInt(data[4]),
                        data[5],
                        data[6],
                        data[0],
                        data[1],
                        data[2],
                        data[3]
                );

                
                monitoringList.add(monitoring); // Add the object to the ArrayList

                
                line = bReader.readLine(); // Read the next line
            }        
            bReader.close(); // Close the file stream
            System.out.println("Success reading from File: " + f);
        } catch (IOException e) {
            System.out.println(e.toString());
            System.out.println("Problem reading from File");
        }

        return monitoringList;
    }
}

