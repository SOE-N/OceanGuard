/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package marinewildlife;

/**
 *
 * @author Soe
 */
import java.io.*;
import java.awt.*;
import javax.swing.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Locale;
import java.util.ArrayList;

public class MonitoringForm extends javax.swing.JFrame {
    private int monitoringCounter = 1;  // Counter used to generate unique MonitoringClass Record IDs
    private ArrayList<MonitoringClass> monitoringList = new ArrayList<>(); // ArrayList used to store all MonitoringClass objects
    private final String FILE_NAME = "monitoring.dat"; // File name used to save and load monitoring records in binary format
    private final String TEXT_FILE = "monitoring.txt"; // File name used to save monitoring records in text format
    
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(MonitoringForm.class.getName());

    /**
     * Creates new form MonitoringForm
     */
    public MonitoringForm() {
        initComponents();
        
        BehaviorCB.setSelectedIndex(0); // Set the Behaviour combo box to its default selection
        
        // Add placeholder text to the input fields
        addPlaceholder(speciesTF, "Enter species name");
        addPlaceholder(numberSeenTF, "Enter number seen");
        addPlaceholder(locationTF, "Enter location");
        addPlaceholder(dateTF, "DD/MM/YYYY");
        addPlaceholder(DescriptionTF, "Enter description");
        addPlaceholder(SearchTF, "Enter Monitoring Record ID");
        addPlaceholder(DeleteTF, "Enter Monitoring Record ID");
        
        // Load previously saved monitoring records from the DAT file
        loadMonitoringData();
       

    }
   
    
    // Placeholder method 
    private void addPlaceholder(javax.swing.JTextField field, String placeholder) {

        field.setText(placeholder); // Set the placeholder text in the text field
        field.setForeground(Color.GRAY);
        
        // Add a FocusListener to detect when the user enters or leaves the text field
        field.addFocusListener(new java.awt.event.FocusAdapter() {

            @Override
            public void focusGained(java.awt.event.FocusEvent evt) {
                // Remove the placeholder when the user clicks on the text field
                if (field.getText().equals(placeholder)) {
                    field.setText("");
                    field.setForeground(Color.BLACK);
                }
            }

            @Override
            public void focusLost(java.awt.event.FocusEvent evt) {
                // Restore the placeholder if the text field is left empty
                if (field.getText().isEmpty()) {
                    field.setText(placeholder);
                    field.setForeground(Color.GRAY);
                }
            }
        });
    }
    
    // Method to save monitoring records into a DAT file
    private void saveMonitoringData() {
            // Create an ObjectOutputStream to write Java objects into the file
            // FileOutputStream opens the file specified by FILE_NAME
            // Try-with-resources automatically closes the stream after use
            try (java.io.ObjectOutputStream output =new java.io.ObjectOutputStream(new java.io.FileOutputStream(FILE_NAME))) {
                // Write the monitoring ArrayList into the DAT file
                output.writeObject(monitoringList);
            

            } catch (java.io.IOException e) {
                JOptionPane.showMessageDialog(this,
                        "Error saving records: " + e.getMessage());
            }
        }
    
    // Method to save monitoring records into a TXT file
    private void saveMonitoringText() {
        // Create a PrintWriter to write text into the file
        // TEXT_FILE specifies the name of the file
        // Try-with-resources automatically closes the writer after use
        try (PrintWriter writer = new PrintWriter(TEXT_FILE)) {
            // Loop through each MonitoringClass object in the ArrayList
            for (MonitoringClass monitoring : monitoringList) {
                // Write details into the TXT file
                writer.println(monitoring.getDetails());
                writer.println("Number Seen: " + monitoring.getNumberSeen());
                writer.println("Behaviour: " + monitoring.getBehaviour());
                writer.println("Description: " + monitoring.getDescription());
                writer.println("-----------------------------");
            }

        } catch (IOException e) { // used to catch and handle errors that may happen while working with files
            JOptionPane.showMessageDialog(this,
                    "Error saving TXT file: " + e.getMessage());
        }
    }
    
