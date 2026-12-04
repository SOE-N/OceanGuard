package pollution;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Keeps the list of incidents and the list of cleanups.
 * The forms call these methods to add, search, delete, save and load.
 *
 * @author Sehej Muruvel
 */
public class PollutionManager implements PollutionInterface{

    // all the forms use this one manager so they share the same data
    public static PollutionManager shared = new PollutionManager();

    private ArrayList<PollutionIncident> incidents;
    private ArrayList<CleanupEvent> cleanups;
    
   // Load saved records when the manager is created.
    public PollutionManager() {
        incidents = io.loadIncidents();
        cleanups = io.loadCleanups();
    }

    // ----- small helpers the forms use -----
    // oil and chemicals are liquids (litres), plastic and debris are solids (kg)
    public static boolean isLiquid(String type) {
        return type.equals("Oil Spill") || type.equals("Chemical Runoff");
    }

    // checks the date is written like 2026-11-29
    public static boolean isValidDate(String date) {
        try {
            java.time.LocalDate.parse(date);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    // takes out | and new lines because the save file uses | to split the fields
    public static String clean(String text) {
        return text.trim().replace("|", "/").replace("\n", " ");
    }

    // ----- add -----

       @Override
    public void addIncident(PollutionIncident incident) {
        incidents.add(incident);
        io.saveIncidents(incidents);
    }

    @Override
    public void addCleanup(CleanupEvent cleanup) {
        cleanups.add(cleanup);
        io.saveCleanups(cleanups);
    }

// --display--
    @Override
    public ArrayList<PollutionIncident> getIncidents() {
        return incidents;
    }

    // --search--
    @Override
    public PollutionIncident findById(String id) {
        for (PollutionIncident incident : incidents) {
            if (incident.getIncidentId().equalsIgnoreCase(id)) {
                return incident;
            }
        }
        return null;
    }

    @Override
    public ArrayList<PollutionIncident> searchByLocation(String location) {
        ArrayList<PollutionIncident> results = new ArrayList<>();
        for (PollutionIncident incident : incidents) {
            if (incident.getLocation().toLowerCase().contains(location.toLowerCase())) {
                results.add(incident);
            }
        }
        return results;
    }

    // Add up the kg collected from every cleanup linked to one incident.
    public double getTotalWasteFor(String incidentId) {
        double total = 0;
        for (CleanupEvent cleanup : cleanups) {
            if (cleanup.getIncidentId().equals(incidentId)) {
                total += cleanup.getWasteCollectedKg();
            }
        }
        return total;
    }
    
    // ----- delete (also deletes that incident's cleanups) -----

    public void deleteIncident(String id) {
        PollutionIncident found = findById(id);
        if (found != null) {
            incidents.remove(found);
        }
        // going backwards so removing doesn't skip anything
        for (int i = cleanups.size() - 1; i >= 0; i--) {
            if (cleanups.get(i).getIncidentId().equals(id)) {
                cleanups.remove(i);
            }
        }
    }

    // ----- ids -----

    // INC-1, INC-2, ... uses the first number that isn't taken
    public String generateIncidentId() {
        int n = 1;
        while (findById("INC-" + n) != null) {
            n++;
        }
        return "INC-" + n;
    }

    public String generateCleanupId() {
        return "CLN-" + (cleanups.size() + 1);
    }

    // ----- save to file -----

    public void saveToFile() {
        try {
            PrintWriter out = new PrintWriter(new File("pollution_incidents.txt"));
            for (PollutionIncident i : incidents) {
                out.println(i.toFileString());
            }
            out.close();

            PrintWriter out2 = new PrintWriter(new File("pollution_cleanups.txt"));
            for (CleanupEvent c : cleanups) {
                out2.println(c.toFileString());
            }
            out2.close();
        } catch (FileNotFoundException e) {
            System.out.println("Could not save: " + e.getMessage());
        }   
    }

    // ----- load from file -----

    public void loadFromFile() {
        try {
            Scanner in = new Scanner(new File("pollution_incidents.txt"));
            while (in.hasNextLine()) {
                // id | type | location | date | status | severity | description | amount
                String[] p = in.nextLine().split("\\|");
                double amount = Double.parseDouble(p[7]);
                PollutionIncident inc;
                if (isLiquid(p[1])) {
                    inc = new LiquidPollutionIncident(p[0], p[2], p[3], p[1], p[5], p[6], amount);
                } else {
                    inc = new SolidWasteIncident(p[0], p[2], p[3], p[1], p[5], p[6], amount);
                }
                inc.updateStatus(p[4]);
                incidents.add(inc);
            }
            in.close();

            Scanner in2 = new Scanner(new File("pollution_cleanups.txt"));
            while (in2.hasNextLine()) {
                // id | incidentId | date | team | kg
                String[] p = in2.nextLine().split("\\|");
                cleanups.add(new CleanupEvent(p[0], p[1], p[2], p[3], Double.parseDouble(p[4])));
            }
            in2.close();
        } catch (FileNotFoundException e) {
            // no file yet (first time running), so the lists just start empty
        } catch (RuntimeException e) {
            System.out.println("Problem reading the pollution files. Delete the two pollution .txt files and try again.");
        }
    }
}
