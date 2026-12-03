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

public class IOManager {

    private final String MONITORING_FILE = "monitoring.txt";
    private final String RESCUE_FILE = "rescue.txt";
    private final String VOLUNTEER_FILE = "volunteer.txt";

    // Helper method to extract a value from a labelled line
    private String getFieldValue(String line, String label) throws IOException {

        if (line == null || !line.startsWith(label)) {
            throw new IOException("Invalid file format. Expected: " + label);
        }

        return line.substring(label.length());
    }

    
    // SAVE MONITORING RECORDS
    
    public void saveMonitoring(ArrayList<Monitoring> monitoringList) {

        try {
            BufferedWriter bWriter = new BufferedWriter(
                    new FileWriter(MONITORING_FILE));

            for (Monitoring monitoring : monitoringList) {

                bWriter.write("Record ID: " + monitoring.getRecordID());
                bWriter.newLine();

                bWriter.write("Species: " + monitoring.getSpecies());
                bWriter.newLine();

                bWriter.write("Location: " + monitoring.getLocation());
                bWriter.newLine();

                bWriter.write("Date: " + monitoring.getDate());
                bWriter.newLine();

                bWriter.write("Number Seen: " + monitoring.getNumberSeen());
                bWriter.newLine();

                bWriter.write("Behaviour: " + monitoring.getBehaviour());
                bWriter.newLine();

                bWriter.write("Description: " + monitoring.getDescription());
                bWriter.newLine();

                bWriter.write("--------------------------------");
                bWriter.newLine();
            }

            bWriter.close();

            System.out.println("Successfully saved monitoring records.");

        } catch (IOException e) {
            System.out.println("Problem saving monitoring records: " + e.getMessage());
        }
    }

    
    // SAVE RESCUE REPORTS
    

    public void saveRescueReports(ArrayList<RescueReport> rescueList) {

        try {
            BufferedWriter bWriter = new BufferedWriter(
                    new FileWriter(RESCUE_FILE));

            for (RescueReport rescue : rescueList) {

                bWriter.write("Condition: " + rescue.getCondition());
                bWriter.newLine();

                bWriter.write("Record ID: " + rescue.getRecordID());
                bWriter.newLine();

                bWriter.write("Species: " + rescue.getSpecies());
                bWriter.newLine();

                bWriter.write("Location: " + rescue.getLocation());
                bWriter.newLine();

                bWriter.write("Date: " + rescue.getDate());
                bWriter.newLine();

                bWriter.write("--------------------------------");
                bWriter.newLine();
            }

            bWriter.close();

            System.out.println("Successfully saved rescue reports.");

        } catch (IOException e) {
            System.out.println("Problem saving rescue reports: " + e.getMessage());
        }
    }

    
    // SAVE VOLUNTEER RECORDS
    

    public void saveVolunteers(ArrayList<Volunteer> volunteerList) {

        try {
            BufferedWriter bWriter = new BufferedWriter(
                    new FileWriter(VOLUNTEER_FILE));

            for (Volunteer volunteer : volunteerList) {

                bWriter.write("Volunteer ID: " + volunteer.getVolunteerID());
                bWriter.newLine();

                bWriter.write("First Name: " + volunteer.getFirstName());
                bWriter.newLine();

                bWriter.write("Last Name: " + volunteer.getLastName());
                bWriter.newLine();

                bWriter.write("Email: " + volunteer.getEmail());
                bWriter.newLine();

                bWriter.write("Phone: " + volunteer.getPhone());
                bWriter.newLine();

                bWriter.write("Address: " + volunteer.getAddress());
                bWriter.newLine();

                bWriter.write("Interest: " + volunteer.getInterest());
                bWriter.newLine();

                bWriter.write("Availability: " + volunteer.getAvailability());
                bWriter.newLine();

                bWriter.write("Duration: " + volunteer.getDuration());
                bWriter.newLine();

                bWriter.write("--------------------------------");
                bWriter.newLine();
            }

            bWriter.close();

            System.out.println("Successfully saved volunteer records.");

        } catch (IOException e) {
            System.out.println("Problem saving volunteer records: " + e.getMessage());
        }
    }

    
    // LOAD MONITORING RECORDS

