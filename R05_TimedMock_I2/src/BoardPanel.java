import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;

public class BoardPanel extends javax.swing.JPanel {
    public BoardPanel() {
        initComponents();
    }

    final Maze maze = new Maze(3, 4);

    int side() {
        // TODO B1. Fit square cells in this panel.
        return 0;
    }

    boolean edit(int x, int y, int button) {
        // TODO B2. Return true for a valid left or right press.
        return false;
    }

    @Override protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        // TODO B3. Paint the model.
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGap(0, 400, Short.MAX_VALUE));
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGap(0, 300, Short.MAX_VALUE));
    }// </editor-fold>//GEN-END:initComponents



    // Variables declaration - do not modify//GEN-BEGIN:variables

    // End of variables declaration//GEN-END:variables
}
