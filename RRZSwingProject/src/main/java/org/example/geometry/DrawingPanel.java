package org.example.geometry;

import javax.swing.JPanel;
import javax.swing.JButton;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.AffineTransform;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.List;

public class DrawingPanel extends JPanel implements MouseListener, MouseMotionListener, MouseWheelListener {

    private List<Item> items = new ArrayList<>();

    private String activeAction = "SELECT"; // Može biti: SELECT, MOVE, RESIZE, ZOOM

    // Za Move/Resize logiku
    private Item selectedItem = null;
    private Point lastMousePos = null;

    // Za Zoom logiku
    private double scaleFactor = 1.0;
    private AffineTransform currentTransform = new AffineTransform();

    private static final double MAX_ZOOM = 3.0;
    private static final double MIN_ZOOM = 0.5;
    private static final double ZOOM_INCREMENT = 0.1;

    public DrawingPanel() {
        setBackground(Color.LIGHT_GRAY);
        addMouseListener(this);
        addMouseMotionListener(this);
        addMouseWheelListener(this);

        items.add(new Item(100, 100, 50, 80));
        items.add(new Item(250, 150, 100, 50));

        addRotationButtons();
    }

    private void addRotationButtons() {
        setLayout(new FlowLayout(FlowLayout.LEFT));

        JButton rotateLeft = new JButton("Rotate -90°");
        rotateLeft.addActionListener(e -> rotateSelected(false));
        add(rotateLeft);

        JButton rotateRight = new JButton("Rotate +90°");
        rotateRight.addActionListener(e -> rotateSelected(true));
        add(rotateRight);
    }

    private void rotateSelected(boolean clockwise) {
        if (selectedItem != null) {
            selectedItem.rotate90(clockwise);
            repaint();
        }
    }

    // Metoda za setovanje aktivne akcije
    public void setActiveAction(String action) {
        this.activeAction = action;
        // Osvežavanje izabranog elementa pri promeni alata
        if (selectedItem != null && !action.equals("RESIZE") && !action.equals("MOVE")) {
            selectedItem.setSelected(false);
            selectedItem = null;
        }
    }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setTransform(currentTransform);
        for (Item item : items) {
            item.draw(g2d);
        }
    }

    // Pomoćna metoda za transformaciju tačke miša (zbog zumiranja)
    private Point transformPoint(Point p) {
        try {
            AffineTransform inverseTransform = currentTransform.createInverse();
            Point2D.Double src = new Point2D.Double(p.x, p.y);
            Point2D.Double dest = new Point2D.Double();
            inverseTransform.transform(src, dest);
            return new Point((int) dest.x, (int) dest.y);
        } catch (Exception e) {
            return p;
        }
    }

    // --- Implementacija miša: Direktno grananje na osnovu activeAction ---

    @Override
    public void mouseClicked(MouseEvent e) {
        if (activeAction.equals("SELECT")) {
            // Logika selektovanja
            if (selectedItem != null) {
                selectedItem.setSelected(false);
                selectedItem = null;
            }
            // Provera da li je kliknut element
            for (int i = items.size() - 1; i >= 0; i--) {
                Item item = items.get(i);
                Point transformedPoint = transformPoint(e.getPoint());

                AffineTransform rot = AffineTransform.getRotateInstance(item.getRotationAngle(), item.getX() + item.getWidth() / 2, item.getY() + item.getHeight() / 2);
                if (rot.createTransformedShape(new Rectangle(item.getX(), item.getY(), item.getWidth(), item.getHeight())).contains(transformedPoint)) {

                    selectedItem = item;
                    selectedItem.setSelected(true);
                    break;
                }
            }
        }
        repaint();
    }

    @Override
    public void mousePressed(MouseEvent e) {
        // lastMousePos se koristi za praćenje početka drage (move/resize)
        lastMousePos = transformPoint(e.getPoint());
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        if (selectedItem == null || lastMousePos == null) return;

        Point currentPos = transformPoint(e.getPoint());
        int dx = currentPos.x - lastMousePos.x;
        int dy = currentPos.y - lastMousePos.y;

        // Logika za Pomeranje (Move)
        if (activeAction.equals("MOVE")) {
            selectedItem.move(dx, dy);
        }
        // Logika za Promenu dimenzija (Resize)
        else if (activeAction.equals("RESIZE")) {
            selectedItem.setDimensions(dx, dy);
        }

        lastMousePos = currentPos;
        repaint();
    }

    // Implementacija Zumiranja (Zoom)
    @Override
    public void mouseWheelMoved(MouseWheelEvent e) {
        if (!activeAction.equals("ZOOM")) return; // Zumiranje radi samo kada je aktivirana ZOOM akcija

        int rotation = e.getWheelRotation();

        if (rotation < 0 && scaleFactor < MAX_ZOOM) {
            scaleFactor += ZOOM_INCREMENT;
        } else if (rotation > 0 && scaleFactor > MIN_ZOOM) {
            scaleFactor -= ZOOM_INCREMENT;
        }

        // Ažuriranje matrice transformacije
        currentTransform = new AffineTransform();
        currentTransform.scale(scaleFactor, scaleFactor);

        repaint();
    }

    // ... (Ostale prazne metode za MouseListener) ...
    @Override public void mouseReleased(MouseEvent e) { lastMousePos = null; }
    @Override public void mouseEntered(MouseEvent e) {}
    @Override public void mouseExited(MouseEvent e) {}
    @Override public void mouseMoved(MouseEvent e) {}
}