    // Method to load previously saved monitoring records from the DAT file
    private void loadMonitoringData() {
        // Create a File object using the file name
        java.io.File file = new java.io.File(FILE_NAME);

        // Check whether the DAT file exists
        if (!file.exists()) {
            return;
        }

        try (java.io.ObjectInputStream input =
                new java.io.ObjectInputStream(
                        new java.io.FileInputStream(FILE_NAME))) {

            // Restore the saved MonitoringClass ArrayList
            monitoringList = (ArrayList<MonitoringClass>) input.readObject();

            // Find the next available MonitoringClass Record ID
            updateMonitoringCounter();

            // Keep the text area empty when the form opens
            MonitoringTA.setText("");

        } catch (java.io.IOException | ClassNotFoundException e) {

            JOptionPane.showMessageDialog(this,
                    "Error loading records: " + e.getMessage());
        }
    }
    
    // Method to check whether a MonitoringClass Record ID already exists
    private boolean isDuplicateID(String recordID) {

        for (MonitoringClass monitoring : monitoringList) {
            // Compare the existing Record ID with the given ID
            // Ignore uppercase and lowercase differences
            if (monitoring.getRecordID().equalsIgnoreCase(recordID)) {
                return true;
            }
        }

        return false;
    }
    
    // Method used to find the lowest available MonitoringClass Record ID
    private void updateMonitoringCounter() {

        monitoringCounter = 1; // Reset the counter to start checking from 1
        
        // Keep increasing the counter while the generated ID already exists
        while (isDuplicateID(String.format("MR%03d", monitoringCounter))) {
            monitoringCounter++;
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panel = new javax.swing.JPanel();
        wildlifeLB = new javax.swing.JLabel();
        speciesLB = new javax.swing.JLabel();
        speciesTF = new javax.swing.JTextField();
        locationLB = new javax.swing.JLabel();
        dateLB = new javax.swing.JLabel();
        locationTF = new javax.swing.JTextField();
        dateTF = new javax.swing.JTextField();
        numberSeenLB = new javax.swing.JLabel();
        behaviorLB = new javax.swing.JLabel();
        numberSeenTF = new javax.swing.JTextField();
        monitoringBL = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        MonitoringTA = new javax.swing.JTextArea();
        submitBtn = new javax.swing.JButton();
        clearBtn = new javax.swing.JButton();
        backBtn = new javax.swing.JButton();
        exitBtn = new javax.swing.JButton();
        BehaviorCB = new javax.swing.JComboBox<>();
        DescriptionLB = new javax.swing.JLabel();
        DescriptionTF = new javax.swing.JTextField();
        SearchTF = new javax.swing.JTextField();
        SearchBtn = new javax.swing.JButton();
        SearchLB = new javax.swing.JLabel();
        DeleteBtn = new javax.swing.JButton();
        DeleteBL = new javax.swing.JLabel();
        DeleteTF = new javax.swing.JTextField();
        DisplayBtn = new javax.swing.JButton();
        BGImage = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        panel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        wildlifeLB.setFont(new java.awt.Font("Times New Roman", 0, 36)); // NOI18N
        wildlifeLB.setForeground(new java.awt.Color(255, 255, 255));
        wildlifeLB.setText("Wildlife Monitoring Record");
        panel.add(wildlifeLB, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 20, 410, 43));

        speciesLB.setFont(new java.awt.Font("Helvetica Neue", 3, 13)); // NOI18N
        speciesLB.setForeground(new java.awt.Color(255, 255, 255));
        speciesLB.setText("Species");
        panel.add(speciesLB, new org.netbeans.lib.awtextra.AbsoluteConstraints(45, 88, 118, -1));

        speciesTF.addActionListener(this::speciesTFActionPerformed);
        panel.add(speciesTF, new org.netbeans.lib.awtextra.AbsoluteConstraints(45, 117, 346, 40));

        locationLB.setFont(new java.awt.Font("Helvetica Neue", 3, 13)); // NOI18N
        locationLB.setForeground(new java.awt.Color(255, 255, 255));
        locationLB.setText("Location");
        panel.add(locationLB, new org.netbeans.lib.awtextra.AbsoluteConstraints(45, 192, -1, -1));

        dateLB.setFont(new java.awt.Font("Helvetica Neue", 3, 13)); // NOI18N
        dateLB.setForeground(new java.awt.Color(255, 255, 255));
        dateLB.setText("Date");
        panel.add(dateLB, new org.netbeans.lib.awtextra.AbsoluteConstraints(478, 192, -1, -1));

        locationTF.addActionListener(this::locationTFActionPerformed);
        panel.add(locationTF, new org.netbeans.lib.awtextra.AbsoluteConstraints(45, 221, 346, 42));

        dateTF.addActionListener(this::dateTFActionPerformed);
        panel.add(dateTF, new org.netbeans.lib.awtextra.AbsoluteConstraints(478, 221, 341, 42));

        numberSeenLB.setFont(new java.awt.Font("Helvetica Neue", 3, 13)); // NOI18N
        numberSeenLB.setForeground(new java.awt.Color(255, 255, 255));
        numberSeenLB.setText("Number seen");
        panel.add(numberSeenLB, new org.netbeans.lib.awtextra.AbsoluteConstraints(478, 88, -1, -1));

        behaviorLB.setFont(new java.awt.Font("Helvetica Neue", 3, 13)); // NOI18N
        behaviorLB.setForeground(new java.awt.Color(255, 255, 255));
        behaviorLB.setText("Behavior ");
        panel.add(behaviorLB, new org.netbeans.lib.awtextra.AbsoluteConstraints(45, 281, -1, -1));
        panel.add(numberSeenTF, new org.netbeans.lib.awtextra.AbsoluteConstraints(478, 117, 341, 40));

        monitoringBL.setFont(new java.awt.Font("Helvetica Neue", 3, 13)); // NOI18N
        monitoringBL.setForeground(new java.awt.Color(255, 255, 255));
        monitoringBL.setText("Monitoring Records");
        panel.add(monitoringBL, new org.netbeans.lib.awtextra.AbsoluteConstraints(45, 375, -1, -1));

        MonitoringTA.setColumns(20);
        MonitoringTA.setRows(5);
        jScrollPane1.setViewportView(MonitoringTA);

        panel.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(47, 398, 780, 90));

