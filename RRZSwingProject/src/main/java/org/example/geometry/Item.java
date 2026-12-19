package org.example.geometry;

import lombok.Getter;
import lombok.Setter;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;
import java.awt.geom.Rectangle2D;

@Getter
@Setter
public class Item {
    private int x, y, width, height;
    private double rotationAngle = 0; // Ugao rotacije u radijanima
    private boolean isSelected = false;

    public Item(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    // Simulacija Prototype.clone()
    public Item clone() {
        return new Item(this.x, this.y, this.width, this.height);
    }

    // Metoda za promenu dimenzija (Resize)
    public void setDimensions(int dx, int dy) {
        this.width = Math.max(10, this.width + dx); // Minimalna širina 10
        this.height = Math.max(10, this.height + dy); // Minimalna visina 10
    }

    // Metoda za pomeranje (Move)
    public void move(int dx, int dy) {
        this.x += dx;
        this.y += dy;
    }

    // Metoda za rotaciju za fiksni ugao (Rotate)
    public void rotate90(boolean clockwise) {
        double angle = Math.toRadians(clockwise ? 90 : -90);
        rotationAngle += angle;
    }

    // Metoda za crtanje elementa (simulira Painter)
    public void draw(Graphics2D g2d) {
        g2d.setColor(isSelected ? Color.MAGENTA : Color.BLUE);

        // 1. Primena Rotacije
        AffineTransform oldTransform = g2d.getTransform();

        int centerX = x + width / 2; // Izračunavanje centra
        int centerY = y + height / 2;

        g2d.rotate(rotationAngle, centerX, centerY);

        // 2. Crtanje
        g2d.fill(new Rectangle2D.Double(x, y, width, height));

        // Vraćanje stare transformacije
        g2d.setTransform(oldTransform);
    }

    // Getteri i Setteri... (x, y, isSelected)
    public int getX() { return x; }
    public int getY() { return y; }
    public boolean isSelected() { return isSelected; }
    public void setSelected(boolean selected) { this.isSelected = selected; }
    public void setX(int x) { this.x = x; }
    public void setY(int y) { this.y = y; }
}