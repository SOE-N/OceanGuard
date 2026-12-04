/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fishing;

/**
 *
 * @author jubal_zfmw2w2
 */
public class FishingBoat {

    private String boatId;
    private String boatName;
    private String ownerName;

    public FishingBoat(String boatId, String boatName, String ownerName) {
        this.boatId = boatId;
        this.boatName = boatName;
        this.ownerName = ownerName;
    }

    public String getBoatId() {
        return boatId;
    }

    public String getBoatName() {
        return boatName;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getDetails() {
        return "Boat ID: " + boatId
                + "\nBoat Name: " + boatName
                + "\nOwner Name: " + ownerName;
    }
}
