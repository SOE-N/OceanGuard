/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package marinewildlife;

import java.util.ArrayList;

/**
 *
 * @author Soe
 */
public interface MethodsInterface {
    // ADD METHODS
    void addMonitoring(Monitoring monitoring);
    void addRescueReport(RescueReport rescue);
    void addVolunteer(Volunteer volunteer);

    // DISPLAY METHODS
    ArrayList<Monitoring> displayMonitoring();
    ArrayList<RescueReport> displayRescueReports();
    ArrayList<Volunteer> displayVolunteers();

    // SEARCH METHODS
    Monitoring searchMonitoring(String recordID);
    RescueReport searchRescueReport(String recordID);
    Volunteer searchVolunteer(String volunteerID);

    // DELETE METHODS
    boolean deleteMonitoring(String recordID);
    boolean deleteRescueReport(String recordID);
    boolean deleteVolunteer(String volunteerID);
   
}
