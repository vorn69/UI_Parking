// UserManagementPanel.java - Fixed version
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.table.*;

public class UserManagementPanel extends JPanel {
    private JTable userTable;
    private DefaultTableModel tableModel;
    private JLabel pageInfoLabel;
    private final Color MAIN_BG = new Color(245, 247, 250);
    private final Color CARD_BG = Color.WHITE;
    private final Color TEXT_BLACK = Color.BLACK;
    private final Color TEXT_WHITE = Color.WHITE;
    private final Color BOTTOM_BG = Color.BLACK;
    private final Color ACCENT_BLUE = new Color(0, 122, 255);
    private final Color ACCENT_GREEN = new Color(52, 199, 89);
    private final Color ACCENT_RED = new Color(255, 59, 48);
    
    public UserManagementPanel() {
        setLayout(new BorderLayout());
        setBackground(MAIN_BG);
        initializePanel();
    }
    
    private void initializePanel() {
        // Title panel
        JPanel titlePanel = new JPanel(new BorderLayout());
        titlePanel.setBackground(MAIN_BG);
        titlePanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 10, 20));
        
        JLabel title = new JLabel("USER MANAGEMENT");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(TEXT_BLACK);
        titlePanel.add(title, BorderLayout.WEST);
        
        add(titlePanel, BorderLayout.NORTH);
        
        // Main content panel
        JPanel contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(MAIN_BG);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 20));
        
        // Search panel
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        searchPanel.setBackground(MAIN_BG);
        searchPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        
        JLabel searchLabel = new JLabel("Search:");
        searchLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        
        JTextField searchField = new JTextField(20);
        searchField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        searchField.setPreferredSize(new Dimension(200, 35));
        
        JButton searchButton = new JButton("Search");
        searchButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        searchButton.setBackground(ACCENT_BLUE);
        searchButton.setForeground(TEXT_WHITE);
        searchButton.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));
        searchButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        searchButton.setFocusPainted(false);
        
        // Action buttons
        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        actionPanel.setBackground(MAIN_BG);
        
        JButton refreshButton = new JButton("↻ Refresh");
        styleButton(refreshButton, ACCENT_BLUE);
        refreshButton.addActionListener(e -> refreshTable());
        
        JButton addUserButton = new JButton("+ Add New User");
        styleButton(addUserButton, ACCENT_GREEN);
        addUserButton.addActionListener(e -> showAddUserDialog());
        
        searchPanel.add(searchLabel);
        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        searchPanel.add(Box.createHorizontalStrut(100)); // Spacer
        actionPanel.add(refreshButton);
        actionPanel.add(addUserButton);
        
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(MAIN_BG);
        topPanel.add(searchPanel, BorderLayout.WEST);
        topPanel.add(actionPanel, BorderLayout.EAST);
        
        contentPanel.add(topPanel, BorderLayout.NORTH);
        
        // Create table with sample data
        createTable();
        JScrollPane scrollPane = new JScrollPane(userTable);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(230, 230, 230), 1));
        contentPanel.add(scrollPane, BorderLayout.CENTER);
        
        // Bottom panel with pagination info
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBackground(BOTTOM_BG);
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        
        pageInfoLabel = new JLabel("Showing 1 to 5 of 5 entries");
        pageInfoLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        pageInfoLabel.setForeground(TEXT_WHITE);
        bottomPanel.add(pageInfoLabel, BorderLayout.WEST);
        
        // Pagination buttons
        JPanel paginationPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 5, 0));
        paginationPanel.setBackground(BOTTOM_BG);
        
        JButton prevButton = new JButton("Previous");
        stylePaginationButton(prevButton);
        
        JButton nextButton = new JButton("Next");
        stylePaginationButton(nextButton);
        
        paginationPanel.add(prevButton);
        paginationPanel.add(nextButton);
        bottomPanel.add(paginationPanel, BorderLayout.EAST);
        
        add(contentPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
    }
    
    private void createTable() {
        // Column names
        String[] columns = {
            "Avatar", "Fullname", "Username", "Password", 
            "Contact", "Email", "Barangay", "User Category", "Status"
        };
        
        // Sample data
        Object[][] data = {
            {"👤", "John Doe", "johndoe", "••••••••", "09123456789", "john@email.com", "Barangay 1", "Admin", "Active"},
            {"👤", "Jane Smith", "janesmith", "••••••••", "09198765432", "jane@email.com", "Barangay 2", "User", "Active"},
            {"👤", "Bob Johnson", "bobj", "••••••••", "09223344556", "bob@email.com", "Barangay 3", "User", "Inactive"},
            {"👤", "Alice Brown", "aliceb", "••••••••", "09334455667", "alice@email.com", "Barangay 4", "Operator", "Active"},
            {"👤", "Charlie Wilson", "charliew", "••••••••", "09445566778", "charlie@email.com", "Barangay 5", "Viewer", "Active"}
        };
        
        // Create table model
        tableModel = new DefaultTableModel(data, columns) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Make all cells non-editable
            }
            
            @Override
            public Class<?> getColumnClass(int columnIndex) {
                return String.class; // All columns contain strings
            }
        };
        
        userTable = new JTable(tableModel);
        userTable.setRowHeight(40);
        userTable.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        userTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        userTable.getTableHeader().setBackground(new Color(240, 240, 240));
        userTable.getTableHeader().setForeground(TEXT_BLACK);
        userTable.getTableHeader().setReorderingAllowed(false);
        
        // Center align for avatar column
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        userTable.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
        
        // Make the table fill the available space
        userTable.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
    }
    
    private void styleButton(JButton button, Color bgColor) {
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setBackground(bgColor);
        button.setForeground(TEXT_WHITE);
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.setFocusPainted(false);
        
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(bgColor.brighter());
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(bgColor);
            }
        });
    }
    
    private void stylePaginationButton(JButton button) {
        button.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        button.setForeground(TEXT_WHITE);
        button.setBackground(new Color(60, 60, 60));
        button.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(new Color(80, 80, 80));
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(new Color(60, 60, 60));
            }
        });
    }
    
    private void showAddUserDialog() {
        JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "Add New User", true);
        dialog.setSize(500, 600);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout());
        
        JPanel contentPanel = new JPanel(new GridBagLayout());
        contentPanel.setBackground(CARD_BG);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridy = 0;
        
        JLabel title = new JLabel("Add New User");
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setForeground(TEXT_BLACK);
        gbc.gridwidth = 2;
        contentPanel.add(title, gbc);
        
        // Create form fields
        String[] labels = {"Fullname:", "Username:", "Password:", "Confirm Password:", 
                          "Contact:", "Email:", "Barangay:", "User Category:", "Status:"};
        
        JTextField[] textFields = new JTextField[labels.length];
        
        for (int i = 0; i < labels.length; i++) {
            gbc.gridwidth = 1;
            gbc.gridy++;
            gbc.gridx = 0;
            
            JLabel label = new JLabel(labels[i]);
            label.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            contentPanel.add(label, gbc);
            
            gbc.gridx = 1;
            
            if (i == 6) { // Barangay combo
                JComboBox<String> combo = new JComboBox<>(new String[]{"Barangay 1", "Barangay 2", "Barangay 3", "Barangay 4", "Barangay 5"});
                combo.setPreferredSize(new Dimension(200, 30));
                contentPanel.add(combo, gbc);
            } else if (i == 7) { // User Category combo
                JComboBox<String> combo = new JComboBox<>(new String[]{"Admin", "User", "Operator", "Viewer"});
                combo.setPreferredSize(new Dimension(200, 30));
                contentPanel.add(combo, gbc);
            } else if (i == 8) { // Status combo
                JComboBox<String> combo = new JComboBox<>(new String[]{"Active", "Inactive", "Pending"});
                combo.setPreferredSize(new Dimension(200, 30));
                contentPanel.add(combo, gbc);
            } else if (i == 2 || i == 3) { // Password fields
                JPasswordField passwordField = new JPasswordField(20);
                passwordField.setPreferredSize(new Dimension(200, 30));
                contentPanel.add(passwordField, gbc);
                textFields[i] = new JTextField(20); // Placeholder
            } else {
                JTextField textField = new JTextField(20);
                textField.setPreferredSize(new Dimension(200, 30));
                contentPanel.add(textField, gbc);
                textFields[i] = textField;
            }
        }
        
        // Buttons
        gbc.gridy++;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        buttonPanel.setBackground(CARD_BG);
        
        JButton cancelButton = new JButton("Cancel");
        cancelButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        cancelButton.setBackground(new Color(200, 200, 200));
        cancelButton.setForeground(TEXT_BLACK);
        cancelButton.setBorder(BorderFactory.createEmptyBorder(10, 25, 10, 25));
        cancelButton.addActionListener(e -> dialog.dispose());
        
        JButton saveButton = new JButton("Save User");
        saveButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        saveButton.setBackground(ACCENT_GREEN);
        saveButton.setForeground(TEXT_WHITE);
        saveButton.setBorder(BorderFactory.createEmptyBorder(10, 25, 10, 25));
        saveButton.addActionListener(e -> {
            // Add sample user
            Object[] newRow = {"👤", "New User", "newuser", "••••••••", "09123456789", 
                              "new@email.com", "Barangay 1", "User", "Active"};
            tableModel.addRow(newRow);
            updatePageInfo();
            dialog.dispose();
            JOptionPane.showMessageDialog(this, "User added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        });
        
        buttonPanel.add(cancelButton);
        buttonPanel.add(saveButton);
        contentPanel.add(buttonPanel, gbc);
        
        dialog.add(contentPanel, BorderLayout.CENTER);
        dialog.setVisible(true);
    }
    
    private void updatePageInfo() {
        int total = tableModel.getRowCount();
        pageInfoLabel.setText("Showing 1 to " + total + " of " + total + " entries");
    }
    
    public void refreshTable() {
        // Simulate refreshing data
        SwingUtilities.invokeLater(() -> {
            updatePageInfo();
            JOptionPane.showMessageDialog(this, 
                "User table refreshed!", 
                "Refresh", 
                JOptionPane.INFORMATION_MESSAGE);
        });
    }
}