        submitBtn.setText("Submit");
        submitBtn.addActionListener(this::submitBtnActionPerformed);
        panel.add(submitBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(45, 525, -1, -1));

        clearBtn.setText("Clear");
        clearBtn.addActionListener(this::clearBtnActionPerformed);
        panel.add(clearBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(223, 525, -1, -1));

        backBtn.setText("Back");
        backBtn.addActionListener(this::backBtnActionPerformed);
        panel.add(backBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(585, 525, -1, -1));

        exitBtn.setText("Exit");
        exitBtn.addActionListener(this::exitBtnActionPerformed);
        panel.add(exitBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(755, 525, -1, -1));

        BehaviorCB.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-- Select Behaviour --", "Swimming", "Feeding", "Resting", "Migrating", "Breeding", "Injured ", "Other" }));
        BehaviorCB.addActionListener(this::BehaviorCBActionPerformed);
        panel.add(BehaviorCB, new org.netbeans.lib.awtextra.AbsoluteConstraints(45, 310, 346, 39));

        DescriptionLB.setFont(new java.awt.Font("Helvetica Neue", 3, 13)); // NOI18N
        DescriptionLB.setForeground(new java.awt.Color(255, 255, 255));
        DescriptionLB.setText("Description");
        panel.add(DescriptionLB, new org.netbeans.lib.awtextra.AbsoluteConstraints(478, 281, -1, -1));
        panel.add(DescriptionTF, new org.netbeans.lib.awtextra.AbsoluteConstraints(478, 310, 341, 39));
        panel.add(SearchTF, new org.netbeans.lib.awtextra.AbsoluteConstraints(301, 560, 308, -1));

