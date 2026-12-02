/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package h14_SierpinskiTriangle;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Polygon;
import java.awt.Point;
import java.util.ArrayList;

/**
 *
 * @author Darius
 */
public class SierPinskiTriangle {

    private int drawnTriangles;
    private int calculatedTriangles;
    private ArrayList<Polygon> whiteTriangles = new ArrayList<>();

    public void draw(Graphics2D g2, int depth, double x, double y, double size) {
        double height = size * Math.sqrt(3) / 2;

        Point top = new Point((int) Math.round(x + size / 2), (int) Math.round(y));
        Point left = new Point((int) Math.round(x), (int) Math.round(y + height));
        Point right = new Point((int) Math.round(x + size), (int) Math.round(y + height));

        Polygon outer = new Polygon();
        outer.addPoint(top.x, top.y);
        outer.addPoint(left.x, left.y);
        outer.addPoint(right.x, right.y);
        g2.setColor(Color.BLUE);
        g2.fillPolygon(outer);

        calculatedTriangles = countTriangles(depth);
        drawnTriangles = 1;
        whiteTriangles = createWhiteTriangles(depth, top, left, right);

        g2.setColor(Color.WHITE);
        for (int i = 0; i < whiteTriangles.size(); i++) {
            Polygon inner = whiteTriangles.get(i);
            g2.fillPolygon(inner);
            // One blue triangle becomes three, so the count increases by two.
            drawnTriangles = drawnTriangles + 2;
        }
    }

    private ArrayList<Polygon> createWhiteTriangles(int depth, Point top, Point left, Point right) {
        ArrayList<Polygon> result = new ArrayList<>();
        if (depth != 0) {
            Point leftMiddle = new Point((top.x + left.x) / 2, (top.y + left.y) / 2);
            Point rightMiddle = new Point((top.x + right.x) / 2, (top.y + right.y) / 2);
            Point bottomMiddle = new Point((left.x + right.x) / 2, (left.y + right.y) / 2);

            Polygon inner = new Polygon();
            inner.addPoint(leftMiddle.x, leftMiddle.y);
            inner.addPoint(rightMiddle.x, rightMiddle.y);
            inner.addPoint(bottomMiddle.x, bottomMiddle.y);
            result.add(inner);

            result.addAll(createWhiteTriangles(depth - 1, top, leftMiddle, rightMiddle));
            result.addAll(createWhiteTriangles(depth - 1, leftMiddle, left, bottomMiddle));
            result.addAll(createWhiteTriangles(depth - 1, rightMiddle, bottomMiddle, right));
        }
        return result;
    }

    public int getCalculatedTriangles() {
        return calculatedTriangles;
    }

    public int countTriangles(int depth) {
        if (depth == 0) {
            return 1;
        }
        return 3 * countTriangles(depth - 1);
    }

    public int getDrawnTriangles() {
        return drawnTriangles;
    }
}
