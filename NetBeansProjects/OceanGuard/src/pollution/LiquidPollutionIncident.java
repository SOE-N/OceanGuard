package pollution;

/**
 * Oil Spill and Chemical Runoff. Adds the volume in litres.
 *
 * @author Sehej Muruvel
 */
public class LiquidPollutionIncident extends PollutionIncident {
    // Volume of the liquid spill in litres
    private double volumeLitres;

    // Constructor, it passes common fields to the parent class and sets the volume
    public LiquidPollutionIncident(String incidentId, String location, String date,
            String type, String severity, String description, double volumeLitres) {
        super(incidentId, location, date, type, severity, description);
        this.volumeLitres = volumeLitres;
    }

    // Getter for volume in litres
    public double getVolumeLitres() {
        return volumeLitres;
    }
    //the parent method to include the spill volume alongside the description
    public String getDetails() {
        return volumeLitres + " L - " + getDescription();
    }

    public String toFileString() {
        return baseFileFields() + "|" + volumeLitres;
    }
}
