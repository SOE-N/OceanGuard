package pollution;

/**
 * Oil Spill and Chemical Runoff. Adds the volume in litres.
 *
 * @author Sehej Muruvel
 */
public class LiquidPollutionIncident extends PollutionIncident {
    // Volume of the liquid spill in litres
    private double volumeLitres;

    public LiquidPollutionIncident(String incidentId, String location, String date,
            String type, String severity, String description, double volumeLitres) {
        super(incidentId, location, date, type, severity, description);
        this.volumeLitres = volumeLitres;
    }

    public double getVolumeLitres() { return volumeLitres; }

    public String getDetails() {
        return volumeLitres + " L - " + getDescription();
    }

    public String toFileString() {
        return baseFileFields() + "|" + volumeLitres;
    }
}
