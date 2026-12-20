import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;

public class MazePanel extends javax.swing.JPanel {
    public MazePanel() {
        initComponents();
    }

    Maze maze = new Maze(3, 3);
    ArrayList<Point> route = new ArrayList<>();

    int side() {
        return Math.min(getWidth() / maze.cols(), getHeight() / maze.rows());
    }

    @Override protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        int s = side();
        if (s == 0) return;
        for (int r = 0; r < maze.rows(); r++) {
            for (int c = 0; c < maze.cols(); c++) {
                g.setColor(maze.isWall(r,c) ? Color.BLACK : Color.WHITE);
                if (route.contains(new Point(c,r))) g.setColor(Color.ORANGE);
                g.fillRect(c*s,r*s,s,s);
                g.setColor(Color.GRAY);
                g.drawRect(c*s,r*s,s-1,s-1);
            }
        }
        g.setColor(Color.RED);
        for (int i = 1; i < route.size(); i++) {
            Point a = route.get(i-1), b = route.get(i);
            g.drawLine(a.x*s+s/2,a.y*s+s/2,b.x*s+s/2,b.y*s+s/2);
        }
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
