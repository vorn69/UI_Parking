// AdminDashboard.java - Fully corrected version
import java.awt.*;
import java.awt.event.*;
import java.text.SimpleDateFormat;
import java.util.*;
import javax.swing.*;

public class AdminDashboard extends JFrame {
    
    // Statistics data
    private int totalBookings = 150;
    private int totalParkingSlots = 53;
    private int totalVehicles = 53;
    private int totalVehicleOwners = 53;
    
    // Dashboard panels
    private JPanel mainPanel;
    private CardLayout cardLayout;
    private Map<String, JPanel> panels;
    private JPanel sidebar;
    
    // Reference to panels
    private BookingPanel bookingPanel;
    private ParkingSlotPanel parkingSlotPanel;
    private PaymentPanel paymentPanel;
    private UserManagementPanel userManagementPanel;
    private UserGroupPanel userGroupPanel;
    private VehiclePanel vehiclePanel;
    
    // Color constants
    private final Color SIDEBAR_BG = new Color(45, 50, 60);
    private final Color HEADER_BG = new Color(35, 40, 50);
    private final Color MAIN_BG = new Color(245, 247, 250);
    private final Color CARD_BG = Color.WHITE;
    private final Color TEXT_WHITE = Color.WHITE;
    private final Color TEXT_BLACK = Color.BLACK;
    private final Color TEXT_GRAY = new Color(120, 120, 120);
    private final Color BOTTOM_BG = Color.BLACK;
    private final Color BOTTOM_TEXT = Color.WHITE;
    private final Color ACCENT_BLUE = new Color(0, 122, 255);
    private final Color ACCENT_GREEN = new Color(52, 199, 89);
    private final Color ACCENT_ORANGE = new Color(255, 149, 0);
    private final Color ACCENT_PURPLE = new Color(175, 82, 222);
    private final Color ACCENT_RED = new Color(255, 59, 48);
    
    public AdminDashboard() {
        initializeFrame();
        createSidebar();
        createMainContent();
        showDashboardPanel();
        
        setVisible(true);
    }
    
