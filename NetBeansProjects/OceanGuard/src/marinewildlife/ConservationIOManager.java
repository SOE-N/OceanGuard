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
    
    private final String MONITORING_FILE = "monitoring.txt";
    private final String RESCUE_FILE = "rescue.txt";
    private final String VOLUNTEER_FILE = "volunteer.txt";

    // Method to save Monitoring records into a TXT file
    public void saveMonitoring(ArrayList<Monitoring> monitoringList) {

        try {
            // Create a File object
            File f = new File(MONITORING_FILE);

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
    
    // Method to save Rescue Reports into a TXT file
    public void saveRescueReports(ArrayList<RescueReport> rescueList) {

        try {
            File f = new File(RESCUE_FILE);

            FileWriter fw = new FileWriter(f);
            BufferedWriter bWriter = new BufferedWriter(fw);

            for (RescueReport rescue : rescueList) {

                bWriter.write(rescue.getRecordID() + "|" +
                        rescue.getSpecies() + "|" +
                        rescue.getLocation() + "|" +
                        rescue.getDate() + "|" +
                        rescue.getCondition());

                bWriter.write("\n");
            }

            bWriter.close();

            System.out.println("Success writing to File: " + f);

        } catch (IOException e) {
            System.out.println(e.toString());
            System.out.println("Problem writing to File");
        }
    }
    
    // Method to save Volunteer records into a TXT file
    public void saveVolunteers(ArrayList<Volunteer> volunteerList) {

        try {
            File f = new File(VOLUNTEER_FILE);

            FileWriter fw = new FileWriter(f);
            BufferedWriter bWriter = new BufferedWriter(fw);

            for (Volunteer volunteer : volunteerList) {

                bWriter.write(volunteer.getVolunteerID() + "|" +
                        volunteer.getFirstName() + "|" +
                        volunteer.getLastName() + "|" +
                        volunteer.getEmail() + "|" +
                        volunteer.getPhone() + "|" +
                        volunteer.getAddress() + "|" +
                        volunteer.getInterest() + "|" +
                        volunteer.getAvailability() + "|" +
                        volunteer.getDuration());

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
            File f = new File(MONITORING_FILE); // Create a File object

            FileReader fr = new FileReader(f); // Create FileReader and BufferedReader objects
            BufferedReader bReader = new BufferedReader(fr);
            String line = bReader.readLine(); // Read the first line      
            while (line != null) { // Continue reading until the end of the file  
                String[] data = line.split("\\|", -1); // Separate the values using |

                // Check whether the line contains all 7 values
                if (data.length != 7) {
                    System.out.println("Invalid monitoring record: " + line);
                    line = bReader.readLine();
                    continue;
                }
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
    
    // Method to load Rescue Reports from a TXT file
    public ArrayList<RescueReport> loadRescueReports() {

        ArrayList<RescueReport> rescueList = new ArrayList<>();

        try {
            File f = new File(RESCUE_FILE);

            FileReader fr = new FileReader(f);
            BufferedReader bReader = new BufferedReader(fr);

            String line = bReader.readLine();

            while (line != null) {

                String[] data = line.split("\\|", -1);

                if (data.length != 5) {
                    System.out.println("Invalid rescue report: " + line);
                    line = bReader.readLine();
                    continue;
                }

                RescueReport rescue = new RescueReport(
                        data[4],
                        data[0],
                        data[1],
                        data[2],
                        data[3]
                );

                rescueList.add(rescue);

                line = bReader.readLine();
            }

            bReader.close();

            System.out.println("Success reading from File: " + f);

        } catch (IOException e) {
            System.out.println(e.toString());
            System.out.println("Problem reading from File");
        }

        return rescueList;
    }
    
    // Method to load Volunteer records from a TXT file
    public ArrayList<Volunteer> loadVolunteers() {

        ArrayList<Volunteer> volunteerList = new ArrayList<>();

        try {
            File f = new File(VOLUNTEER_FILE);

            FileReader fr = new FileReader(f);
            BufferedReader bReader = new BufferedReader(fr);

            String line = bReader.readLine();

            while (line != null) {

                String[] data = line.split("\\|", -1);

                // Check whether the line contains all 9 values
                if (data.length != 9) {
                    System.out.println("Invalid volunteer record: " + line);
                    line = bReader.readLine();
                    continue;
                }

                // Create a Volunteer object
                Volunteer volunteer = new Volunteer(
                        data[0],
                        data[1],
                        data[2],
                        data[3],
                        data[4],
                        data[5],
                        data[6],
                        data[7],
                        data[8]
                );

                volunteerList.add(volunteer);

                line = bReader.readLine();
            }

            bReader.close();

            System.out.println("Success reading from File: " + f);

        } catch (IOException e) {
            System.out.println(e.toString());
            System.out.println("Problem reading from File");
        }

        return volunteerList;
    }
}

