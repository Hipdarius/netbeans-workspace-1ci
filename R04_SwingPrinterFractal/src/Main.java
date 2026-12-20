import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;

public class Main extends javax.swing.JFrame {
    public Main() {
        initComponents();
    }

    private final OrderQueue queue = new OrderQueue();
    private final Printer printer = new Printer();
    private final Timer timer = new Timer(1000, e -> advance());

    private void refresh() {
        activeLabel.setText(printer.status());
        waitingLabel.setText("Waiting   " + queue);
    }

    private void advance() {
        printer.tick(queue);
        refresh();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().setVisible(true));
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("SCIPR   /   04   Printer and triangles");
        nameLabel = new javax.swing.JLabel();
        nameLabel.setText("Job");
        jobField = new javax.swing.JTextField();
        jobField.setText("A");
        secondsLabel = new javax.swing.JLabel();
        secondsLabel.setText("Seconds");
        secondsField = new javax.swing.JTextField();
        secondsField.setText("2");
        enqueueButton = new javax.swing.JButton();
        enqueueButton.setText("Queue order");
        enqueueButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                enqueueButtonActionPerformed(evt);
            }
        });
        tickButton = new javax.swing.JButton();
        tickButton.setText("Tick 1 s");
        tickButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tickButtonActionPerformed(evt);
            }
        });
        autoBox = new javax.swing.JCheckBox();
        autoBox.setText("Automatic");
        autoBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                autoBoxActionPerformed(evt);
            }
        });
        activeLabel = new javax.swing.JLabel();
        activeLabel.setText("Idle");
        waitingLabel = new javax.swing.JLabel();
        waitingLabel.setText("Waiting");
        drawing = new FractalPanel();
        depthLabel = new javax.swing.JLabel();
        depthLabel.setText("Depth");
        depthSlider = new javax.swing.JSlider();
        depthSlider.setMaximum(6);
        depthSlider.setValue(0);
        depthSlider.setMajorTickSpacing(1);
        depthSlider.setPaintLabels(true);
        depthSlider.setPaintTicks(true);
        depthSlider.setSnapToTicks(true);
        depthSlider.addChangeListener(new javax.swing.event.ChangeListener() {
            public void stateChanged(javax.swing.event.ChangeEvent evt) {
                depthSliderStateChanged(evt);
            }
        });
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                .addComponent(nameLabel, -2, -2, -2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jobField, 0, 100, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(secondsLabel, -2, -2, -2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(secondsField, 0, 100, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(enqueueButton, -2, -2, -2))
                .addGroup(layout.createSequentialGroup()
                .addComponent(tickButton, -2, -2, -2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(autoBox, -2, -2, -2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(activeLabel, 0, 330, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup()
                .addComponent(waitingLabel, 0, 550, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup()
                .addComponent(drawing, 0, 550, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup()
                .addComponent(depthLabel, -2, -2, -2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(depthSlider, 0, 450, Short.MAX_VALUE)))
                .addContainerGap()));
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                .addComponent(nameLabel, -2, -2, -2)
                .addComponent(jobField, -2, -2, -2)
                .addComponent(secondsLabel, -2, -2, -2)
                .addComponent(secondsField, -2, -2, -2)
                .addComponent(enqueueButton, -2, -2, -2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                .addComponent(tickButton, -2, -2, -2)
                .addComponent(autoBox, -2, -2, -2)
                .addComponent(activeLabel, -2, -2, -2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                .addComponent(waitingLabel, -2, -2, -2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                .addComponent(drawing, 0, 310, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                .addComponent(depthLabel, -2, -2, -2)
                .addComponent(depthSlider, -2, -2, -2))
                .addContainerGap()));
        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void enqueueButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_enqueueButtonActionPerformed
        try {
            queue.push(new OrderQueue.Order(jobField.getText(), Integer.parseInt(secondsField.getText())));
            refresh();
        } catch (IllegalArgumentException ex) {
            activeLabel.setText("Enter a positive duration.");
        }
    }//GEN-LAST:event_enqueueButtonActionPerformed

    private void tickButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tickButtonActionPerformed
        advance();
    }//GEN-LAST:event_tickButtonActionPerformed

    private void autoBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_autoBoxActionPerformed
        if (autoBox.isSelected()) timer.start();
        else timer.stop();
    }//GEN-LAST:event_autoBoxActionPerformed

    private void depthSliderStateChanged(javax.swing.event.ChangeEvent evt) {//GEN-FIRST:event_depthSliderStateChanged
        drawing.depth = depthSlider.getValue();
        drawing.repaint();
    }//GEN-LAST:event_depthSliderStateChanged

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel nameLabel;
    private javax.swing.JTextField jobField;
    private javax.swing.JLabel secondsLabel;
    private javax.swing.JTextField secondsField;
    private javax.swing.JButton enqueueButton;
    private javax.swing.JButton tickButton;
    private javax.swing.JCheckBox autoBox;
    private javax.swing.JLabel activeLabel;
    private javax.swing.JLabel waitingLabel;
    private FractalPanel drawing;
    private javax.swing.JLabel depthLabel;
    private javax.swing.JSlider depthSlider;
    // End of variables declaration//GEN-END:variables
}
