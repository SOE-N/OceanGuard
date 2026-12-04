package pollution;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

/**
 * Handles saving and loading pollution incidents and cleanup events.
 * Uses serialization: the whole ArrayList is written to a .dat file in one go
 * and read back the same way.
 *
 * @author Sehej Muruvel
 */
public class PollutionIOManager {

    private static final String INCIDENT_FILE = "pollution_incidents.dat";
    private static final String CLEANUP_FILE = "pollution_cleanups.dat";

    // ----- saving -----

    // writes the whole list of incidents into the .dat file
    public void saveIncidents(ArrayList<PollutionIncident> incidents) {
        try {
            ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(INCIDENT_FILE));
            out.writeObject(incidents);
            out.close();
        } catch (IOException e) {
            System.out.println("Could not save pollution incidents: " + e.getMessage());
        }
    }

    // writes the whole list of cleanups into the .dat file
    public void saveCleanups(ArrayList<CleanupEvent> cleanups) {
        try {
            ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(CLEANUP_FILE));
            out.writeObject(cleanups);
            out.close();
        } catch (IOException e) {
            System.out.println("Could not save pollution cleanups: " + e.getMessage());
        }
    }

    // ----- loading -----

    // reads the incidents back (an empty list if there is no file yet)
    @SuppressWarnings("unchecked")
    public ArrayList<PollutionIncident> loadIncidents() {
        ArrayList<PollutionIncident> incidents = new ArrayList<>();
        File file = new File(INCIDENT_FILE);
        if (file.exists()) {
            try {
                ObjectInputStream in = new ObjectInputStream(new FileInputStream(file));
                incidents = (ArrayList<PollutionIncident>) in.readObject();   // comes back as an Object, so we cast it
                in.close();
            } catch (IOException | ClassNotFoundException e) {
                System.out.println("Could not load pollution incidents: " + e.getMessage());
            }
        }
        return incidents;
    }

    // reads the cleanups back (an empty list if there is no file yet)
    @SuppressWarnings("unchecked")
    public ArrayList<CleanupEvent> loadCleanups() {
        ArrayList<CleanupEvent> cleanups = new ArrayList<>();
        File file = new File(CLEANUP_FILE);
        if (file.exists()) {
            try {
                ObjectInputStream in = new ObjectInputStream(new FileInputStream(file));
                cleanups = (ArrayList<CleanupEvent>) in.readObject();
                in.close();
            } catch (IOException | ClassNotFoundException e) {
                System.out.println("Could not load pollution cleanups: " + e.getMessage());
            }
        }
        return cleanups;
    }
}
