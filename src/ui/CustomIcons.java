package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.Area;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Rectangle2D;

public class CustomIcons {
    
    public static Icon getPersonIcon(int width, int height, Color color) {
        return new Icon() {
            @Override
            public void paintIcon(Component c, Graphics g, int x, int y) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(color);
                
                // Head
                int headSize = width / 2;
                g2.fillOval(x + width/4, y, headSize, headSize);
                
                // Body
                Area body = new Area(new Ellipse2D.Double(x, y + headSize, width, height));
                Area flatBottom = new Area(new Rectangle2D.Double(x, y + height - 2, width, height));
                body.subtract(flatBottom); // Cut off the bottom
                g2.fill(body);
                
                g2.dispose();
            }

            @Override
            public int getIconWidth() { return width; }

            @Override
            public int getIconHeight() { return height; }
        };
    }

    public static Icon getGearIcon(int width, int height, Color color) {
        return new Icon() {
            @Override
            public void paintIcon(Component c, Graphics g, int x, int y) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(color);

                int cx = x + width/2;
                int cy = y + height/2;
                int rOut = width/2;
                int rIn = width/4;

                // Draw gear teeth and center
                for(int i=0; i<8; i++) {
                    double angle = i * Math.PI / 4;
                    int tx = (int)(cx + Math.cos(angle) * rOut);
                    int ty = (int)(cy + Math.sin(angle) * rOut);
                    g2.setStroke(new BasicStroke(3));
                    g2.drawLine(cx, cy, tx, ty);
                }
                
                g2.fillOval(cx - width/3, cy - height/3, (width*2)/3, (height*2)/3);
                
                // Inner hole
                g2.setComposite(AlphaComposite.Clear);
                g2.fillOval(cx - rIn/2, cy - rIn/2, rIn, rIn);

                g2.dispose();
            }

            @Override
            public int getIconWidth() { return width; }

            @Override
            public int getIconHeight() { return height; }
        };
    }
}
