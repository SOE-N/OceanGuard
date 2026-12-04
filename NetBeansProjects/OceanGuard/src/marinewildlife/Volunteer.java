/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package marinewildlife;

/**
 *
 * @author Soe
 */

import java.io.Serializable;

public class Volunteer implements Serializable{

    // Attributes
    private String volunteerID;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String address;
    private String interest;
    private String availability;
    private String duration;
    
    private static final long serialVersionUID = 1L;

    public Volunteer() {
    }

    public Volunteer(String volunteerID, String firstName, String lastName, String email, String phone, String address, String interest, String availability, String duration) {
        this.volunteerID = volunteerID;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.interest = interest;
        this.availability = availability;
        this.duration = duration;
    }

    public void setVolunteerID(String volunteerID) {
        this.volunteerID = volunteerID;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setInterest(String interest) {
        this.interest = interest;
    }

    public void setAvailability(String availability) {
        this.availability = availability;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public String getVolunteerID() {
        return volunteerID;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public String getAddress() {
        return address;
    }

    public String getInterest() {
        return interest;
    }

    public String getAvailability() {
        return availability;
    }

    public String getDuration() {
        return duration;
    }

    
    public String getDetails() {
    return "Volunteer ID: " + volunteerID
            + "\nFirst Name: " + firstName
            + "\nLast Name: " + lastName
            + "\nEmail: " + email
            + "\nPhone: " + phone
            + "\nAddress: " + address
            + "\nInterest: " + interest
            + "\nAvailability: " + availability
            + "\nDuration: " + duration;
}

    
}




