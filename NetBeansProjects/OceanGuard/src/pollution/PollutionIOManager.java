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
  private static final String INCIDENT_FILE = "pollution_incidents.txt";
  private static final String CLEANUP_FILE = "pollution_cleanups.txt";

  // Save both lists to their text files.
    public void saveIncidents(ArrayList<PollutionIncident> incidents) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(INCIDENT_FILE))) {
            for (PollutionIncident incident : incidents) {
                writer.write(incident.toFileString());
                writer.newLine();
            }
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
  
}
