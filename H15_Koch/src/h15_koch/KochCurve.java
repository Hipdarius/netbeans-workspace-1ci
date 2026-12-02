/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package h15_koch;

import java.awt.Graphics2D;
import java.awt.geom.Line2D;

/**
 *
 * @author Darius
 */
public class KochCurve {

    public void draw(Graphics2D g2, int depth, double x1, double y1, double x2, double y2) {
        if (depth == 0) {
            g2.draw(new Line2D.Double(x1, y1, x2, y2));
        } else {
            double dx = (x2 - x1) / 3;
            double dy = (y2 - y1) / 3;

            // Find the points one third and two thirds along the line.
            double leftX = x1 + dx;
            double leftY = y1 + dy;
            double rightX = x1 + 2 * dx;
            double rightY = y1 + 2 * dy;

            // Find the tip of the equilateral triangle on the middle third.
            double topX = (leftX + rightX) / 2 + dy * Math.sqrt(3) / 2;
            double topY = (leftY + rightY) / 2 - dx * Math.sqrt(3) / 2;

            draw(g2, depth - 1, x1, y1, leftX, leftY);
            draw(g2, depth - 1, leftX, leftY, topX, topY);
            draw(g2, depth - 1, topX, topY, rightX, rightY);
            draw(g2, depth - 1, rightX, rightY, x2, y2);
        }
    }
}
