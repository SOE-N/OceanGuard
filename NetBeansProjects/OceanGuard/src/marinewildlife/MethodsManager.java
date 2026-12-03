/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package marinewildlife;

import java.util.ArrayList;

public class MethodsManager implements MethodsInterface  {

    // ArrayLists to store all objects
    private ArrayList<Monitoring> monitoringList;
    private ArrayList<RescueReport> rescueList;
    private ArrayList<Volunteer> volunteerList;

    // File handling object
    private IOManager io = new IOManager();

    // Constructor
    public MethodsManager() {

        // Load saved records from TXT files
        monitoringList = io.loadMonitoring();
        rescueList = io.loadRescueReports();
        volunteerList = io.loadVolunteers();
    }

    
    // ADD METHODS

    @Override
    public void addMonitoring(Monitoring monitoring) {
        monitoringList.add(monitoring);
        io.saveMonitoring(monitoringList);
    }

    @Override
    public void addRescueReport(RescueReport rescue) {
        rescueList.add(rescue);
        io.saveRescueReports(rescueList);
    }

    @Override
    public void addVolunteer(Volunteer volunteer) {
        volunteerList.add(volunteer);
        io.saveVolunteers(volunteerList);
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

            if (monitoringList.get(i).getRecordID().equalsIgnoreCase(recordID)) {

                monitoringList.remove(i);
                io.saveMonitoring(monitoringList);
                return true;
            }
        }

        return false;
    }

    @Override
    public boolean deleteRescueReport(String recordID) {

        for (int i = 0; i < rescueList.size(); i++) {

            if (rescueList.get(i).getRecordID().equalsIgnoreCase(recordID)) {

                rescueList.remove(i);
                io.saveRescueReports(rescueList);
                return true;
            }
        }

        return false;
    }

    @Override
    public boolean deleteVolunteer(String volunteerID) {

        for (int i = 0; i < volunteerList.size(); i++) {

            if (volunteerList.get(i).getVolunteerID().equalsIgnoreCase(volunteerID)) {

                volunteerList.remove(i);
                io.saveVolunteers(volunteerList);
                return true;
            }
        }

        return false;
    }

    
    // MONITORING ID CHECK

    public boolean isDuplicateMonitoringID(String recordID) {

        for (Monitoring monitoring : monitoringList) {

            if (monitoring.getRecordID().equalsIgnoreCase(recordID)) {
                return true;
            }
        }

        return false;
    }
    
    // RESCUE REPORT ID CHECK
    public boolean isDuplicateRescueReportID(String recordID) {

        for (RescueReport rescue : rescueList) {

            if (rescue.getRecordID().equalsIgnoreCase(recordID)) {
                return true;
            }
        }

        return false;
    }
    
    // VOLUNTEER ID CHECK
    public boolean isDuplicateVolunteerID(String volunteerID) {

        for (Volunteer volunteer : volunteerList) {

            if (volunteer.getVolunteerID().equalsIgnoreCase(volunteerID)) {
                return true;
            }
        }

        return false;
    }
}