        SearchBtn.setText("Search");
        SearchBtn.addActionListener(this::SearchBtnActionPerformed);
        panel.add(SearchBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(627, 560, -1, -1));

        SearchLB.setFont(new java.awt.Font("Helvetica Neue", 3, 13)); // NOI18N
        SearchLB.setForeground(new java.awt.Color(255, 255, 255));
        SearchLB.setText("Search Monitoring Record By ID :");
        panel.add(SearchLB, new org.netbeans.lib.awtextra.AbsoluteConstraints(87, 563, -1, -1));

        DeleteBtn.setText("Delete");
        DeleteBtn.addActionListener(this::DeleteBtnActionPerformed);
        panel.add(DeleteBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(627, 595, -1, -1));

        DeleteBL.setFont(new java.awt.Font("Helvetica Neue", 3, 13)); // NOI18N
        DeleteBL.setForeground(new java.awt.Color(255, 255, 255));
        DeleteBL.setText("Delete Monitoring Record By ID :");
        panel.add(DeleteBL, new org.netbeans.lib.awtextra.AbsoluteConstraints(87, 598, -1, -1));
        panel.add(DeleteTF, new org.netbeans.lib.awtextra.AbsoluteConstraints(301, 595, 308, -1));

        DisplayBtn.setText("Display All");
        DisplayBtn.addActionListener(this::DisplayBtnActionPerformed);
        panel.add(DisplayBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(383, 525, -1, -1));

