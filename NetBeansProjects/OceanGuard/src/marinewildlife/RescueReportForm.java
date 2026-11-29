/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package marinewildlife;


import java.io.*;
import java.awt.*;
import javax.swing.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Locale;
import java.util.ArrayList;

/**
 *
 * @author Soe
 */

public class RescueReportForm extends javax.swing.JFrame {
    
    private int rescueCounter = 1; // Counter used to generate unique Rescue Report IDs

    private ArrayList<RescueReportClass> rescueList = new ArrayList<>(); // ArrayList used to store all RescueReportClass objects

    private final String FILE_NAME = "rescueReport.dat"; // File name used to save and load rescue reports in binary format
    private final String TEXT_FILE = "rescueReport.txt"; // File name used to save rescue reports in text format
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(RescueReportForm.class.getName());

    /**
     * Creates new form RescueReportForm
     */
    public RescueReportForm() {
        initComponents();
        
        addPlaceholder(SpeciesTF, "Enter a species");
        addPlaceholder(LocationTF, "Enter a location");
        addPlaceholder(DateTF, "DD/MM/YYYY");
        addPlaceholder(SearchTF, "Enter Rescue ID");
        addPlaceholder(DeleteTF, "Enter Rescue ID");
        
        ConditionCB.setSelectedIndex(0); // Set the Condition combo box to its default selection
        ResuceTA.setEditable(false); // Make the text area read-only for displaying rescue reports

        loadRescueData(); // Load previously saved rescue reports from the DAT file

    }
    
