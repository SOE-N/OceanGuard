package pollution;

/**
 * Plastic Waste and Other Debris. Adds the weight in kg.
 *
 * @author Sehej Muruvel
 */
public class SolidWasteIncident extends PollutionIncident {

    private double wasteKg;

    public SolidWasteIncident(String incidentId, String location, String date,
            String type, String severity, String description, double wasteKg) {
        super(incidentId, location, date, type, severity, description);
        this.wasteKg = wasteKg;
    }

    public double getWasteKg() { return wasteKg; }

    public String getDetails() {
        return wasteKg + " kg - " + getDescription();
    }

    // Formats the incident fields for the text file.
    public String toFileString() {
        return baseFileFields() + "|" + wasteKg;
    }
    
}
