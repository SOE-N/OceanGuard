package pollution;

import java.util.ArrayList;

/**
 * Methods that the pollution manager provides.
 * Follows the same simple structure as marinewildlife.MethodsInterface.
 */
public interface PollutionInterface {

    // ADD METHODS
    void addIncident(PollutionIncident incident);
    void addCleanup(CleanupEvent cleanup);

    // DISPLAY METHODS
    ArrayList<PollutionIncident> getIncidents();

    // SEARCH METHODS
    PollutionIncident findById(String id);
    ArrayList<PollutionIncident> searchByLocation(String location);

    // DELETE METHODS
    void deleteIncident(String id);
}

