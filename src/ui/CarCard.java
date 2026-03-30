package ui;

import models.Car;

import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class CarCard extends GlassPanel {
    private Car car;

    // Dark Theme Colors
    private final Color CARD_BG = new Color(26, 26, 26);
    private final Color TEXT_LIGHT = new Color(241, 245, 249);
    private final Color TEXT_MUTED = new Color(148, 163, 184);
    private final Color ACCENT_COLOR = new Color(139, 92, 246); // Neon Purple
    
    private final Font FONT_TITLE = new Font("Segoe UI", Font.BOLD, 18);
    private final Font FONT_SUBTITLE = new Font("Segoe UI", Font.PLAIN, 12);
    private final Font FONT_PRICE = new Font("Segoe UI", Font.BOLD, 22);
    private final Font FONT_SMALL = new Font("Segoe UI", Font.PLAIN, 11);

    public CarCard(Car car, ActionListener onRentClicked) {
        // Init GlassPanel with 25 corner radius and super subtle Alpha (12 out of 255)
        super(25, 12);
        this.car = car;
        
        setLayout(new BorderLayout());
        setBorder(new EmptyBorder(15, 15, 15, 15));
        setPreferredSize(new Dimension(300, 380));

        // Hover Effect Details (Liquid Glass brighten)
        addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                setGlassAlpha(25); // Slightly brighter glass on hover
                setCursor(new Cursor(Cursor.HAND_CURSOR));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                setGlassAlpha(12); // Return to default
                setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
            }
        });

        // Top Section: Title and Subtitle
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setOpaque(false);
        
        JLabel lblTitle = new JLabel(car.getMake() + " " + car.getModel());
        lblTitle.setFont(FONT_TITLE);
        lblTitle.setForeground(TEXT_LIGHT);
        
        JLabel lblSubtitle = new JLabel("OR SIMILAR " + car.getCarType().toUpperCase());
        lblSubtitle.setFont(FONT_SUBTITLE);
        lblSubtitle.setForeground(TEXT_MUTED);
        
        topPanel.add(lblTitle, BorderLayout.NORTH);
        topPanel.add(lblSubtitle, BorderLayout.SOUTH);
        add(topPanel, BorderLayout.NORTH);

        // Middle Section: Image
        JPanel imagePanel = new JPanel(new BorderLayout());
        imagePanel.setOpaque(false);
        imagePanel.setBorder(new EmptyBorder(10, 0, 10, 0));
        
        try {
            File imgFile = new File(car.getImagePath());
            if (!imgFile.exists()) {
                // Try alternate path relative to project root just in case
                imgFile = new File(System.getProperty("user.dir"), car.getImagePath());
            }
            if (!imgFile.exists()) {
                // Try from resources directly
                imgFile = new File("resources/images/" + imgFile.getName());
            }
            if (!imgFile.exists()) {
                // Absolute fallback just for this environment if possible
                imgFile = new File("C:\\Users\\HomePC\\Desktop\\Carrental\\" + car.getImagePath());
            }
            
            BufferedImage img = ImageIO.read(imgFile);
            if (img != null) {
                // Maintain aspect ratio instead of stretching
                int originalWidth = img.getWidth();
                int originalHeight = img.getHeight();
                int boundWidth = 260;
                int boundHeight = 140;
                int newWidth = originalWidth;
                int newHeight = originalHeight;

                if (originalWidth > boundWidth) {
                    newWidth = boundWidth;
                    newHeight = (newWidth * originalHeight) / originalWidth;
                }
                if (newHeight > boundHeight) {
                    newHeight = boundHeight;
                    newWidth = (newHeight * originalWidth) / originalHeight;
                }

                Image scaledImg = img.getScaledInstance(newWidth, newHeight, Image.SCALE_SMOOTH);
                JLabel lblImage = new JLabel(new ImageIcon(scaledImg));
                imagePanel.add(lblImage, BorderLayout.CENTER);
            } else {
                throw new IOException("Image null");
            }
        } catch (Exception e) {
            // Placeholder if image not found
            JLabel lblImage = new JLabel("<html><div style='text-align: center; color: #EF4444;'>" + 
                                         "Image Cannot Be Loaded<br/>" + car.getImagePath() + "</div></html>", 
                                         SwingConstants.CENTER);
            imagePanel.add(lblImage, BorderLayout.CENTER);
        }
        add(imagePanel, BorderLayout.CENTER);

        // Bottom Section: Details and Button
        JPanel bottomPanel = new JPanel(new BorderLayout(0, 15));
        bottomPanel.setOpaque(false);

        // Price and Specs
        JPanel infoPanel = new JPanel(new GridLayout(2, 1, 0, 5));
        infoPanel.setOpaque(false);
        
        JLabel lblPrice = new JLabel(String.format("$%.2f", car.getBasePricePerDay()) + " / day");
        lblPrice.setFont(FONT_PRICE);
        lblPrice.setForeground(TEXT_LIGHT);
        
        JPanel specsPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 0));
        specsPanel.setOpaque(false);
        
        JLabel lblSeats = new JLabel("  " + car.getSeats());
        lblSeats.setIcon(CustomIcons.getPersonIcon(10, 10, TEXT_MUTED));
        lblSeats.setFont(FONT_SMALL);
        lblSeats.setForeground(TEXT_MUTED);
        
        JLabel lblTrans = new JLabel("  " + car.getTransmission());
        lblTrans.setIcon(CustomIcons.getGearIcon(12, 12, TEXT_MUTED));
        lblTrans.setFont(FONT_SMALL);
        lblTrans.setForeground(TEXT_MUTED);
        
        specsPanel.add(lblSeats);
        specsPanel.add(lblTrans);
        
        infoPanel.add(lblPrice);
        infoPanel.add(specsPanel);
        
        // Button
        RoundedButton btnRent = new RoundedButton("Rent Now", ACCENT_COLOR, new Color(124, 58, 237), 10);
        btnRent.setPreferredSize(new Dimension(80, 40));
        btnRent.addActionListener(onRentClicked);

        bottomPanel.add(infoPanel, BorderLayout.CENTER);
        bottomPanel.add(btnRent, BorderLayout.SOUTH);

        add(bottomPanel, BorderLayout.SOUTH);
    }
}
