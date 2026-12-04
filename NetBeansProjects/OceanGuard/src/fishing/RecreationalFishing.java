/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fishing;

/**
 *
 * @author jubal_zfmw2w2
 */
public class RecreationalFishing extends FishingActivity {

    public RecreationalFishing(String species, double quantity,
            String location, String date, double catchLimit) {

        super(species, quantity, location, date, catchLimit);
    }

    @Override
    public String getDetails() {
        return "Recreational Fishing"
                + "\nSpecies: " + getSpecies()
                + "\nQuantity: " + getQuantity() + " kg"
                + "\nLocation: " + getLocation()
                + "\nDate: " + getDate()
                + "\nCatch Limit: " + getCatchLimit() + " kg";
    }
}
