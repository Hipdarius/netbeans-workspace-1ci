import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;

public class FractalPanel extends javax.swing.JPanel {
    public FractalPanel() {
        initComponents();
    }


    int depth=0;
    @Override protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(new Color(25,75,170));
        int w=getWidth(), h=getHeight();
        triangle(g,depth,new Point(w/2,16),new Point(16,h-16),new Point(w-16,h-16));
    }
    static Point midpoint(Point a,Point b) { /* TODO */ return new Point(0,0); }
    void triangle(Graphics g,int d,Point a,Point b,Point c) {
        // TODO: base case fill one triangle; else use midpoints and three recursive calls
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
