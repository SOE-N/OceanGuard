package pollution;

import java.util.ArrayList;

/**
 * Keeps the list of incidents and the list of cleanups.
 * The forms call these methods to add, search, delete, save and load.
 *
 * @author Sehej Muruvel
 */
public class PollutionManager implements PollutionInterface{

    private final PollutionIOManager io = new PollutionIOManager();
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
    
// DELETE METHODS. Removing an incident also removes its linked cleanups.
    @Override
    public void deleteIncident(String id) {
        PollutionIncident found = findById(id);
        if (found != null) {
            incidents.remove(found);
        }

        for (int i = cleanups.size() - 1; i >= 0; i--) {
            if (cleanups.get(i).getIncidentId().equals(id)) {
                cleanups.remove(i);
            }
        }

        io.saveIncidents(incidents);
        io.saveCleanups(cleanups);
    }

    // Generate the first unused incident ID.
    public String generateIncidentId() {
        int number = 1;
        while (findById("INC-" + number) != null) {
            number++;
        }
        return "INC-" + number;
    }

    public String generateCleanupId() {
        return "CLN-" + (cleanups.size() + 1);
    }

    // Save and reload records through the IO manager.
    public void saveToFile() {
        io.saveIncidents(incidents);
        io.saveCleanups(cleanups);
    }

    public void loadFromFile() {
        incidents = io.loadIncidents();
        cleanups = io.loadCleanups();
    }
}
