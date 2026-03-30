package ui;

import models.Car;
import models.Customer;
import services.RentalManager;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;

public class Dashboard extends JFrame {
    private RentalManager rentalManager;
    private JPanel mainContentPanel;
    private CardLayout cardLayout;

    // Dark Theme Colors
    private final Color PRIMARY_COLOR = new Color(139, 92, 246);   // Neon Purple Accent
    private final Color PRIMARY_HOVER = new Color(124, 58, 237);   // Darker Purple
    private final Color BG_TOP        = new Color(15, 10, 25);     // Dark gradient start
    private final Color BG_BOTTOM     = new Color(0, 0, 0);        // Deep black end
    private final Color SIDEBAR_COLOR = new Color(8, 8, 12);       // Very Dark Grey
    private final Color TEXT_LIGHT    = new Color(241, 245, 249);  // Slate 50
    private final Color TEXT_MUTED    = new Color(148, 163, 184);  // Slate 400
    private final Color PANEL_BG      = new Color(26, 26, 26);     // Dark Grey
    
    // Form fields input component reference (so we can pre-fill)
    private JTextField txtRentCarId;
    
    // Fonts
    private final Font TITLE_FONT = new Font("Segoe UI", Font.BOLD, 36);
    private final Font HEADER_FONT = new Font("Segoe UI", Font.BOLD, 16);
    private final Font BODY_FONT = new Font("Segoe UI", Font.PLAIN, 14);

    public Dashboard(RentalManager rentalManager) {
        this.rentalManager = rentalManager;

        setTitle("FastRentals - Premium Luxury Fleet");
        setSize(1300, 850);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center on screen
        setLayout(new BorderLayout());

        // Sidebar
        JPanel sidebar = createSidebar();
        add(sidebar, BorderLayout.WEST);

        // Main Content Area
        cardLayout = new CardLayout();
        mainContentPanel = new JPanel(cardLayout) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                GradientPaint gp = new GradientPaint(0, 0, BG_TOP, 0, getHeight(), BG_BOTTOM);
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        mainContentPanel.setOpaque(true);
        
        mainContentPanel.add(createHomePanel(), "HOME");
        mainContentPanel.add(createRentCarPanel(), "RENT");
        mainContentPanel.add(createReturnCarPanel(), "RETURN");

        add(mainContentPanel, BorderLayout.CENTER);

        // Show default view
        cardLayout.show(mainContentPanel, "HOME");
    }

