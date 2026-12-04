package pollution;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

/**
 * Handles saving and loading pollution incidents and cleanup events.
 */
public class PollutionIOManager {

    private static final String INCIDENT_FILE = "pollution_incidents.dat";
    private static final String CLEANUP_FILE = "pollution_cleanups.dat";

  // Save both lists to their text files.
 // ----- saving -----

    // writing the whole list of incidents into the .dat file
    public void saveIncidents(ArrayList<PollutionIncident> incidents) {
        try {
            ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(INCIDENT_FILE));
            out.writeObject(incidents);
            out.close();
        } catch (IOException e) {
            System.out.println("Could not save pollution incidents: " + e.getMessage());
        }
    }
    public void saveCleanups(ArrayList<CleanupEvent> cleanups) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(CLEANUP_FILE))) {
            for (CleanupEvent cleanup : cleanups) {
                writer.write(cleanup.toFileString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Could not save pollution cleanups: " + e.getMessage());
        }
    }

   // Load incidents. Missing files are normal when the program is run for the first time.
    public ArrayList<PollutionIncident> loadIncidents() {
        ArrayList<PollutionIncident> incidents = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(INCIDENT_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] fields = line.split("\\|", -1);
                if (fields.length != 8) {
                    continue;
                }

                try {
                    double amount = Double.parseDouble(fields[7]);
                    PollutionIncident incident;

                    if (PollutionManager.isLiquid(fields[1])) {
                        incident = new LiquidPollutionIncident(fields[0], fields[2], fields[3],
                                fields[1], fields[5], fields[6], amount);
                    } else {
                        incident = new SolidWasteIncident(fields[0], fields[2], fields[3],
                                fields[1], fields[5], fields[6], amount);
                    }

                    incident.updateStatus(fields[4]);
                    incidents.add(incident);
                } catch (NumberFormatException e) {
                    System.out.println("Skipped an invalid pollution incident record.");
                }
            }
        } catch (IOException e) {
            // No file exists yet, so start with an empty list.
        }

        return incidents;
    }

    // Load cleanup events.
    public ArrayList<CleanupEvent> loadCleanups() {
        ArrayList<CleanupEvent> cleanups = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(CLEANUP_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] fields = line.split("\\|", -1);
                if (fields.length != 5) {
                    continue;
                }

                try {
                    cleanups.add(new CleanupEvent(fields[0], fields[1], fields[2],
                            fields[3], Double.parseDouble(fields[4])));
                } catch (NumberFormatException e) {
                    System.out.println("Skipped an invalid pollution cleanup record.");
                }
            }
        } catch (IOException e) {
            // No file exists yet, so start with an empty list.
        }

        return cleanups;
    }
  
}
