package org.example.geometry;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JButton;
import java.awt.BorderLayout;
import java.awt.Dimension;

public class MainFrame extends JFrame {

    public MainFrame() {
        setTitle("Geometrijske transformacija");
        setSize(new Dimension(1000, 700));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        DrawingPanel drawingPanel = new DrawingPanel();
        add(drawingPanel, BorderLayout.CENTER);
        add(createToolbar(drawingPanel), BorderLayout.NORTH);
    }

    private JPanel createToolbar(DrawingPanel panel) {
        JPanel toolbar = new JPanel();

        JButton selectBtn = new JButton("Select");
        selectBtn.addActionListener(e -> panel.setActiveAction("SELECT"));
        toolbar.add(selectBtn);

        JButton moveBtn = new JButton("Move");
        moveBtn.addActionListener(e -> panel.setActiveAction("MOVE"));
        toolbar.add(moveBtn);

        JButton resizeBtn = new JButton("Resize");
        resizeBtn.addActionListener(e -> panel.setActiveAction("RESIZE"));
        toolbar.add(resizeBtn);

        JButton zoomBtn = new JButton("Zoom (Scroll)");
        zoomBtn.addActionListener(e -> panel.setActiveAction("ZOOM"));
        toolbar.add(zoomBtn);

        return toolbar;
    }
}