    private void initializeFrame() {
        setTitle("Parking Management System - Admin Dashboard");
        setSize(1200, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
    }
    
    private void createSidebar() {
        sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(SIDEBAR_BG);
        sidebar.setPreferredSize(new Dimension(250, getHeight()));
        
        // Sidebar title
        JLabel sidebarTitle = new JLabel("NAVIGATION");
        sidebarTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        sidebarTitle.setForeground(TEXT_WHITE);
        sidebarTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        sidebarTitle.setBorder(BorderFactory.createEmptyBorder(25, 0, 25, 0));
        sidebar.add(sidebarTitle);
        
        // Menu items
        String[] menuItems = {
            "Dashboard", "Booking", "Parking Slot", "Vehicle", 
            "Payment", "User Management", "User Group"
        };
        
        for (String item : menuItems) {
            sidebar.add(createMenuItem(item));
            sidebar.add(Box.createRigidArea(new Dimension(0, 5)));
        }
        
        // Logout button
        sidebar.add(Box.createVerticalGlue());
        JButton logoutButton = createLogoutButton();
        logoutButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        sidebar.add(logoutButton);
        sidebar.add(Box.createRigidArea(new Dimension(0, 25)));
        
        add(sidebar, BorderLayout.WEST);
    }
    
    private JButton createMenuItem(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        button.setForeground(TEXT_WHITE);
        button.setBackground(SIDEBAR_BG);
        button.setBorder(BorderFactory.createEmptyBorder(15, 25, 15, 25));
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setMaximumSize(new Dimension(250, 50));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.setFocusPainted(false);
        
        // Hover effect
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                if (!button.getBackground().equals(ACCENT_BLUE)) {
                    button.setBackground(new Color(60, 65, 75));
                }
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                if (!button.getBackground().equals(ACCENT_BLUE)) {
                    button.setBackground(SIDEBAR_BG);
                }
            }
        });
        
        button.addActionListener(e -> {
            resetButtonColors();
            button.setBackground(ACCENT_BLUE);
            button.setForeground(TEXT_WHITE);
            
            // Switch between panels
            showPanel(text);
        });
        
        return button;
    }
    
    private JButton createLogoutButton() {
        JButton button = new JButton("LOGOUT");
        button.setFont(new Font("Segoe UI", Font.BOLD, 16));
        button.setForeground(TEXT_WHITE);
        button.setBackground(ACCENT_RED);
        button.setBorder(BorderFactory.createEmptyBorder(12, 50, 12, 50));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.setFocusPainted(false);
        
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(new Color(255, 90, 80));
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(ACCENT_RED);
            }
        });
        
        button.addActionListener(e -> {
            int response = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to logout?",
                "Confirm Logout",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
            );
            if (response == JOptionPane.YES_OPTION) {
                dispose();
                showLogin();
            }
        });
        
        return button;
    }
    
    private void showLogin() {
        JPanel loginPanel = new JPanel(new GridBagLayout());
        loginPanel.setBackground(CARD_BG);
        loginPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        JLabel title = new JLabel("Admin Login", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(TEXT_BLACK);
        gbc.gridwidth = 2;
        gbc.gridx = 0;
        gbc.gridy = 0;
        loginPanel.add(title, gbc);
        
        JLabel userLabel = new JLabel("Username:");
        userLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        gbc.gridwidth = 1;
        gbc.gridy = 1;
        loginPanel.add(userLabel, gbc);
        
        JTextField userField = new JTextField(20);
        gbc.gridx = 1;
        loginPanel.add(userField, gbc);
        
        JLabel passLabel = new JLabel("Password:");
        passLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        gbc.gridx = 0;
        gbc.gridy = 2;
        loginPanel.add(passLabel, gbc);
        
        JPasswordField passField = new JPasswordField(20);
        gbc.gridx = 1;
        loginPanel.add(passField, gbc);
        
        int result = JOptionPane.showConfirmDialog(
            null,
            loginPanel,
            "Login",
            JOptionPane.OK_CANCEL_OPTION,
            JOptionPane.PLAIN_MESSAGE
        );
        
        if (result == JOptionPane.OK_OPTION) {
            String username = userField.getText();
            String password = new String(passField.getPassword());
            
            if (username.equals("admin") && password.equals("admin123")) {
                new AdminDashboard();
            } else {
                JOptionPane.showMessageDialog(null, 
                    "Invalid username or password!", 
                    "Login Failed", 
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void resetButtonColors() {
        for (Component comp : sidebar.getComponents()) {
            if (comp instanceof JButton) {
                JButton btn = (JButton) comp;
                if (!btn.getText().equals("LOGOUT")) {
                    btn.setBackground(SIDEBAR_BG);
                    btn.setForeground(TEXT_WHITE);
                }
            }
        }
    }
    
    private void createMainContent() {
        // Header
        JPanel header = createHeader();
        add(header, BorderLayout.NORTH);
        
        // Main content panel
        mainPanel = new JPanel();
        cardLayout = new CardLayout();
        mainPanel.setLayout(cardLayout);
        mainPanel.setBackground(MAIN_BG);
        panels = new HashMap<>();
        
        // Create all panel instances
        bookingPanel = new BookingPanel();
        parkingSlotPanel = new ParkingSlotPanel();
        paymentPanel = new PaymentPanel();
        userManagementPanel = new UserManagementPanel();
        userGroupPanel = new UserGroupPanel();
        
        // Create vehicle panel or placeholder
        try {
            vehiclePanel = new VehiclePanel();
            panels.put("Vehicle", vehiclePanel);
        } catch (Exception e) {
            panels.put("Vehicle", createPlaceholderPanel("Vehicle Management"));
        }
        
        // Add all panels to map
        panels.put("Dashboard", createDashboardPanel());
        panels.put("Booking", bookingPanel);
        panels.put("Parking Slot", parkingSlotPanel);
        panels.put("Payment", paymentPanel);
        panels.put("User Management", userManagementPanel);
        panels.put("User Group", userGroupPanel);
        
        // Add all panels to card layout
        for (Map.Entry<String, JPanel> entry : panels.entrySet()) {
            mainPanel.add(entry.getValue(), entry.getKey());
        }
        
        add(mainPanel, BorderLayout.CENTER);
    }
    
    private JPanel createHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(HEADER_BG);
        header.setPreferredSize(new Dimension(getWidth(), 70));
        header.setBorder(BorderFactory.createEmptyBorder(0, 25, 0, 25));
        
        JLabel title = new JLabel("DASHBOARD");
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(TEXT_WHITE);
        header.add(title, BorderLayout.WEST);
        
        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 0));
        rightPanel.setBackground(HEADER_BG);
        
        String currentDate = new SimpleDateFormat("EEEE, MMMM dd, yyyy").format(new Date());
        JLabel dateLabel = new JLabel(currentDate);
        dateLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        dateLabel.setForeground(new Color(200, 200, 200));
        rightPanel.add(dateLabel);
        
        JButton userButton = new JButton("ADMIN USER ▼");
        userButton.setFont(new Font("Segoe UI", Font.BOLD, 16));
        userButton.setBackground(ACCENT_BLUE);
        userButton.setForeground(TEXT_WHITE);
        userButton.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));
        userButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        userButton.setFocusPainted(false);
        
        userButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                userButton.setBackground(new Color(10, 132, 255));
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                userButton.setBackground(ACCENT_BLUE);
            }
        });
        
        rightPanel.add(userButton);
        header.add(rightPanel, BorderLayout.EAST);
        
        return header;
    }
    
    private JPanel createDashboardPanel() {
        JPanel dashboard = new JPanel(new BorderLayout());
        dashboard.setBackground(MAIN_BG);
        dashboard.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        
        JLabel title = new JLabel("DASHBOARD OVERVIEW");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(TEXT_BLACK);
        title.setBorder(BorderFactory.createEmptyBorder(0, 0, 30, 0));
        dashboard.add(title, BorderLayout.NORTH);
        
        JPanel cardsPanel = new JPanel(new GridLayout(2, 2, 25, 25));
        cardsPanel.setBackground(MAIN_BG);
        
        cardsPanel.add(createStatCard("TOTAL BOOKINGS", totalBookings, ACCENT_BLUE));
        cardsPanel.add(createStatCard("TOTAL PARKING SLOTS", totalParkingSlots, ACCENT_GREEN));
        cardsPanel.add(createStatCard("TOTAL VEHICLES", totalVehicles, ACCENT_ORANGE));
        cardsPanel.add(createStatCard("TOTAL VEHICLE OWNERS", totalVehicleOwners, ACCENT_PURPLE));
        
        dashboard.add(cardsPanel, BorderLayout.CENTER);
        
        // Bottom info panel for dashboard
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBackground(BOTTOM_BG);
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        
        JLabel infoLabel = new JLabel("🔄 System Status: Online | 📊 Data Updated: Today | ⚡ Performance: Excellent");
        infoLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        infoLabel.setForeground(BOTTOM_TEXT);
        bottomPanel.add(infoLabel, BorderLayout.WEST);
        
        JLabel timeLabel = new JLabel("Last refresh: " + new SimpleDateFormat("HH:mm:ss").format(new Date()));
        timeLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        timeLabel.setForeground(new Color(180, 180, 180));
        bottomPanel.add(timeLabel, BorderLayout.EAST);
        
        dashboard.add(bottomPanel, BorderLayout.SOUTH);
        
        return dashboard;
    }
    
    private JPanel createStatCard(String title, int value, Color color) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(CARD_BG);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(230, 230, 230), 1),
            BorderFactory.createEmptyBorder(25, 25, 25, 25)
        ));
        
        JLabel valueLabel = new JLabel(String.valueOf(value), SwingConstants.CENTER);
        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 48));
        valueLabel.setForeground(color);
        card.add(valueLabel, BorderLayout.CENTER);
        
        JPanel titlePanel = new JPanel(new BorderLayout());
        titlePanel.setBackground(CARD_BG);
        titlePanel.setBorder(BorderFactory.createEmptyBorder(15, 0, 0, 0));
        
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        titleLabel.setForeground(TEXT_BLACK);
        titlePanel.add(titleLabel, BorderLayout.WEST);
        
        JButton infoButton = new JButton("More Info →");
        infoButton.setFont(new Font("Segoe UI", Font.BOLD, 12));
        infoButton.setForeground(color);
        infoButton.setBackground(CARD_BG);
        infoButton.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(color, 1),
            BorderFactory.createEmptyBorder(5, 15, 5, 15)
        ));
        infoButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        infoButton.setFocusPainted(false);
        
        infoButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                infoButton.setBackground(color);
                infoButton.setForeground(CARD_BG);
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                infoButton.setBackground(CARD_BG);
                infoButton.setForeground(color);
            }
        });
        
        infoButton.addActionListener(e -> showStatDetails(title, value));
        titlePanel.add(infoButton, BorderLayout.EAST);
        card.add(titlePanel, BorderLayout.SOUTH);
        
        return card;
    }
    
    private void showStatDetails(String title, int value) {
        String details = "";
        switch(title) {
            case "TOTAL BOOKINGS":
                details = "Active: 120\nCompleted: 25\nCancelled: 5";
                break;
            case "TOTAL PARKING SLOTS":
                details = "Available: 15\nOccupied: 38\nReserved: 10";
                break;
            case "TOTAL VEHICLES":
                details = "Cars: 40\nMotorcycles: 10\nTrucks: 3";
                break;
            case "TOTAL VEHICLE OWNERS":
                details = "Active: 50\nInactive: 3\nPending: 0";
                break;
        }
        
        String message = String.format(
            "<html><div style='width:300px; padding:15px;'>" +
            "<h3 style='color:#333; margin-top:0;'>%s Details</h3>" +
            "<hr>" +
            "<p><b>Total:</b> %d</p>" +
            "<p><b>Breakdown:</b></p>" +
            "<div style='background:#f8f9fa; padding:10px; border-radius:5px;'>" +
            "<pre style='margin:0;'>%s</pre>" +
            "</div>" +
            "</div></html>",
            title, value, details
        );
        
        JOptionPane.showMessageDialog(this, message, title + " Information", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private JPanel createPlaceholderPanel(String title) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(MAIN_BG);
        
        JLabel label = new JLabel(title, SwingConstants.CENTER);
        label.setFont(new Font("Segoe UI", Font.BOLD, 32));
        label.setForeground(TEXT_GRAY);
        
        // Bottom panel for placeholder
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBackground(BOTTOM_BG);
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        
        JLabel infoLabel = new JLabel("🔧 Module under construction | 🚧 Coming soon");
        infoLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        infoLabel.setForeground(BOTTOM_TEXT);
        bottomPanel.add(infoLabel, BorderLayout.CENTER);
        
        panel.add(label, BorderLayout.CENTER);
        panel.add(bottomPanel, BorderLayout.SOUTH);
        return panel;
    }
    
    private void showDashboardPanel() {
        cardLayout.show(mainPanel, "Dashboard");
    }
    
    private void showPanel(String panelName) {
        if (panels.containsKey(panelName)) {
            cardLayout.show(mainPanel, panelName);
        }
    }
    
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }   
        
        SwingUtilities.invokeLater(() -> new AdminDashboard());
    }
}

// VehiclePanel.java - Simple placeholder if missing
class VehiclePanel extends JPanel {
    public VehiclePanel() {
        setBackground(new Color(245, 247, 250));
        setLayout(new BorderLayout());
        
        JLabel title = new JLabel("Vehicle Management", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(Color.BLACK);
        title.setBorder(BorderFactory.createEmptyBorder(30, 0, 30, 0));
        add(title, BorderLayout.CENTER);
        
        // Bottom panel
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBackground(Color.BLACK);
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        
        JLabel infoLabel = new JLabel("🚗 Vehicle Management System | 📊 Track all registered vehicles");
        infoLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        infoLabel.setForeground(Color.WHITE);
        bottomPanel.add(infoLabel, BorderLayout.CENTER);
        
        add(bottomPanel, BorderLayout.SOUTH);
    }
}