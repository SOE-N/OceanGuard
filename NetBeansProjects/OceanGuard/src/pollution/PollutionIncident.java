package pollution;
import java.io.Serializable;
/**
 * Parent class for the pollution incidents.
 * LiquidPollutionIncident and SolidWasteIncident extend this class.
 *
 * @author Sehej Muruvel
 */
  public abstract class PollutionIncident implements Trackable, Serializable {

    private String incidentId;
    private String location;
    private String date;
    private String type;
    private String severity;
    private String description;
    private String status;

    public PollutionIncident(String incidentId, String location, String date,
            String type, String severity, String description) {
        this.incidentId = incidentId;
        this.location = location;
        this.date = date;
        this.type = type;
        this.severity = severity;
        this.description = description;
        this.status = "Reported";   // new incidents always start as Reported
    }

    // the child classes each write their own version of these two
    public abstract String getDetails();
    public abstract String toFileString();

    // from the Trackable interface
    public void updateStatus(String s) {
        status = s;
    }

    public String getIncidentId() { return incidentId; }
    public String getLocation() { return location; }
    public String getDate() { return date; }
    public String getType() { return type; }
    public String getSeverity() { return severity; }
    public String getDescription() { return description; }
    public String getStatus() { return status; }

    // the start of the line in the save file, same for every incident
    protected String baseFileFields() {
        return incidentId + "|" + type + "|" + location + "|" + date + "|"
                + status + "|" + severity + "|" + description;
    }
}
