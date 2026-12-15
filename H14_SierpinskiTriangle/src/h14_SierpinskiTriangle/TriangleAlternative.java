package h14_SierpinskiTriangle;

import java.awt.Color;
import java.awt.Graphics;

// Easier alternative based on Maurice's approach. Currently not used by DrawPanel.
public class TriangleAlternative {

    public void draw(Graphics g, int aX, int aY, int bX, int bY,
            int cX, int cY, int depth) {
        if (depth == 0) {
            int[] xPoints = {aX, bX, cX};
            int[] yPoints = {aY, bY, cY};
            g.setColor(Color.BLUE);
            g.fillPolygon(xPoints, yPoints, 3);
        } else {
            int dX = (aX + bX) / 2;
            int dY = (aY + bY) / 2;
            int eX = (aX + cX) / 2;
            int eY = (aY + cY) / 2;
            int fX = (bX + cX) / 2;
            int fY = (bY + cY) / 2;

            draw(g, dX, dY, bX, bY, fX, fY, depth - 1);
            draw(g, fX, fY, cX, cY, eX, eY, depth - 1);
            draw(g, eX, eY, aX, aY, dX, dY, depth - 1);
        }
    }
}