    public ArrayList<Monitoring> loadMonitoring() {

        ArrayList<Monitoring> monitoringList = new ArrayList<>();

        try {
            BufferedReader bReader = new BufferedReader(
                    new FileReader(MONITORING_FILE));

            String line;

            while ((line = bReader.readLine()) != null) {

                if (line.trim().isEmpty() || line.startsWith("---")) {
                    continue;
                }

                String recordID = getFieldValue(line, "Record ID: ");
                String species = getFieldValue(bReader.readLine(), "Species: ");
                String location = getFieldValue(bReader.readLine(), "Location: ");
                String date = getFieldValue(bReader.readLine(), "Date: ");
                int numberSeen = Integer.parseInt(
                        getFieldValue(bReader.readLine(), "Number Seen: "));
                String behaviour = getFieldValue(bReader.readLine(), "Behaviour: ");
                String description = getFieldValue(bReader.readLine(), "Description: ");

                Monitoring monitoring = new Monitoring(
                        numberSeen,
                        behaviour,
                        description,
                        recordID,
                        species,
                        location,
                        date
                );

                monitoringList.add(monitoring);

                // Skip the separator line
                bReader.readLine();
            }

            bReader.close();

            System.out.println("Successfully loaded monitoring records.");

        } catch (IOException | NumberFormatException e) {
            System.out.println("Problem loading monitoring records: " + e.getMessage());
        }

        return monitoringList;
    }

    // LOAD RESCUE REPORTS

    public ArrayList<RescueReport> loadRescueReports() {

        ArrayList<RescueReport> rescueList = new ArrayList<>();

        try {
            BufferedReader bReader = new BufferedReader(
                    new FileReader(RESCUE_FILE));

            String line;

            while ((line = bReader.readLine()) != null) {

                if (line.trim().isEmpty() || line.startsWith("---")) {
                    continue;
                }

                String condition = getFieldValue(line, "Condition: ");
                String recordID = getFieldValue(bReader.readLine(), "Record ID: ");
                String species = getFieldValue(bReader.readLine(), "Species: ");
                String location = getFieldValue(bReader.readLine(), "Location: ");
                String date = getFieldValue(bReader.readLine(), "Date: ");

                RescueReport rescue = new RescueReport(
                        condition,
                        recordID,
                        species,
                        location,
                        date
                );

                rescueList.add(rescue);

                // Skip the separator line
                bReader.readLine();
            }

            bReader.close();

            System.out.println("Successfully loaded rescue reports.");

        } catch (IOException e) {
            System.out.println("Problem loading rescue reports: " + e.getMessage());
        }

        return rescueList;
    }

    
    // LOAD VOLUNTEER RECORDS

    public ArrayList<Volunteer> loadVolunteers() {

        ArrayList<Volunteer> volunteerList = new ArrayList<>();

        try {
            BufferedReader bReader = new BufferedReader(
                    new FileReader(VOLUNTEER_FILE));

            String line;

            while ((line = bReader.readLine()) != null) {

                if (line.trim().isEmpty() || line.startsWith("---")) {
                    continue;
                }

                String volunteerID = getFieldValue(line, "Volunteer ID: ");
                String firstName = getFieldValue(bReader.readLine(), "First Name: ");
                String lastName = getFieldValue(bReader.readLine(), "Last Name: ");
                String email = getFieldValue(bReader.readLine(), "Email: ");
                String phone = getFieldValue(bReader.readLine(), "Phone: ");
                String address = getFieldValue(bReader.readLine(), "Address: ");
                String interest = getFieldValue(bReader.readLine(), "Interest: ");
                String availability = getFieldValue(bReader.readLine(), "Availability: ");
                String duration = getFieldValue(bReader.readLine(), "Duration: ");

                Volunteer volunteer = new Volunteer(
                        volunteerID,
                        firstName,
                        lastName,
                        email,
                        phone,
                        address,
                        interest,
                        availability,
                        duration
                );

                volunteerList.add(volunteer);

                // Skip the separator line
                bReader.readLine();
            }

            bReader.close();

            System.out.println("Successfully loaded volunteer records.");

        } catch (IOException e) {
            System.out.println("Problem loading volunteer records: " + e.getMessage());
        }

        return volunteerList;
    }
}

