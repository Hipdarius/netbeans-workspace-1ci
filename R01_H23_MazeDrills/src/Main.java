import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;

public class Main extends javax.swing.JFrame {
    public Main() {
        initComponents();
    }

    private ArrayList<ArrayList<Point>> routes = new ArrayList<>();
    private int index;

    private void reset() {
        routes.clear();
        board.route = new ArrayList<>();
        index = 0;
        statusLabel.setText("Ready");
        board.repaint();
    }

    private void build(int rows, int cols) {
        board.maze = new Maze(rows, cols);
        reset();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().setVisible(true));
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("SCIPR   /   01   Maze routes");
        singleButton = new javax.swing.JButton();
        singleButton.setText("1 x 1");
        singleButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                singleButtonActionPerformed(evt);
            }
        });
        smallButton = new javax.swing.JButton();
        smallButton.setText("2 x 2");
        smallButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                smallButtonActionPerformed(evt);
            }
        });
        openButton = new javax.swing.JButton();
        openButton.setText("3 x 3");
        openButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                openButtonActionPerformed(evt);
            }
        });
        junctionButton = new javax.swing.JButton();
        junctionButton.setText("Two routes");
        junctionButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                junctionButtonActionPerformed(evt);
            }
        });
        largeButton = new javax.swing.JButton();
        largeButton.setText("4 x 5");
        largeButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                largeButtonActionPerformed(evt);
            }
        });
        board = new MazePanel();
        board.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                boardMousePressed(evt);
            }
        });
        solveButton = new javax.swing.JButton();
        solveButton.setText("Solve");
        solveButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                solveButtonActionPerformed(evt);
            }
        });
        nextButton = new javax.swing.JButton();
        nextButton.setText("Next route");
        nextButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                nextButtonActionPerformed(evt);
            }
        });
        statusLabel = new javax.swing.JLabel();
        statusLabel.setText("Ready");
        hintLabel = new javax.swing.JLabel();
        hintLabel.setText("Left click adds a wall. Right click clears it.");
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                .addComponent(singleButton, -2, -2, -2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(smallButton, -2, -2, -2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(openButton, -2, -2, -2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(junctionButton, -2, -2, -2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(largeButton, -2, -2, -2))
                .addGroup(layout.createSequentialGroup()
                .addComponent(board, 0, 540, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup()
                .addComponent(solveButton, -2, -2, -2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(nextButton, -2, -2, -2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(statusLabel, 0, 385, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup()
                .addComponent(hintLabel, 0, 540, Short.MAX_VALUE)))
                .addContainerGap()));
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                .addComponent(singleButton, -2, -2, -2)
                .addComponent(smallButton, -2, -2, -2)
                .addComponent(openButton, -2, -2, -2)
                .addComponent(junctionButton, -2, -2, -2)
                .addComponent(largeButton, -2, -2, -2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                .addComponent(board, 0, 390, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                .addComponent(solveButton, -2, -2, -2)
                .addComponent(nextButton, -2, -2, -2)
                .addComponent(statusLabel, -2, -2, -2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                .addComponent(hintLabel, -2, -2, -2))
                .addContainerGap()));
        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void singleButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_singleButtonActionPerformed
        build(1,1);
    }//GEN-LAST:event_singleButtonActionPerformed

    private void smallButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_smallButtonActionPerformed
        build(2,2);
    }//GEN-LAST:event_smallButtonActionPerformed

    private void openButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_openButtonActionPerformed
        build(3,3);
    }//GEN-LAST:event_openButtonActionPerformed

    private void junctionButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_junctionButtonActionPerformed
        build(3,3);
        board.maze.setWall(0,2,true);
        board.maze.setWall(2,0,true);
        board.maze.setWall(2,1,true);
    }//GEN-LAST:event_junctionButtonActionPerformed

    private void largeButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_largeButtonActionPerformed
        build(4,5);
    }//GEN-LAST:event_largeButtonActionPerformed

    private void boardMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_boardMousePressed
        int s = board.side();
        int x = evt.getX(), y = evt.getY();
        if (s == 0 || x < 0 || y < 0 || x/s >= board.maze.cols() || y/s >= board.maze.rows()) return;
        if (!SwingUtilities.isLeftMouseButton(evt) && !SwingUtilities.isRightMouseButton(evt)) return;
        board.maze.setWall(y/s, x/s, SwingUtilities.isLeftMouseButton(evt));
        reset();
    }//GEN-LAST:event_boardMousePressed

    private void solveButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_solveButtonActionPerformed
        Maze maze = board.maze;
        boolean found = maze.hasPath(0,0);
        board.route = maze.findOnePath(0,0);
        int count = maze.countPaths(0,0);
        routes = maze.findAllPaths(0,0);
        index = 0;
        statusLabel.setText((found ? "Path" : "Blocked") + "   |   First: " + board.route.size()
                + "   |   Count: " + count + "   |   Saved: " + routes.size());
        board.repaint();
    }//GEN-LAST:event_solveButtonActionPerformed

    private void nextButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nextButtonActionPerformed
        if (routes.isEmpty()) return;
        index = (index + 1) % routes.size();
        board.route = routes.get(index);
        board.repaint();
    }//GEN-LAST:event_nextButtonActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton singleButton;
    private javax.swing.JButton smallButton;
    private javax.swing.JButton openButton;
    private javax.swing.JButton junctionButton;
    private javax.swing.JButton largeButton;
    private MazePanel board;
    private javax.swing.JButton solveButton;
    private javax.swing.JButton nextButton;
    private javax.swing.JLabel statusLabel;
    private javax.swing.JLabel hintLabel;
    // End of variables declaration//GEN-END:variables
}
