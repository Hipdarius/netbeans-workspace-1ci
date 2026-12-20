import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;

public class Main extends javax.swing.JFrame {
    public Main() {
        initComponents();
    }

    private final AttemptLog log = new AttemptLog();

    private void checkRoute() {
        // TODO D. Solve once, record the result and update both labels.
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().setVisible(true));
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("SCIPR   /   05   Rescue route");
        board = new BoardPanel();
        board.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                boardMousePressed(evt);
            }
        });
        checkButton = new javax.swing.JButton();
        checkButton.setText("Check");
        checkButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                checkButtonActionPerformed(evt);
            }
        });
        statusLabel = new javax.swing.JLabel();
        statusLabel.setText("Ready");
        totalsLabel = new javax.swing.JLabel();
        totalsLabel.setText("Success: 0 | Failure: 0");
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                .addComponent(board, 0, 540, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup()
                .addComponent(checkButton, -2, -2, -2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(statusLabel, 0, 130, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(totalsLabel, 0, 300, Short.MAX_VALUE)))
                .addContainerGap()));
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                .addComponent(board, 0, 390, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                .addComponent(checkButton, -2, -2, -2)
                .addComponent(statusLabel, -2, -2, -2)
                .addComponent(totalsLabel, -2, -2, -2))
                .addContainerGap()));
        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void boardMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_boardMousePressed
        if (board.edit(evt.getX(), evt.getY(), evt.getButton())) {
            statusLabel.setText("Ready");
            board.repaint();
        }
    }//GEN-LAST:event_boardMousePressed

    private void checkButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_checkButtonActionPerformed
        checkRoute();
    }//GEN-LAST:event_checkButtonActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private BoardPanel board;
    private javax.swing.JButton checkButton;
    private javax.swing.JLabel statusLabel;
    private javax.swing.JLabel totalsLabel;
    // End of variables declaration//GEN-END:variables
}
