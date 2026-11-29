/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package marinewildlife;

import java.io.*;
import java.awt.*;
import javax.swing.*;
import java.util.ArrayList;

/**
 *
 * @author Soe
 */


public class VolunteerForm extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VolunteerForm.class.getName());

    /**
     * Creates new form VolunteerForm
     */
    
    
    private int volunteerCounter = 1; // Counter used to generate unique VolunteerClass IDs
    
    private ArrayList<VolunteerClass> volunteerList = new ArrayList<>(); // ArrayList to store all registered VolunteerClass objects
  
    private final String FILE_NAME = "volunteer.dat"; // File name used to save and load volunteer records in binary format

    private final String TEXT_FILE = "volunteer.txt"; // File name used to save volunteer records in text format
    
    public VolunteerForm() {
        initComponents();
        // Add placeholder text to the volunteer input fields
        addPlaceholder(FirstNameTF, "Enter first name");
        addPlaceholder(LastNameTF, "Enter last name");
        addPlaceholder(EmailTF, "Enter email address");
        addPlaceholder(PhoneTF, "Enter phone number");
        addPlaceholder(AddressTF, "Enter address");
        addPlaceholder(SearchTF, "Enter Volunteer ID");
        addPlaceholder(DeleteTF, "Enter Volunteer ID");
        
        // Make the text area read-only for displaying volunteer records
        VolunteerTA.setEditable(false);

        loadVolunteerData(); // Load previously saved volunteer records from the file
    }
    
    // Method to save volunteer records to a DAT file
    private void saveVolunteerData() {

        try (ObjectOutputStream oos =
                new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            // Write the volunteer ArrayList into the DAT file
            oos.writeObject(volunteerList);

        } catch (IOException e) {
            // Display an error message if saving fails
            JOptionPane.showMessageDialog(this,
                    "Error saving DAT file: " + e.getMessage());
        }
    }
    
    // Method to save volunteer records into a TXT file
    private void saveVolunteerText() {
        // Open the TXT file for writing
        // Try-with-resources automatically closes the writer after use
        try (PrintWriter writer =
                new PrintWriter(new FileWriter(TEXT_FILE))) {

            for (VolunteerClass volunteer : volunteerList) {
                // Write the volunteer details into the TXT file
                writer.println(volunteer.getDetails());
                writer.println("--------------------------------");
            }

        } catch (IOException e) { // used to catch and handle errors that may happen while working with files.

            JOptionPane.showMessageDialog(this,
                    "Error saving TXT file: " + e.getMessage());
        }
    }
    
    // Method to load previously saved volunteer records from the DAT file
    private void loadVolunteerData() {
        // Create a File object using the file name
        File file = new File(FILE_NAME);

        // Check whether the file exists
        if (!file.exists()) {
            return;
        }

        // Read saved volunteer records from the DAT file
        try (ObjectInputStream ois =
                new ObjectInputStream(new FileInputStream(FILE_NAME))) {

            // Restore the volunteer ArrayList
            volunteerList = (ArrayList<VolunteerClass>) ois.readObject();

            // Update the volunteer ID counter to avoid duplicate IDs
            updateVolunteerCounter();

            // Keep the text area empty when the form opens
            VolunteerTA.setText("");

        } catch (IOException | ClassNotFoundException e) {

            // Display an error message if loading fails
            JOptionPane.showMessageDialog(this,
                    "Error loading volunteer data: " + e.getMessage());
        }
    }
    
    // Method to add placeholder text to a text field
    private void addPlaceholder(JTextField field, String placeholder) {

        field.setText(placeholder); // Set the placeholder text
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
    
    // Method used to check whether a VolunteerClass ID already exists
    private boolean isDuplicateID(String volunteerID) {

        for (VolunteerClass volunteer : volunteerList) {
            // Compare the existing VolunteerClass ID with the given ID
            if (volunteer.getVolunteerID().equalsIgnoreCase(volunteerID)) {
                return true; // Return true if the ID already exists
            }
        }

        return false;
    }
    
    // Method used to find the lowest available VolunteerClass ID
    private void updateVolunteerCounter() {

        volunteerCounter = 1; // Reset the counter to start checking from 1
        
        // Keep increasing the counter while the generated ID already exists
        while (isDuplicateID(String.format("VR%03d", volunteerCounter))) {
            volunteerCounter++;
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

        jPanel1 = new javax.swing.JPanel();
        VolunteerTitle = new javax.swing.JLabel();
        FirstNameBL = new javax.swing.JLabel();
        LastNameBL = new javax.swing.JLabel();
        FirstNameTF = new javax.swing.JTextField();
        LastNameTF = new javax.swing.JTextField();
        EmaiBL = new javax.swing.JLabel();
        EmailTF = new javax.swing.JTextField();
        InterestBL = new javax.swing.JLabel();
        AvailabilityBL = new javax.swing.JLabel();
        DurationBL = new javax.swing.JLabel();
        VolunteerBL = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        VolunteerTA = new javax.swing.JTextArea();
        SubmitBtn = new javax.swing.JButton();
        ClearBtn = new javax.swing.JButton();
        backBtn = new javax.swing.JButton();
        exitBtn = new javax.swing.JButton();
        PhoneBL = new javax.swing.JLabel();
        PhoneTF = new javax.swing.JTextField();
        InterestCB = new javax.swing.JComboBox<>();
        AvailabilityCB = new javax.swing.JComboBox<>();
        DurationCB = new javax.swing.JComboBox<>();
        AddressBL = new javax.swing.JLabel();
        AddressTF = new javax.swing.JTextField();
        SearchBL = new javax.swing.JLabel();
        SearchTF = new javax.swing.JTextField();
        SearchBtn = new javax.swing.JButton();
        DeleteBL = new javax.swing.JLabel();
        DeleteTF = new javax.swing.JTextField();
        DeleteBtn = new javax.swing.JButton();
        DisplayBtn = new javax.swing.JButton();
        BGImage = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        VolunteerTitle.setFont(new java.awt.Font("Times New Roman", 0, 36)); // NOI18N
        VolunteerTitle.setForeground(new java.awt.Color(255, 255, 255));
        VolunteerTitle.setText("Volunteer Registration Form");
        jPanel1.add(VolunteerTitle, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 30, 430, 45));

        FirstNameBL.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        FirstNameBL.setForeground(new java.awt.Color(255, 255, 255));
        FirstNameBL.setText("First Name");
        jPanel1.add(FirstNameBL, new org.netbeans.lib.awtextra.AbsoluteConstraints(63, 93, -1, -1));

        LastNameBL.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        LastNameBL.setForeground(new java.awt.Color(255, 255, 255));
        LastNameBL.setText("Last Name");
        jPanel1.add(LastNameBL, new org.netbeans.lib.awtextra.AbsoluteConstraints(474, 93, -1, -1));
        jPanel1.add(FirstNameTF, new org.netbeans.lib.awtextra.AbsoluteConstraints(63, 122, 364, 45));

        LastNameTF.addActionListener(this::LastNameTFActionPerformed);
        jPanel1.add(LastNameTF, new org.netbeans.lib.awtextra.AbsoluteConstraints(474, 122, 392, 45));

        EmaiBL.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        EmaiBL.setForeground(new java.awt.Color(255, 255, 255));
        EmaiBL.setText("Email");
        jPanel1.add(EmaiBL, new org.netbeans.lib.awtextra.AbsoluteConstraints(63, 173, -1, -1));
        jPanel1.add(EmailTF, new org.netbeans.lib.awtextra.AbsoluteConstraints(63, 202, 364, 44));

        InterestBL.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        InterestBL.setForeground(new java.awt.Color(255, 255, 255));
        InterestBL.setText("Interest ");
        jPanel1.add(InterestBL, new org.netbeans.lib.awtextra.AbsoluteConstraints(63, 258, -1, -1));

        AvailabilityBL.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        AvailabilityBL.setForeground(new java.awt.Color(255, 255, 255));
        AvailabilityBL.setText("Availability");
        jPanel1.add(AvailabilityBL, new org.netbeans.lib.awtextra.AbsoluteConstraints(474, 258, -1, -1));

        DurationBL.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        DurationBL.setForeground(new java.awt.Color(255, 255, 255));
        DurationBL.setText("Duration ");
        jPanel1.add(DurationBL, new org.netbeans.lib.awtextra.AbsoluteConstraints(63, 340, -1, -1));

        VolunteerBL.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        VolunteerBL.setForeground(new java.awt.Color(255, 255, 255));
        VolunteerBL.setText("Registered Volunteer");
        jPanel1.add(VolunteerBL, new org.netbeans.lib.awtextra.AbsoluteConstraints(63, 427, -1, -1));

        VolunteerTA.setColumns(20);
        VolunteerTA.setRows(5);
        jScrollPane1.setViewportView(VolunteerTA);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(63, 450, 803, -1));

        SubmitBtn.setText("Submit");
        SubmitBtn.addActionListener(this::SubmitBtnActionPerformed);
        jPanel1.add(SubmitBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(63, 568, -1, -1));

        ClearBtn.setText("Clear");
        ClearBtn.addActionListener(this::ClearBtnActionPerformed);
        jPanel1.add(ClearBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(221, 568, -1, -1));

        backBtn.setText("Back");
        backBtn.addActionListener(this::backBtnActionPerformed);
        jPanel1.add(backBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(609, 568, -1, -1));

        exitBtn.setText("Exit");
        exitBtn.addActionListener(this::exitBtnActionPerformed);
        jPanel1.add(exitBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(794, 568, -1, -1));

        PhoneBL.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        PhoneBL.setForeground(new java.awt.Color(255, 255, 255));
        PhoneBL.setText("Phone");
        jPanel1.add(PhoneBL, new org.netbeans.lib.awtextra.AbsoluteConstraints(474, 173, -1, -1));

        PhoneTF.addActionListener(this::PhoneTFActionPerformed);
        jPanel1.add(PhoneTF, new org.netbeans.lib.awtextra.AbsoluteConstraints(474, 202, 392, 44));

        InterestCB.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-- Select Interest --", "Marine Animal Rescue", "Wildlife Monitoring", "Beach Cleaning", "Marine Pollution Prevention", "Marine Education", "Habitat Conservation" }));
        jPanel1.add(InterestCB, new org.netbeans.lib.awtextra.AbsoluteConstraints(63, 283, 364, 39));

        AvailabilityCB.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-- Select Availability --", "Weekdays", "Weekends", "Both Weekdays and Weekends", "Flexible" }));
        jPanel1.add(AvailabilityCB, new org.netbeans.lib.awtextra.AbsoluteConstraints(474, 283, 392, 39));

        DurationCB.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-- Select Duration --", "1 Month", "3 Month", "6 Month", "1 Year", "Ongoing" }));
        jPanel1.add(DurationCB, new org.netbeans.lib.awtextra.AbsoluteConstraints(63, 371, 364, 38));

        AddressBL.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        AddressBL.setForeground(new java.awt.Color(255, 255, 255));
        AddressBL.setText("Address");
        jPanel1.add(AddressBL, new org.netbeans.lib.awtextra.AbsoluteConstraints(474, 340, -1, -1));
        jPanel1.add(AddressTF, new org.netbeans.lib.awtextra.AbsoluteConstraints(474, 371, 392, 38));

        SearchBL.setFont(new java.awt.Font("Helvetica Neue", 3, 13)); // NOI18N
        SearchBL.setForeground(new java.awt.Color(255, 255, 255));
        SearchBL.setText("Search Registered Volunteer :");
        jPanel1.add(SearchBL, new org.netbeans.lib.awtextra.AbsoluteConstraints(115, 631, -1, -1));
        jPanel1.add(SearchTF, new org.netbeans.lib.awtextra.AbsoluteConstraints(311, 628, 264, -1));

        SearchBtn.setText("Search");
        SearchBtn.addActionListener(this::SearchBtnActionPerformed);
        jPanel1.add(SearchBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(663, 628, -1, -1));

        DeleteBL.setFont(new java.awt.Font("Helvetica Neue", 3, 13)); // NOI18N
        DeleteBL.setForeground(new java.awt.Color(255, 255, 255));
        DeleteBL.setText("Delete Registerd Volunteer :");
        jPanel1.add(DeleteBL, new org.netbeans.lib.awtextra.AbsoluteConstraints(125, 690, -1, -1));
        jPanel1.add(DeleteTF, new org.netbeans.lib.awtextra.AbsoluteConstraints(311, 684, 264, -1));

        DeleteBtn.setText("Delete");
        DeleteBtn.addActionListener(this::DeleteBtnActionPerformed);
        jPanel1.add(DeleteBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(663, 684, -1, -1));

        DisplayBtn.setText("Display All");
        DisplayBtn.addActionListener(this::DisplayBtnActionPerformed);
        jPanel1.add(DisplayBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 568, -1, -1));

        BGImage.setIcon(new javax.swing.ImageIcon(getClass().getResource("/marinewildlife/Volunteering.png"))); // NOI18N
        jPanel1.add(BGImage, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 930, 800));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void PhoneTFActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PhoneTFActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_PhoneTFActionPerformed

    private void exitBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_exitBtnActionPerformed
        // TODO add your handling code here:
        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to exit OceanGuard?",
            "Exit Confirmation",
            JOptionPane.YES_NO_OPTION // Display Yes and No buttons in the confirmation dialog
        );

        if (confirm == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }//GEN-LAST:event_exitBtnActionPerformed

    private void backBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_backBtnActionPerformed
        // TODO add your handling code here:
        WildlifeUI wildlife = new WildlifeUI();
        wildlife.setVisible(true);

        dispose();
    }//GEN-LAST:event_backBtnActionPerformed

    private void ClearBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ClearBtnActionPerformed
        // TODO add your handling code here:
        // Clear input fields
        FirstNameTF.setText("");
        LastNameTF.setText("");
        EmailTF.setText("");
        PhoneTF.setText("");
        AddressTF.setText("");
        SearchTF.setText("");
        DeleteTF.setText("");
        VolunteerTA.setText(""); 
        
        // Reset all combo boxes to their default selection
        InterestCB.setSelectedIndex(0);
        AvailabilityCB.setSelectedIndex(0);
        DurationCB.setSelectedIndex(0);
        
        
        
    }//GEN-LAST:event_ClearBtnActionPerformed

    private void SubmitBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SubmitBtnActionPerformed
        // TODO add your handling code here:
        // Generate the lowest available VolunteerClass ID
        updateVolunteerCounter();
        String volunteerID = String.format("VR%03d", volunteerCounter);

        // Get input from text fields
        String firstName = FirstNameTF.getText().trim();
        String lastName = LastNameTF.getText().trim();
        String email = EmailTF.getText().trim();
        String phone = PhoneTF.getText().trim();
        String address = AddressTF.getText().trim();

        // Get selected values from combo boxes
        String interest = InterestCB.getSelectedItem().toString();
        String availability = AvailabilityCB.getSelectedItem().toString();
        String duration = DurationCB.getSelectedItem().toString();

        // Validate text fields
        if (firstName.isEmpty() || firstName.equals("Enter first name")
                || lastName.isEmpty() || lastName.equals("Enter last name")
                || email.isEmpty() || email.equals("Enter email address")
                || phone.isEmpty() || phone.equals("Enter phone number")
                || address.isEmpty() || address.equals("Enter address")) {

            JOptionPane.showMessageDialog(this,
                    "Please fill in all fields.");
            return;
        }

        // Validate combo boxes
        if (InterestCB.getSelectedIndex() == 0
                || AvailabilityCB.getSelectedIndex() == 0
                || DurationCB.getSelectedIndex() == 0) {

            JOptionPane.showMessageDialog(this,
                    "Please select all volunteer options.");
            return;
        }

        // Create a new VolunteerClass object
        VolunteerClass volunteer = new VolunteerClass();

        // Set volunteer information
        volunteer.setVolunteerID(volunteerID);
        volunteer.setFirstName(firstName);
        volunteer.setLastName(lastName);
        volunteer.setEmail(email);
        volunteer.setPhone(phone);
        volunteer.setAddress(address);
        volunteer.setInterest(interest);
        volunteer.setAvailability(availability);
        volunteer.setDuration(duration);

        // Add volunteer object to ArrayList
        volunteerList.add(volunteer);

        // Save volunteer records into both files
        saveVolunteerData();
        saveVolunteerText();

        // Increase the counter
        volunteerCounter++;

        // Display volunteer details
        VolunteerTA.append(volunteer.getDetails() + "\n\n");

        // Show registration confirmation
        JOptionPane.showMessageDialog(this,
                "Volunteer registered successfully!\nVolunteer ID: " + volunteerID);
    }//GEN-LAST:event_SubmitBtnActionPerformed

    private void LastNameTFActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LastNameTFActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_LastNameTFActionPerformed

    private void SearchBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SearchBtnActionPerformed
        // TODO add your handling code here:
        // Get VolunteerClass ID from search field
        String searchID = SearchTF.getText().trim();

        // Validate search field
        if (searchID.isEmpty() || searchID.equals("Enter Volunteer ID")) {
            JOptionPane.showMessageDialog(this,
                    "Please enter a Volunteer ID.");
            return;
        }
        
        // Clear previous search results
        VolunteerTA.setText("");


        // Search volunteer in ArrayList
        for (VolunteerClass volunteer : volunteerList) {

            if (volunteer.getVolunteerID().equalsIgnoreCase(searchID)) {

                VolunteerTA.setText(volunteer.getDetails());

                JOptionPane.showMessageDialog(this,
                        "Volunteer found!");

                return;
            }
        }

        // If no volunteer is found
        JOptionPane.showMessageDialog(this,
                "Volunteer ID not found.");
    }//GEN-LAST:event_SearchBtnActionPerformed

    private void DeleteBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DeleteBtnActionPerformed
        // TODO add your handling code here:
         // Get VolunteerClass ID
        String deleteID = DeleteTF.getText().trim();

        // Validate input
        if (deleteID.isEmpty() || deleteID.equals("Enter Volunteer ID")) {
            JOptionPane.showMessageDialog(this,
                    "Please enter a Volunteer ID.");
            return;
        }

        // Search for volunteer
        for (int i = 0; i < volunteerList.size(); i++) {

            VolunteerClass volunteer = volunteerList.get(i);

            if (volunteer.getVolunteerID().equalsIgnoreCase(deleteID)) {

                // Ask for confirmation
                int confirm = JOptionPane.showConfirmDialog(
                        this,
                        "Are you sure you want to delete " + deleteID + "?",
                        "Delete Confirmation",
                        JOptionPane.YES_NO_OPTION
                );

                if (confirm == JOptionPane.YES_OPTION) {

                    // Remove volunteer from ArrayList
                    volunteerList.remove(i);
                    
                    updateVolunteerCounter();

                    // Update both files
                    saveVolunteerData();
                    saveVolunteerText();

                    // Refresh registered volunteer display
                    VolunteerTA.setText("");

                    for (VolunteerClass v : volunteerList) {
                        VolunteerTA.append(v.getDetails() + "\n\n");
                    }

                    JOptionPane.showMessageDialog(this,
                            "Volunteer deleted successfully!");
                }

                return;
            }
        }

        // VolunteerClass not found
        JOptionPane.showMessageDialog(this,
                "Volunteer ID not found.");
    }//GEN-LAST:event_DeleteBtnActionPerformed

    private void DisplayBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DisplayBtnActionPerformed
        // TODO add your handling code here:
        // Clear previous display
        VolunteerTA.setText("");

        // Check whether the list is empty
        if (volunteerList.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "No registered volunteers found.");
            return;
        }

        // Display all volunteers
        for (VolunteerClass volunteer : volunteerList) {
            VolunteerTA.append(volunteer.getDetails() + "\n\n");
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
        java.awt.EventQueue.invokeLater(() -> new VolunteerForm().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel AddressBL;
    private javax.swing.JTextField AddressTF;
    private javax.swing.JLabel AvailabilityBL;
    private javax.swing.JComboBox<String> AvailabilityCB;
    private javax.swing.JLabel BGImage;
    private javax.swing.JButton ClearBtn;
    private javax.swing.JLabel DeleteBL;
    private javax.swing.JButton DeleteBtn;
    private javax.swing.JTextField DeleteTF;
    private javax.swing.JButton DisplayBtn;
    private javax.swing.JLabel DurationBL;
    private javax.swing.JComboBox<String> DurationCB;
    private javax.swing.JLabel EmaiBL;
    private javax.swing.JTextField EmailTF;
    private javax.swing.JLabel FirstNameBL;
    private javax.swing.JTextField FirstNameTF;
    private javax.swing.JLabel InterestBL;
    private javax.swing.JComboBox<String> InterestCB;
    private javax.swing.JLabel LastNameBL;
    private javax.swing.JTextField LastNameTF;
    private javax.swing.JLabel PhoneBL;
    private javax.swing.JTextField PhoneTF;
    private javax.swing.JLabel SearchBL;
    private javax.swing.JButton SearchBtn;
    private javax.swing.JTextField SearchTF;
    private javax.swing.JButton SubmitBtn;
    private javax.swing.JLabel VolunteerBL;
    private javax.swing.JTextArea VolunteerTA;
    private javax.swing.JLabel VolunteerTitle;
    private javax.swing.JButton backBtn;
    private javax.swing.JButton exitBtn;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables
}
