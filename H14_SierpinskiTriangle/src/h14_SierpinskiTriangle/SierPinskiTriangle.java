/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package h14_SierpinskiTriangle;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Polygon;

/**
 *
 * @author Darius
 */
public class SierPinskiTriangle {

    private int drawnTriangles;
    private int calculatedTriangles;

    public void draw(Graphics g, int depth, double x, double y, double size) {
        drawnTriangles = 0;
        calculatedTriangles = countTriangles(depth);
        drawTriangle(g, depth, x, y, size);
    }

    private void drawTriangle(Graphics g, int depth, double x, double y, double size) {
        double height = size * Math.sqrt(3) / 2;
        if (depth == 0) {
            Polygon triangle = new Polygon();
            
            triangle.addPoint((int) Math.round(x), (int) Math.round(y + height));
            triangle.addPoint((int) Math.round(x + size / 2), (int) Math.round(y));
            triangle.addPoint((int) Math.round(x + size), (int) Math.round(y + height));
            
            int red = random(0, 255);
            int green = random(0, 255);
            int blue = random(0, 255);
            
            g.setColor(new Color(red, green, blue));
            g.fillPolygon(triangle);
            
            drawnTriangles++;
        } else {
            drawTriangle(g, depth - 1, x + size / 4, y, size / 2);
            drawTriangle(g, depth - 1, x, y + height / 2, size / 2);
            drawTriangle(g, depth - 1, x + size / 2, y + height / 2, size / 2);
        }
    }

    private int random(int min, int max) {
        return (int) (Math.random() * (max - min + 1)) + min;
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