    // Method to save rescue reports into a DAT file
    private void saveRescueData() {
        
        // Create an ObjectOutputStream to write Java objects into the file
        // FileOutputStream opens the file specified by FILE_NAME
        // Try-with-resources automatically closes the output stream after use
        try (ObjectOutputStream output =
            new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {

        output.writeObject(rescueList); // Write the rescue ArrayList into the DAT file

        } catch (IOException e) {
            JOptionPane.showMessageDialog(this,
                    "Error saving rescue records: " + e.getMessage());
        }
    }
    
    // Method to save rescue reports into a TXT file
    private void saveRescueText() {
        
        // Open the TXT file for writing
        // Try-with-resources automatically closes the writer after use
        try (PrintWriter writer = new PrintWriter(new FileWriter(TEXT_FILE))) {

            for (RescueReportClass rescue : rescueList) {

                writer.println(rescue.getDetails()); // Write the rescue report details into the TXT file
                writer.println("-----------------------------");
            }

        } catch (IOException e) {

            JOptionPane.showMessageDialog(this,
                    "Error saving TXT file: " + e.getMessage());
        }
    }
    
    // Method to load previously saved rescue reports from the DAT file
    private void loadRescueData() {
         // Create a File object using the file name
        File file = new File(FILE_NAME);

        // Check whether the DAT file exists
        if (!file.exists()) {
            return;
        }

        // Create an ObjectInputStream to read saved objects
        try (ObjectInputStream input =
                new ObjectInputStream(new FileInputStream(FILE_NAME))) {

            // Read the saved data and restore the RescueReportClass ArrayList
            rescueList = (ArrayList<RescueReportClass>) input.readObject();

            // Update the counter to find the next available Rescue Report ID
            updateRescueCounter();

            // Keep the text area empty when the form opens
            ResuceTA.setText("");

        } catch (IOException | ClassNotFoundException e) {

            // Display an error message if loading fails
            JOptionPane.showMessageDialog(this,
                    "Error loading rescue records: " + e.getMessage());
        }
    }
    
    // Method to check whether a Rescue Report ID already exists   
    private boolean isDuplicateID(String recordID) {

        for (RescueReportClass rescue : rescueList) {

            if (rescue.getRecordID().equalsIgnoreCase(recordID)) {
                return true;
            }
        }

        return false;
    }
    
    // Method used to find the lowest available Rescue Report ID
    private void updateRescueCounter() {

        rescueCounter = 1; // Reset the counter to start checking from 1
        
        // Keep increasing the counter while the generated ID already exists
        while (isDuplicateID(String.format("RR%03d", rescueCounter))) {
            rescueCounter++;
        }
    }
    
    // Method to add placeholder text to a text field
    private void addPlaceholder(JTextField field, String placeholder) {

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
                    field.setText(placeholder); // Set the placeholder text in the text field
                    field.setForeground(Color.GRAY);
                }
            }
        });
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panel1 = new java.awt.Panel();
        SpeciesBL = new javax.swing.JLabel();
        SpeciesTF = new javax.swing.JTextField();
        LocationBL = new javax.swing.JLabel();
        DateBL = new javax.swing.JLabel();
        DateTF = new javax.swing.JTextField();
        LocationTF = new javax.swing.JTextField();
        ConditionBL = new javax.swing.JLabel();
        RescueBL = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        ResuceTA = new javax.swing.JTextArea();
        SubmitBtn = new javax.swing.JButton();
        ClearBtn = new javax.swing.JButton();
        ExitBtn = new javax.swing.JButton();
        BackBtn = new javax.swing.JButton();
        RescueTitle = new javax.swing.JLabel();
        ConditionCB = new javax.swing.JComboBox<>();
        SearchBL = new javax.swing.JLabel();
        SearchBtn = new javax.swing.JButton();
        SearchTF = new javax.swing.JTextField();
        DeleteBL = new javax.swing.JLabel();
        DeleteTF = new javax.swing.JTextField();
        DeleteBtn = new javax.swing.JButton();
        DisplayBtn = new javax.swing.JButton();
        BGImage = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        panel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        SpeciesBL.setFont(new java.awt.Font("Helvetica Neue", 3, 13)); // NOI18N
        SpeciesBL.setForeground(new java.awt.Color(255, 255, 255));
        SpeciesBL.setText("Species");
        panel1.add(SpeciesBL, new org.netbeans.lib.awtextra.AbsoluteConstraints(63, 108, -1, -1));

        SpeciesTF.setText("\n");
        panel1.add(SpeciesTF, new org.netbeans.lib.awtextra.AbsoluteConstraints(63, 137, 330, 36));

        LocationBL.setFont(new java.awt.Font("Helvetica Neue", 3, 13)); // NOI18N
        LocationBL.setForeground(new java.awt.Color(255, 255, 255));
        LocationBL.setText("Location ");
        panel1.add(LocationBL, new org.netbeans.lib.awtextra.AbsoluteConstraints(63, 200, -1, -1));

        DateBL.setFont(new java.awt.Font("Helvetica Neue", 3, 13)); // NOI18N
        DateBL.setForeground(new java.awt.Color(255, 255, 255));
        DateBL.setText("Date ");
        panel1.add(DateBL, new org.netbeans.lib.awtextra.AbsoluteConstraints(487, 200, -1, -1));

        DateTF.setText("\n");
        panel1.add(DateTF, new org.netbeans.lib.awtextra.AbsoluteConstraints(487, 229, 367, 37));

        LocationTF.setText("\n");
        panel1.add(LocationTF, new org.netbeans.lib.awtextra.AbsoluteConstraints(63, 229, 330, 37));

        ConditionBL.setFont(new java.awt.Font("Helvetica Neue", 3, 13)); // NOI18N
        ConditionBL.setForeground(new java.awt.Color(255, 255, 255));
        ConditionBL.setText("Condition\n");
        panel1.add(ConditionBL, new org.netbeans.lib.awtextra.AbsoluteConstraints(487, 108, -1, -1));

        RescueBL.setFont(new java.awt.Font("Helvetica Neue", 3, 13)); // NOI18N
        RescueBL.setForeground(new java.awt.Color(255, 255, 255));
        RescueBL.setText("Rescue Report\n");
        panel1.add(RescueBL, new org.netbeans.lib.awtextra.AbsoluteConstraints(63, 284, -1, -1));

        ResuceTA.setColumns(20);
        ResuceTA.setRows(5);
        jScrollPane1.setViewportView(ResuceTA);

        panel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(63, 313, 791, -1));

        SubmitBtn.setText("Submit\n");
        SubmitBtn.addActionListener(this::SubmitBtnActionPerformed);
        panel1.add(SubmitBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(69, 437, -1, -1));

        ClearBtn.setText("Clear\n");
        ClearBtn.addActionListener(this::ClearBtnActionPerformed);
        panel1.add(ClearBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(227, 437, -1, -1));

        ExitBtn.setText("Exit\n");
        ExitBtn.addActionListener(this::ExitBtnActionPerformed);
        panel1.add(ExitBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(782, 437, -1, -1));

        BackBtn.setText("Back");
        BackBtn.addActionListener(this::BackBtnActionPerformed);
        panel1.add(BackBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(591, 437, -1, -1));

        RescueTitle.setFont(new java.awt.Font("Times New Roman", 0, 36)); // NOI18N
        RescueTitle.setForeground(new java.awt.Color(255, 255, 255));
        RescueTitle.setText("Wildlife Rescue Report");
        panel1.add(RescueTitle, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 30, 360, 40));

        ConditionCB.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-- Select Condition --", "Healthy", "Injured", "Critical", "Unconscious", "Deceased", "Trapped" }));
        panel1.add(ConditionCB, new org.netbeans.lib.awtextra.AbsoluteConstraints(487, 137, 367, 36));

        SearchBL.setFont(new java.awt.Font("Helvetica Neue", 3, 13)); // NOI18N
        SearchBL.setForeground(new java.awt.Color(255, 255, 255));
        SearchBL.setText("Search Rescue Report By ID: ");
        panel1.add(SearchBL, new org.netbeans.lib.awtextra.AbsoluteConstraints(63, 498, -1, -1));

        SearchBtn.setText("Search\n");
        SearchBtn.addActionListener(this::SearchBtnActionPerformed);
        panel1.add(SearchBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(679, 495, -1, -1));

        SearchTF.setText("\n");
        panel1.add(SearchTF, new org.netbeans.lib.awtextra.AbsoluteConstraints(279, 495, 286, -1));

        DeleteBL.setFont(new java.awt.Font("Helvetica Neue", 3, 13)); // NOI18N
        DeleteBL.setForeground(new java.awt.Color(255, 255, 255));
        DeleteBL.setText("Delete Rescue Record By ID :");
        panel1.add(DeleteBL, new org.netbeans.lib.awtextra.AbsoluteConstraints(63, 533, -1, -1));
        panel1.add(DeleteTF, new org.netbeans.lib.awtextra.AbsoluteConstraints(279, 530, 286, -1));

        DeleteBtn.setText("Delete");
        DeleteBtn.addActionListener(this::DeleteBtnActionPerformed);
        panel1.add(DeleteBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(679, 530, -1, -1));

        DisplayBtn.setText("Display All");
        DisplayBtn.addActionListener(this::DisplayBtnActionPerformed);
        panel1.add(DisplayBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(396, 437, -1, -1));

        BGImage.setIcon(new javax.swing.ImageIcon(getClass().getResource("/marinewildlife/Conservation.png"))); // NOI18N
        BGImage.setText("\n");
        panel1.add(BGImage, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 920, 610));

        getContentPane().add(panel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void BackBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BackBtnActionPerformed
        // TODO add your handling code here:
        WildlifeUI wildlife = new WildlifeUI();
        wildlife.setVisible(true);

        dispose();
    }//GEN-LAST:event_BackBtnActionPerformed

    private void ExitBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ExitBtnActionPerformed
        // TODO add your handling code here:
        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to exit OceanGuard?",
            "Exit Confirmation",
            JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }//GEN-LAST:event_ExitBtnActionPerformed

    private void SubmitBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SubmitBtnActionPerformed
        // TODO add your handling code here
        
        // Generate the lowest available Rescue Report ID
        updateRescueCounter();
        String recordID = String.format("RR%03d", rescueCounter);

        // Get user inputs
        String species = SpeciesTF.getText().trim();
        String location = LocationTF.getText().trim();
        String date = DateTF.getText().trim();
        String condition = ConditionCB.getSelectedItem().toString();

        // Validate empty fields
        if (species.isEmpty() || species.equals("Enter a species")
        || location.isEmpty() || location.equals("Enter a location")
        || date.isEmpty() || date.equals("DD/MM/YYYY")) {

            JOptionPane.showMessageDialog(this,
                    "Please fill in all fields.");
            return;
        }

        // Validate condition
        if (ConditionCB.getSelectedIndex() == 0) {

            JOptionPane.showMessageDialog(this,
                    "Please select an animal condition.");
            return;
        }

        // Validate date format (DD/MM/YYYY)
        DateTimeFormatter formatter = DateTimeFormatter // "dd/MM/uuuu" represents day/month/year
                .ofPattern("dd/MM/uuuu", Locale.UK) // Locale.UK sets the UK date conventions
                .withResolverStyle(ResolverStyle.STRICT); // STRICT ensures that invalid dates are rejected

        try { // Try to parse the entered date using the specified format
            LocalDate.parse(date, formatter);

        } catch (DateTimeParseException e) { // Catch an exception if the entered date is invalid or cannot be parsed

            JOptionPane.showMessageDialog(this,
                    "Invalid date! Please use DD/MM/YYYY (e.g. 27/11/2026).");
            return; // Stop the method if the date is invalid
        }

        // Create RescueReportClass object
        RescueReportClass rescue = new RescueReportClass();

        // Use setters to store information
        rescue.setRecordID(recordID);
        rescue.setSpecies(species);
        rescue.setLocation(location);
        rescue.setDate(date);
        rescue.setCondition(condition);

        // Add object to ArrayList
        rescueList.add(rescue);

        // Increment counter for the next record
        rescueCounter++;

        // Display rescue report details using getters
        ResuceTA.append(rescue.getDetails()
                + "\n-----------------------------\n");

        
        saveRescueData();// Save ArrayList into dat file
        saveRescueText();

        // Confirmation message
        JOptionPane.showMessageDialog(this,
                "Rescue Report submitted successfully!\nRecord ID: " + recordID);
        
    }//GEN-LAST:event_SubmitBtnActionPerformed

    private void ClearBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ClearBtnActionPerformed
        // TODO add your handling code here:
        SpeciesTF.setText("");
        LocationTF.setText("");
        DateTF.setText("");

        ConditionCB.setSelectedIndex(0); // Reset the Condition combo box to its default selection

        SearchTF.setText("");
        DeleteTF.setText("");

        ResuceTA.setText("");
    }//GEN-LAST:event_ClearBtnActionPerformed

    private void SearchBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SearchBtnActionPerformed
        // TODO add your handling code here:
        // Get the ID entered by the user
        String searchID = SearchTF.getText().trim();

        // Check if the search field is empty
        if (searchID.isEmpty() || searchID.equals("Enter Rescue ID")) {
            JOptionPane.showMessageDialog(this,
                    "Please enter a Rescue ID.");
            return; // Stop the method if the search field is empty
        }

        // Clear previous search result
        ResuceTA.setText("");

        // Search through the ArrayList
        for (RescueReportClass rescue : rescueList) {

            if (rescue.getRecordID().equalsIgnoreCase(searchID)) {

                // Display the matching record
                ResuceTA.setText(rescue.getDetails());

                return; // Stop searching once the matching record is found
            }
    }
    // If no record is found
    JOptionPane.showMessageDialog(this,
            "No Rescue Report found with ID: " + searchID);
    }//GEN-LAST:event_SearchBtnActionPerformed

    private void DisplayBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DisplayBtnActionPerformed
        // TODO add your handling code here:
        
        // Clear previous display
        ResuceTA.setText("");

        // Loop through each RescueReportClass object in the ArrayList
        for (RescueReportClass rescue : rescueList) {
            // Display each rescue report's details in the text area
            ResuceTA.append(rescue.getDetails()
                    + "\n-----------------------------\n");
        }

        // Check if the list is empty
        if (rescueList.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "No rescue reports available.");
        }
    }//GEN-LAST:event_DisplayBtnActionPerformed

    private void DeleteBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DeleteBtnActionPerformed
        // TODO add your handling code here:
        
        // Get the Rescue ID entered by the user
        String deleteID = DeleteTF.getText().trim();

        // Validate the input
        if (deleteID.isEmpty() || deleteID.equals("Enter Rescue ID")) {

            JOptionPane.showMessageDialog(this,
                    "Please enter a Rescue ID.");
            return;
        }

        // Search through the ArrayList
        for (int i = 0; i < rescueList.size(); i++) {

            if (rescueList.get(i).getRecordID().equalsIgnoreCase(deleteID)) {

                // Ask for confirmation
                int confirm = JOptionPane.showConfirmDialog(this,
                        "Are you sure you want to delete this rescue report?",
                        "Delete Confirmation",
                        JOptionPane.YES_NO_OPTION);

                if (confirm == JOptionPane.YES_OPTION) {

                    // Remove the record
                    rescueList.remove(i);
                    
                    // Update the ID counter
                    updateRescueCounter();

                    // Save updated ArrayList
                    saveRescueData();
                    saveRescueText();

                    JOptionPane.showMessageDialog(this,
                            "Rescue Report deleted successfully!");

                    // Refresh the display
                    ResuceTA.setText("");

                    for (RescueReportClass rescue : rescueList) {

                        ResuceTA.append(rescue.getDetails()
                                + "\n-----------------------------\n");
                    }
                }

                return;
            }
        }

        // If no matching ID exists
        JOptionPane.showMessageDialog(this,
                "No Rescue Report found with ID: " + deleteID);

    }//GEN-LAST:event_DeleteBtnActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new RescueReportForm().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel BGImage;
    private javax.swing.JButton BackBtn;
    private javax.swing.JButton ClearBtn;
    private javax.swing.JLabel ConditionBL;
    private javax.swing.JComboBox<String> ConditionCB;
    private javax.swing.JLabel DateBL;
    private javax.swing.JTextField DateTF;
    private javax.swing.JLabel DeleteBL;
    private javax.swing.JButton DeleteBtn;
    private javax.swing.JTextField DeleteTF;
    private javax.swing.JButton DisplayBtn;
    private javax.swing.JButton ExitBtn;
    private javax.swing.JLabel LocationBL;
    private javax.swing.JTextField LocationTF;
    private javax.swing.JLabel RescueBL;
    private javax.swing.JLabel RescueTitle;
    private javax.swing.JTextArea ResuceTA;
    private javax.swing.JLabel SearchBL;
    private javax.swing.JButton SearchBtn;
    private javax.swing.JTextField SearchTF;
    private javax.swing.JLabel SpeciesBL;
    private javax.swing.JTextField SpeciesTF;
    private javax.swing.JButton SubmitBtn;
    private javax.swing.JScrollPane jScrollPane1;
    private java.awt.Panel panel1;
    // End of variables declaration//GEN-END:variables
}
