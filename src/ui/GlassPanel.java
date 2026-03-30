package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

public class GlassPanel extends JPanel {
    private int cornerRadius;
    private Color glassColor;
    private Color borderColor;

    public GlassPanel(int cornerRadius, int alpha) {
        this.cornerRadius = cornerRadius;
        // Semi-transparent frosted white/dark glass
        this.glassColor = new Color(255, 255, 255, alpha); 
        this.borderColor = new Color(255, 255, 255, alpha + 30);
        setOpaque(false);
    }
    
    // For overriding the glass tint on hover
    public void setGlassAlpha(int alpha) {
        this.glassColor = new Color(255, 255, 255, alpha);
        this.borderColor = new Color(255, 255, 255, alpha + 30);
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int width = getWidth();
        int height = getHeight();

        // Fill the body with transparent color to mimic glass
        g2.setColor(glassColor);
        g2.fill(new RoundRectangle2D.Float(0, 0, width, height, cornerRadius, cornerRadius));

        // Draw a light translucent border mimicking frosted edge highlights
        g2.setColor(borderColor);
        g2.setStroke(new BasicStroke(1.5f));
        g2.draw(new RoundRectangle2D.Float(1, 1, width - 2, height - 2, cornerRadius, cornerRadius));

        g2.dispose();
        super.paintComponent(g);
    }
}