        BGImage.setIcon(new javax.swing.ImageIcon(getClass().getResource("/marinewildlife/Monitoring .png"))); // NOI18N
        panel.add(BGImage, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 890, 650));

        getContentPane().add(panel, new org.netbeans.lib.awtextra.AbsoluteConstraints(-5, -7, 890, 660));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void speciesTFActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_speciesTFActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_speciesTFActionPerformed

    private void locationTFActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_locationTFActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_locationTFActionPerformed

    private void dateTFActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_dateTFActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_dateTFActionPerformed

    private void backBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_backBtnActionPerformed
        // TODO add your handling code here:
        WildlifeUI wildlife = new WildlifeUI();
        wildlife.setVisible(true);

        dispose();
    }//GEN-LAST:event_backBtnActionPerformed

    private void exitBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_exitBtnActionPerformed
        // TODO add your handling code here:
        // Display an exit confirmation dialog with Yes and No options
        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to exit OceanGuard?",
            "Exit Confirmation",
            JOptionPane.YES_NO_OPTION
        );
        
        // Check whether the user selects Yes
        if (confirm == JOptionPane.YES_OPTION) {
            System.exit(0); // Exit the entire application
        }
    }//GEN-LAST:event_exitBtnActionPerformed

    private void submitBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_submitBtnActionPerformed
        // TODO add your handling code here:
        
        try {
        
        // Generate the lowest available Rescue Report ID
        updateMonitoringCounter();
        String recordID = String.format("MR%03d", monitoringCounter);
        
        // Get user inputs
        String species = speciesTF.getText().trim();
        String location = locationTF.getText().trim();
        String date = dateTF.getText().trim();
        String numberSeenText = numberSeenTF.getText().trim();
        String behaviour = BehaviorCB.getSelectedItem().toString(); // Get selected behaviour from ComboBox
        String description = DescriptionTF.getText().trim();
        
        // Validate empty fields
        if (species.isEmpty() || species.equals("Enter species name")
        || location.isEmpty() || location.equals("Enter location")
        || numberSeenText.isEmpty() || numberSeenText.equals("Enter number seen")
        || date.isEmpty() || date.equals("DD/MM/YYYY")
        || description.isEmpty() || description.equals("Enter description")) {

            JOptionPane.showMessageDialog(this, "Please fill in all fields.");
            return;
        }
        
        int numberSeen = Integer.parseInt(numberSeenText); // Convert String to int
        
        // Validate date format (DD/MM/YYYY)
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(
                "dd/MM/uuuu", Locale.UK)
                .withResolverStyle(ResolverStyle.STRICT);

        try { // Try to convert the entered date into a LocalDate object
            LocalDate parsedDate = LocalDate.parse(date, formatter);
        } catch (DateTimeParseException e) { // Catch an error if the entered date cannot be parsed into a valid date
            JOptionPane.showMessageDialog(this,
                    "Invalid date! Please use DD/MM/YYYY (e.g. 27/11/2026).");
            return;
        }
       
        // Reject negative numbers
        if (numberSeen < 0) {
            JOptionPane.showMessageDialog(this,
                    "Number seen cannot be negative.");
            return;
        }
        
        // Validate behaviour
        if (BehaviorCB.getSelectedIndex() == 0) {
            JOptionPane.showMessageDialog(this,
                    "Please select a behaviour.");
            return;
        }
       
        MonitoringClass monitoring = new MonitoringClass();   // Create MonitoringClass object

        // Use setters to store information
        monitoring.setRecordID(recordID);
        monitoring.setSpecies(species);
        monitoring.setLocation(location);
        monitoring.setDate(date);
        monitoring.setNumberSeen(numberSeen);
        monitoring.setBehaviour(behaviour);
        monitoring.setDescription(description);
        
        monitoringList.add(monitoring); // Add object to ArrayList
        
        monitoringCounter++; // Increment counter for the next record
        
        saveMonitoringData();
        saveMonitoringText();
        
        JOptionPane.showMessageDialog(this,
        "Monitoring record submitted successfully!\nRecord ID: " + recordID);

        // Use getters to display information
        MonitoringTA.append(monitoring.getDetails()
        + "\nNumber Seen: " + monitoring.getNumberSeen()
        + "\nBehaviour: " + monitoring.getBehaviour()
        + "\nDescription: " + monitoring.getDescription()
        + "\n-----------------------------\n");

    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this,
                "Please enter a valid number for Number Seen.");
    }
    }//GEN-LAST:event_submitBtnActionPerformed

    private void clearBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clearBtnActionPerformed
        // TODO add your handling code here:
        // Clear all volunteer monitoring input fields
        speciesTF.setText("");
        locationTF.setText("");
        dateTF.setText("");
        numberSeenTF.setText("");
        DescriptionTF.setText("");
        BehaviorCB.setSelectedIndex(0); 
        
        MonitoringTA.setText(""); // Clear display
         
    }//GEN-LAST:event_clearBtnActionPerformed

    private void BehaviorCBActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BehaviorCBActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_BehaviorCBActionPerformed

    private void SearchBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SearchBtnActionPerformed
        // TODO add your handling code here:
        
        // Get the ID entered by the user and remove extra spaces
        String searchID = SearchTF.getText().trim();

        // Check whether the search field is empty or contains placeholder text
        if (searchID.isEmpty() || searchID.equals("Enter Monitoring Record ID"))  {
            JOptionPane.showMessageDialog(this,
                    "Please enter a Record ID.");
            return; // Stop the method if the search field is empty
        }
        
        // Clear the previous search result from the text area
        MonitoringTA.setText("");

        // Loop through the MonitoringClass ArrayList to find the requested record
        for (MonitoringClass monitoring : monitoringList) {
            // Compare the stored Record ID with the ID entered by the user
            // Ignore uppercase and lowercase differences
            if (monitoring.getRecordID().equalsIgnoreCase(searchID)) {

                // Display the details of the matching monitoring record
                MonitoringTA.setText(
                        monitoring.getDetails()
                        + "\nNumber Seen: " + monitoring.getNumberSeen()
                        + "\nBehaviour: " + monitoring.getBehaviour()
                        + "\nDescription: " + monitoring.getDescription());

                return; // Stop searching once the matching record is found
            }
        }

        
        JOptionPane.showMessageDialog(this,
                "No monitoring record found with ID: " + searchID);

    }//GEN-LAST:event_SearchBtnActionPerformed

    private void DeleteBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DeleteBtnActionPerformed
        // TODO add your handling code here:
        // Get the MonitoringClass Record ID
        String deleteID = DeleteTF.getText().trim();

        if (deleteID.isEmpty() || deleteID.equals("Enter Monitoring Record ID")) {
            JOptionPane.showMessageDialog(this,
                    "Please enter a Monitoring ID.");
            return;
        }
        
        // Loop through the MonitoringClass ArrayList using an index i
        for (int i = 0; i < monitoringList.size(); i++) {
            
            // Check whether the current record ID matches the entered ID
            if (monitoringList.get(i).getRecordID().equalsIgnoreCase(deleteID)) {
                
                // Ask the user to confirm before deleting the record
                int confirm = JOptionPane.showConfirmDialog(this,
                        "Are you sure you want to delete this record?",
                        "Delete Confirmation",
                        JOptionPane.YES_NO_OPTION);

                if (confirm == JOptionPane.YES_OPTION) {

                    monitoringList.remove(i); // Remove the matching record from the ArrayList
                    updateMonitoringCounter(); // Update the counter to find the lowest available MonitoringClass ID

                    // Save the updated records into both DAT and TXT files
                    saveMonitoringData();
                    saveMonitoringText();

                    JOptionPane.showMessageDialog(this,
                            "Monitoring record deleted successfully!");

                    MonitoringTA.setText("");
                    // Display the remaining records
                    for (MonitoringClass monitoring : monitoringList) {
                        // Display each remaining monitoring record
                        MonitoringTA.append(monitoring.getDetails()
                                + "\nNumber Seen: " + monitoring.getNumberSeen()
                                + "\nBehaviour: " + monitoring.getBehaviour()
                                + "\nDescription: " + monitoring.getDescription()
                                + "\n-----------------------------\n");
                    }
                    return; // Stop the method after deleting the record
                }

                return; // Stop the method if the user cancels the deletion
            }
        }

        JOptionPane.showMessageDialog(this,
                "No monitoring record found with ID: " + deleteID);
        
    }//GEN-LAST:event_DeleteBtnActionPerformed

    private void DisplayBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DisplayBtnActionPerformed
        // TODO add your handling code here:
        MonitoringTA.setText("");

        // Display each monitoring record's details
        for (MonitoringClass monitoring : monitoringList) {

            MonitoringTA.append(monitoring.getDetails()
                + "\nNumber Seen: " + monitoring.getNumberSeen()
                + "\nBehaviour: " + monitoring.getBehaviour()
                + "\nDescription: " + monitoring.getDescription()
                + "\n-----------------------------\n");
        }

        if (monitoringList.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "No monitoring records available.");
        }
    }//GEN-LAST:event_DisplayBtnActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new MonitoringForm().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel BGImage;
    private javax.swing.JComboBox<String> BehaviorCB;
    private javax.swing.JLabel DeleteBL;
    private javax.swing.JButton DeleteBtn;
    private javax.swing.JTextField DeleteTF;
    private javax.swing.JLabel DescriptionLB;
    private javax.swing.JTextField DescriptionTF;
    private javax.swing.JButton DisplayBtn;
    private javax.swing.JTextArea MonitoringTA;
    private javax.swing.JButton SearchBtn;
    private javax.swing.JLabel SearchLB;
    private javax.swing.JTextField SearchTF;
    private javax.swing.JButton backBtn;
    private javax.swing.JLabel behaviorLB;
    private javax.swing.JButton clearBtn;
    private javax.swing.JLabel dateLB;
    private javax.swing.JTextField dateTF;
    private javax.swing.JButton exitBtn;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel locationLB;
    private javax.swing.JTextField locationTF;
    private javax.swing.JLabel monitoringBL;
    private javax.swing.JLabel numberSeenLB;
    private javax.swing.JTextField numberSeenTF;
    private javax.swing.JPanel panel;
    private javax.swing.JLabel speciesLB;
    private javax.swing.JTextField speciesTF;
    private javax.swing.JButton submitBtn;
    private javax.swing.JLabel wildlifeLB;
    // End of variables declaration//GEN-END:variables
}