    private JPanel createSidebar() {
        JPanel sidebar = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                g.setColor(SIDEBAR_COLOR);
                g.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setPreferredSize(new Dimension(280, getHeight()));
        sidebar.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, new Color(40, 40, 40)));

        // Logo / Title area
        JLabel lblTitle = new JLabel("FastRentals");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 32));
        lblTitle.setForeground(PRIMARY_COLOR);
        lblTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        lblTitle.setBorder(new EmptyBorder(50, 0, 60, 0));
        sidebar.add(lblTitle);

        // Navigation Buttons
        sidebar.add(createNavButton("Vehicle Fleet", "HOME"));
        sidebar.add(Box.createRigidArea(new Dimension(0, 20)));
        sidebar.add(createNavButton("Rent a Car", "RENT"));
        sidebar.add(Box.createRigidArea(new Dimension(0, 20)));
        sidebar.add(createNavButton("Manage Returns", "RETURN"));

        return sidebar;
    }

    private RoundedButton createNavButton(String text, String cardName) {
        RoundedButton btn = new RoundedButton(text, new Color(20, 20, 25), PRIMARY_HOVER, 12);
        btn.setMaximumSize(new Dimension(220, 55));
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btn.addActionListener((ActionEvent e) -> cardLayout.show(mainContentPanel, cardName));
        return btn;
    }

    private JPanel createHomePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);
        panel.setBorder(new EmptyBorder(50, 60, 50, 60));

        // Header Structure
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setOpaque(false);
        headerPanel.setBorder(new EmptyBorder(0, 0, 40, 0));

        JLabel title = new JLabel("Our Luxury Collection");
        title.setFont(TITLE_FONT);
        title.setForeground(TEXT_LIGHT);
        headerPanel.add(title, BorderLayout.WEST);
        
        JLabel subtitle = new JLabel("Experience the thrill of performance. 4 Vehicles Available.");
        subtitle.setFont(BODY_FONT);
        subtitle.setForeground(TEXT_MUTED);
        headerPanel.add(subtitle, BorderLayout.SOUTH);

        panel.add(headerPanel, BorderLayout.NORTH);

        // Grid of Cars using the new custom WrapLayout
        JPanel gridPanel = new JPanel();
        gridPanel.setOpaque(false);
        gridPanel.setLayout(new WrapLayout(FlowLayout.LEFT, 40, 40));
        
        List<Car> cars = rentalManager.getAvailableCars();
        for (Car car : cars) {
            CarCard card = new CarCard(car, e -> {
                if (txtRentCarId != null) {
                    txtRentCarId.setText(car.getId());
                }
                cardLayout.show(mainContentPanel, "RENT");
            });
            gridPanel.add(card);
        }

        // Scroll pane
        JScrollPane scrollPane = new JScrollPane(gridPanel);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.getVerticalScrollBar().setUnitIncrement(24);
        scrollPane.getVerticalScrollBar().setPreferredSize(new Dimension(0,0)); // Hide scrollbar for a cleaner look
        
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createRentCarPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);
        panel.setBorder(new EmptyBorder(50, 60, 50, 60));

        JLabel title = new JLabel("Experience Luxury - Rent Now");
        title.setFont(TITLE_FONT);
        title.setForeground(TEXT_LIGHT);
        title.setBorder(new EmptyBorder(0, 0, 40, 0));
        panel.add(title, BorderLayout.NORTH);

        GlassPanel formPanel = new GlassPanel(25, 10);
        formPanel.setLayout(new GridBagLayout());
        formPanel.setBorder(new EmptyBorder(50, 50, 50, 50));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.weightx = 1.0;

        txtRentCarId = addFormField(formPanel, "Vehicle ID:", 0, gbc);
        JTextField txtCustomerName = addFormField(formPanel, "Full Name:", 1, gbc);
        JTextField txtPhone = addFormField(formPanel, "Contact Number:", 2, gbc);
        JTextField txtLicense = addFormField(formPanel, "Driving License ID:", 3, gbc);
        JTextField txtDays = addFormField(formPanel, "Duration (Days):", 4, gbc);

        gbc.gridy = 5;
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.EAST;
        RoundedButton btnRent = new RoundedButton("Confirm Booking", PRIMARY_COLOR, PRIMARY_HOVER, 12);
        btnRent.setPreferredSize(new Dimension(200, 55));
        
        btnRent.addActionListener(e -> {
            try {
                String carId = txtRentCarId.getText().trim();
                String name = txtCustomerName.getText().trim();
                String phone = txtPhone.getText().trim();
                String license = txtLicense.getText().trim();
                int days = Integer.parseInt(txtDays.getText().trim());

                if (carId.isEmpty() || name.isEmpty() || phone.isEmpty() || license.isEmpty() || days <= 0) {
                    JOptionPane.showMessageDialog(this, "Please fill all fields.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Car car = rentalManager.getCarById(carId);
                if (car == null) {
                    JOptionPane.showMessageDialog(this, "Vehicle ID not found.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Customer customer = new Customer(phone, name, phone, license);
                boolean success = rentalManager.rentCar(car, customer, days);
                
                if (success) {
                    double cost = car.calculateRentalPrice(days);
                    JOptionPane.showMessageDialog(this, "Luxury Rental Confirmed!\nTotal Cost: $" + String.format("%.2f", cost), "Success", JOptionPane.INFORMATION_MESSAGE);
                    // clear forms and return to home
                    txtRentCarId.setText(""); txtCustomerName.setText(""); txtPhone.setText(""); txtLicense.setText(""); txtDays.setText("");
                    
                    // Refresh Main panel
                    mainContentPanel.add(createHomePanel(), "HOME");
                    cardLayout.show(mainContentPanel, "HOME");

                } else {
                    JOptionPane.showMessageDialog(this, "This vehicle is currently unavailable.", "Error", JOptionPane.ERROR_MESSAGE);
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid entry for duration.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        formPanel.add(btnRent, gbc);

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setOpaque(false);
        wrapper.add(formPanel, BorderLayout.NORTH);
        
        panel.add(wrapper, BorderLayout.CENTER);
        return panel;
    }

    private JPanel createReturnCarPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);
        panel.setBorder(new EmptyBorder(50, 60, 50, 60));

        JLabel title = new JLabel("Manage Returns");
        title.setFont(TITLE_FONT);
        title.setForeground(TEXT_LIGHT);
        title.setBorder(new EmptyBorder(0, 0, 40, 0));
        panel.add(title, BorderLayout.NORTH);

        GlassPanel formPanel = new GlassPanel(25, 10);
        formPanel.setLayout(new GridBagLayout());
        formPanel.setBorder(new EmptyBorder(50, 50, 50, 50));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.weightx = 1.0;

        JTextField txtCarId = addFormField(formPanel, "Vehicle ID:", 0, gbc);
        JTextField txtLicense = addFormField(formPanel, "Driving License Num (Auth):", 1, gbc);
        JTextField txtActualDays = addFormField(formPanel, "Actual Days Kept:", 2, gbc);

        gbc.gridy = 3;
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.EAST;
        RoundedButton btnReturn = new RoundedButton("Generate Final Invoice", PRIMARY_COLOR, PRIMARY_HOVER, 12);
        btnReturn.setPreferredSize(new Dimension(220, 55));
        
        btnReturn.addActionListener(e -> {
            try {
                String carId = txtCarId.getText().trim();
                String license = txtLicense.getText().trim();

                if (carId.isEmpty() || license.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Please enter both Vehicle ID and License Number.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                int actualDays = Integer.parseInt(txtActualDays.getText().trim());
                if (actualDays <= 0) {
                    JOptionPane.showMessageDialog(this, "Actual days kept must be at least 1.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                String invoice = rentalManager.returnCar(carId, license, actualDays);
                
                if (invoice != null) {
                    // Show realistic receipt using monospaced font
                    JTextArea txtInvoice = new JTextArea(invoice);
                    txtInvoice.setFont(new Font("Consolas", Font.PLAIN, 14));
                    txtInvoice.setBackground(PANEL_BG);
                    txtInvoice.setForeground(TEXT_LIGHT);
                    txtInvoice.setBorder(new EmptyBorder(10, 10, 10, 10));
                    txtInvoice.setEditable(false);
                    
                    JOptionPane.showMessageDialog(this, txtInvoice, "Checkout Complete", JOptionPane.PLAIN_MESSAGE);
                    
                    txtCarId.setText("");
                    txtLicense.setText("");
                    txtActualDays.setText("");
                    
                    mainContentPanel.add(createHomePanel(), "HOME");
                    cardLayout.show(mainContentPanel, "HOME");
                } else {
                    JOptionPane.showMessageDialog(this, "Authentication Failed. Please check the Vehicle ID or License Match.", "Security Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid entry for actual days kept. Please enter a valid number.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        formPanel.add(btnReturn, gbc);

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setOpaque(false);
        wrapper.add(formPanel, BorderLayout.NORTH);
        
        panel.add(wrapper, BorderLayout.CENTER);
        return panel;
    }

    private JTextField addFormField(JPanel panel, String labelText, int y, GridBagConstraints gbc) {
        JLabel label = new JLabel(labelText);
        label.setFont(HEADER_FONT);
        label.setForeground(TEXT_MUTED);
        
        gbc.gridx = 0;
        gbc.gridy = y;
        gbc.weightx = 0.3;
        gbc.anchor = GridBagConstraints.WEST;
        panel.add(label, gbc);

        JTextField textField = new JTextField();
        textField.setFont(BODY_FONT);
        textField.setForeground(TEXT_LIGHT);
        textField.setBackground(new Color(40, 40, 40)); 
        textField.setCaretColor(TEXT_LIGHT);
        textField.setPreferredSize(new Dimension(300, 45));
        textField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(60, 60, 60)),
            BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));
        
        gbc.gridx = 1;
        gbc.weightx = 0.7;
        panel.add(textField, gbc);

        return textField;
    }
}
