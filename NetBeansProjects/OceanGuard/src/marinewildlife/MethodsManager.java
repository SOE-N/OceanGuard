/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package marinewildlife;

import java.util.ArrayList;

public class MethodsManager implements MethodsInterface  {

    private ArrayList<Monitoring> monitoringList;
    private ArrayList<RescueReport> rescueList;
    private ArrayList<Volunteer> volunteerList;

    private IOManager io = new IOManager();

    // Constructor: load DAT files first, TXT files if DAT files don't exist
    public MethodsManager() {

        monitoringList = io.deserializeMonitoring();

        if (monitoringList == null) {
            
            io.serializeMonitoring(monitoringList);
        }

        rescueList = io.deserializeRescueReports();

        if (rescueList == null) {
            
            io.serializeRescueReports(rescueList);
        }

        volunteerList = io.deserializeVolunteers();

        if (volunteerList == null) {
            
            io.serializeVolunteers(volunteerList);
        }
    }

    // ADD METHODS

    @Override
    public void addMonitoring(Monitoring monitoring) {
        monitoringList.add(monitoring);

        
        io.serializeMonitoring(monitoringList);
    }

    @Override
    public void addRescueReport(RescueReport rescue) {
        rescueList.add(rescue);

        
        io.serializeRescueReports(rescueList);
    }

    @Override
    public void addVolunteer(Volunteer volunteer) {
        volunteerList.add(volunteer);

        
        io.serializeVolunteers(volunteerList);
    }

    // DISPLAY METHODS

    @Override
    public ArrayList<Monitoring> displayMonitoring() {
        return monitoringList;
    }

    @Override
    public ArrayList<RescueReport> displayRescueReports() {
        return rescueList;
    }

    @Override
    public ArrayList<Volunteer> displayVolunteers() {
        return volunteerList;
    }

    // SEARCH METHODS

    @Override
    public Monitoring searchMonitoring(String recordID) {

        for (Monitoring monitoring : monitoringList) {
            if (monitoring.getRecordID().equalsIgnoreCase(recordID)) {
                return monitoring;
            }
        }

        return null;
    }

    @Override
    public RescueReport searchRescueReport(String recordID) {

        for (RescueReport rescue : rescueList) {
            if (rescue.getRecordID().equalsIgnoreCase(recordID)) {
                return rescue;
            }
        }

        return null;
    }

    @Override
    public Volunteer searchVolunteer(String volunteerID) {

        for (Volunteer volunteer : volunteerList) {
            if (volunteer.getVolunteerID().equalsIgnoreCase(volunteerID)) {
                return volunteer;
            }
        }

        return null;
    }

    // DELETE METHODS

    @Override
    public boolean deleteMonitoring(String recordID) {

        for (int i = 0; i < monitoringList.size(); i++) {

            if (monitoringList.get(i).getRecordID()
                    .equalsIgnoreCase(recordID)) {

                monitoringList.remove(i);

                
                io.serializeMonitoring(monitoringList);

                return true;
            }
        }

        return false;
    }

    @Override
    public boolean deleteRescueReport(String recordID) {

        for (int i = 0; i < rescueList.size(); i++) {

            if (rescueList.get(i).getRecordID()
                    .equalsIgnoreCase(recordID)) {

                rescueList.remove(i);

              
                io.serializeRescueReports(rescueList);

                return true;
            }
        }

        return false;
    }

    @Override
    public boolean deleteVolunteer(String volunteerID) {

        for (int i = 0; i < volunteerList.size(); i++) {

            if (volunteerList.get(i).getVolunteerID()
                    .equalsIgnoreCase(volunteerID)) {

                volunteerList.remove(i);

             
                io.serializeVolunteers(volunteerList);

                return true;
            }
        }

        return false;
    }

    // DUPLICATE ID CHECKS

    public boolean isDuplicateMonitoringID(String recordID) {

        for (Monitoring monitoring : monitoringList) {
            if (monitoring.getRecordID().equalsIgnoreCase(recordID)) {
                return true;
            }
        }

        return false;
    }

    public boolean isDuplicateRescueReportID(String recordID) {

        for (RescueReport rescue : rescueList) {
            if (rescue.getRecordID().equalsIgnoreCase(recordID)) {
                return true;
            }
        }

        return false;
    }

    public boolean isDuplicateVolunteerID(String volunteerID) {

        for (Volunteer volunteer : volunteerList) {
            if (volunteer.getVolunteerID().equalsIgnoreCase(volunteerID)) {
                return true;
            }
        }

        return false;
    }
}
