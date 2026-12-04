/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fishing;

/**
 *
 * @author jubal_zfmw2w2
 */
public abstract class FishingActivity implements Regulated {

    private String species;
    private double quantity;
    private String location;
    private String date;
    private double catchLimit;

    public FishingActivity(String species, double quantity,
            String location, String date, double catchLimit) {

        this.species = species;
        this.quantity = quantity;
        this.location = location;
        this.date = date;
        this.catchLimit = catchLimit;
    }

    public String getSpecies() {
        return species;
    }

    public double getQuantity() {
        return quantity;
    }

    public String getLocation() {
        return location;
    }

    public String getDate() {
        return date;
    }

    public double getCatchLimit() {
        return catchLimit;
    }

    @Override
    public boolean isWithinLimit() {
        return quantity <= catchLimit;
    }

    public abstract String getDetails();
}
