package pollution;
import java.io.Serializable;

/**
 * One cleanup. It is linked to an incident by the incidentId.
 *
 * @author Sehej Muruvel
 */
public class CleanupEvent implements Serializable{    

    // Attributes for the cleanup event
    private String eventId;
    private String incidentId;
    private String date;
    private String teamName;
    private double wasteCollectedKg;

    //Constructor initializes a new CleanupEvent with all required details
    public CleanupEvent(String eventId, String incidentId, String date,
            String teamName, double wasteCollectedKg) {
        this.eventId = eventId;
        this.incidentId = incidentId;
        this.date = date;
        this.teamName = teamName;
        this.wasteCollectedKg = wasteCollectedKg;
    }

    //getter methods
    public String getEventId() { return eventId; }
    public String getIncidentId() { return incidentId; }
    public String getDate() { return date; }
    public String getTeamName() { return teamName; }
    public double getWasteCollectedKg() { return wasteCollectedKg; }

    // Formats the cleanup fields for the text file.
    public String toFileString() {
        return eventId + "|" + incidentId + "|" + date + "|"
                + teamName + "|" + wasteCollectedKg;
    }
}
