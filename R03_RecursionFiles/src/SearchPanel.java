import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;

public class SearchPanel extends javax.swing.JPanel {
    public SearchPanel() {
        initComponents();
    }

    private ArrayList<java.io.File> matches = new ArrayList<>();
    private int index;

    private void display() {
        countLabel.setText(matches.isEmpty() ? "0 matches" : (index+1) + " of " + matches.size());
        pathField.setText(matches.isEmpty() ? "" : matches.get(index).getAbsolutePath());
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        aLabel = new javax.swing.JLabel();
        aLabel.setText("Base / a");
        aField = new javax.swing.JTextField();
        aField.setText("2");
        bLabel = new javax.swing.JLabel();
        bLabel.setText("Exponent / b");
        bField = new javax.swing.JTextField();
        bField.setText("5");
        powerButton = new javax.swing.JButton();
        powerButton.setText("Power");
        powerButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                powerButtonActionPerformed(evt);
            }
        });
        gcdButton = new javax.swing.JButton();
        gcdButton.setText("GCD");
        gcdButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                gcdButtonActionPerformed(evt);
            }
        });
        answerLabel = new javax.swing.JLabel();
        answerLabel.setText("Ready");
        folderLabel = new javax.swing.JLabel();
        folderLabel.setText("Folder");
        folderField = new javax.swing.JTextField();
        browseButton = new javax.swing.JButton();
        browseButton.setText("Browse");
        browseButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                browseButtonActionPerformed(evt);
            }
        });
        queryLabel = new javax.swing.JLabel();
        queryLabel.setText("File name contains");
        queryField = new javax.swing.JTextField();
        queryField.setText(".txt");
        recursiveBox = new javax.swing.JCheckBox();
        recursiveBox.setText("Recursive");
        searchButton = new javax.swing.JButton();
        searchButton.setText("Search");
        searchButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                searchButtonActionPerformed(evt);
            }
        });
        previousButton = new javax.swing.JButton();
        previousButton.setText("Previous");
        previousButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                previousButtonActionPerformed(evt);
            }
        });
        nextButton = new javax.swing.JButton();
        nextButton.setText("Next");
        nextButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                nextButtonActionPerformed(evt);
            }
        });
        countLabel = new javax.swing.JLabel();
        countLabel.setText("0 matches");
        pathField = new javax.swing.JTextField();
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                .addComponent(aLabel, -2, -2, -2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(aField, 0, 100, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(bLabel, -2, -2, -2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(bField, 0, 100, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(powerButton, -2, -2, -2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(gcdButton, -2, -2, -2))
                .addGroup(layout.createSequentialGroup()
                .addComponent(answerLabel, 0, 600, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup()
                .addComponent(folderLabel, -2, -2, -2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(folderField, 0, 420, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(browseButton, -2, -2, -2))
                .addGroup(layout.createSequentialGroup()
                .addComponent(queryLabel, -2, -2, -2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(queryField, 0, 100, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(recursiveBox, -2, -2, -2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(searchButton, -2, -2, -2))
                .addGroup(layout.createSequentialGroup()
                .addComponent(previousButton, -2, -2, -2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(nextButton, -2, -2, -2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(countLabel, 0, 300, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup()
                .addComponent(pathField, 0, 600, Short.MAX_VALUE)))
                .addContainerGap()));
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                .addComponent(aLabel, -2, -2, -2)
                .addComponent(aField, -2, -2, -2)
                .addComponent(bLabel, -2, -2, -2)
                .addComponent(bField, -2, -2, -2)
                .addComponent(powerButton, -2, -2, -2)
                .addComponent(gcdButton, -2, -2, -2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                .addComponent(answerLabel, -2, -2, -2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                .addComponent(folderLabel, -2, -2, -2)
                .addComponent(folderField, -2, -2, -2)
                .addComponent(browseButton, -2, -2, -2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                .addComponent(queryLabel, -2, -2, -2)
                .addComponent(queryField, -2, -2, -2)
                .addComponent(recursiveBox, -2, -2, -2)
                .addComponent(searchButton, -2, -2, -2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                .addComponent(previousButton, -2, -2, -2)
                .addComponent(nextButton, -2, -2, -2)
                .addComponent(countLabel, -2, -2, -2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                .addComponent(pathField, -2, -2, -2))
                .addContainerGap()));
    }// </editor-fold>//GEN-END:initComponents

    private void powerButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_powerButtonActionPerformed
        try {
            double x = Double.parseDouble(aField.getText());
            int n = Integer.parseInt(bField.getText());
            if (n < -1000 || n > 1000 || (x == 0 && n < 0)) throw new IllegalArgumentException();
            answerLabel.setText("Power = " + Exercises.power(x,n));
        } catch (IllegalArgumentException ex) {
            answerLabel.setText("Use a valid base and an exponent from -1000 to 1000.");
        }
    }//GEN-LAST:event_powerButtonActionPerformed

    private void gcdButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_gcdButtonActionPerformed
        try {
            int a = Integer.parseInt(aField.getText()), b = Integer.parseInt(bField.getText());
            if (a < 0 || b < 0) throw new IllegalArgumentException();
            answerLabel.setText("GCD = " + Exercises.gcd(a,b));
        } catch (IllegalArgumentException ex) {
            answerLabel.setText("Use two non-negative integers.");
        }
    }//GEN-LAST:event_gcdButtonActionPerformed

    private void browseButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_browseButtonActionPerformed
        JFileChooser chooser = new JFileChooser();
        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            folderField.setText(chooser.getSelectedFile().getAbsolutePath());
        }
    }//GEN-LAST:event_browseButtonActionPerformed

    private void searchButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchButtonActionPerformed
        matches = Exercises.search(new java.io.File(folderField.getText()), queryField.getText(), recursiveBox.isSelected());
        index = 0;
        display();
    }//GEN-LAST:event_searchButtonActionPerformed

    private void previousButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_previousButtonActionPerformed
        if (index > 0) index--;
        display();
    }//GEN-LAST:event_previousButtonActionPerformed

    private void nextButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nextButtonActionPerformed
        if (index + 1 < matches.size()) index++;
        display();
    }//GEN-LAST:event_nextButtonActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel aLabel;
    private javax.swing.JTextField aField;
    private javax.swing.JLabel bLabel;
    private javax.swing.JTextField bField;
    private javax.swing.JButton powerButton;
    private javax.swing.JButton gcdButton;
    private javax.swing.JLabel answerLabel;
    private javax.swing.JLabel folderLabel;
    private javax.swing.JTextField folderField;
    private javax.swing.JButton browseButton;
    private javax.swing.JLabel queryLabel;
    private javax.swing.JTextField queryField;
    private javax.swing.JCheckBox recursiveBox;
    private javax.swing.JButton searchButton;
    private javax.swing.JButton previousButton;
    private javax.swing.JButton nextButton;
    private javax.swing.JLabel countLabel;
    private javax.swing.JTextField pathField;
    // End of variables declaration//GEN-END:variables
}
