// ParkingSlotPanel.java - Parking Slot Management with Black Bottom Panel
import java.awt.*;
import java.awt.event.*;
import java.text.SimpleDateFormat;
import java.util.*;
import javax.swing.*;
import javax.swing.table.*;

public class ParkingSlotPanel extends JPanel {
    
    // Color constants
    private final Color MAIN_BG = new Color(245, 247, 250);
    private final Color CARD_BG = Color.WHITE;
    private final Color TEXT_DARK = new Color(50, 50, 50);
    private final Color TEXT_BLACK = Color.BLACK;
    private final Color TEXT_GRAY = new Color(120, 120, 120);
    private final Color ACCENT_GREEN = new Color(52, 199, 89);
    private final Color ACCENT_BLUE = new Color(0, 122, 255);
    private final Color ACCENT_PURPLE = new Color(175, 82, 222);
    private final Color ACCENT_YELLOW = new Color(255, 204, 0);
    private final Color ACCENT_RED = new Color(255, 59, 48);
    private final Color TABLE_HEADER = new Color(60, 64, 72);
    private final Color BOTTOM_BG = Color.BLACK; // Black bottom panel
    private final Color BOTTOM_TEXT = Color.WHITE; // White text on black
    
    // Parking slot data
    private DefaultTableModel slotTableModel;
    private JTable slotTable;
    private Vector<Vector<Object>> slotData;
    
    // UI Components
    private JTextField searchField;
    private JComboBox<String> statusFilter;
    private JLabel infoLabel;
    private JLabel timestampLabel;
    
    public ParkingSlotPanel() {
        setLayout(new BorderLayout(20, 20));
        setBackground(MAIN_BG);
        setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));
        
        initializeSlotData();
        createHeaderPanel();
        createTablePanel();
        createInfoPanel();
        
        refreshTable();
    }
    
    private void initializeSlotData() {
        slotData = new Vector<>();
        
        // Sample data
        addSlot("A-01", "Available");
        addSlot("A-02", "Occupied");
        addSlot("A-03", "Available");
        addSlot("A-04", "Reserved");
        addSlot("B-01", "Available");
        addSlot("B-02", "Occupied");
        addSlot("B-03", "Maintenance");
        addSlot("C-01", "Available");
        addSlot("C-02", "Occupied");
        addSlot("C-03", "Available");
        addSlot("D-01", "Reserved");
        addSlot("D-02", "Occupied");
        addSlot("D-03", "Available");
        addSlot("E-01", "Available");
        addSlot("E-02", "Occupied");
    }
    
    private void addSlot(String slotNo, String status) {
        Vector<Object> row = new Vector<>();
        row.add(slotNo);
        row.add(status);
        slotData.add(row);
    }
    
    private void createHeaderPanel() {
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(MAIN_BG);
        
        JLabel titleLabel = new JLabel("PARKING SLOT MANAGEMENT");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(TEXT_BLACK);
        headerPanel.add(titleLabel, BorderLayout.WEST);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        buttonPanel.setBackground(MAIN_BG);
        
        JButton addButton = createActionButton("+ ADD NEW SLOT", ACCENT_GREEN);
        addButton.addActionListener(e -> showAddSlotDialog());
        buttonPanel.add(addButton);
        
        JButton refreshButton = createActionButton("⟳ REFRESH", ACCENT_BLUE);
        refreshButton.addActionListener(e -> refreshTable());
        buttonPanel.add(refreshButton);
        
        JButton reportButton = createActionButton("📊 GENERATE REPORT", ACCENT_PURPLE);
        reportButton.addActionListener(e -> generateReport());
        buttonPanel.add(reportButton);
        
        headerPanel.add(buttonPanel, BorderLayout.EAST);
        add(headerPanel, BorderLayout.NORTH);
    }
    
    private JButton createActionButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.setFocusPainted(false);
        
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(brighter(color));
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(color);
            }
        });
        
        return button;
    }
    
    private Color brighter(Color color) {
        return new Color(
            Math.min(255, color.getRed() + 30),
            Math.min(255, color.getGreen() + 30),
            Math.min(255, color.getBlue() + 30)
        );
    }
    
    private void createTablePanel() {
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBackground(CARD_BG);
        tablePanel.setBorder(BorderFactory.createLineBorder(new Color(230, 230, 230), 1));
        
        String[] columns = {"Parking Slot No.", "Slot Status"};
        slotTableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        slotTable = new JTable(slotTableModel);
        slotTable.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        slotTable.setRowHeight(40);
        slotTable.setShowGrid(true);
        slotTable.setGridColor(new Color(240, 240, 240));
        slotTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        slotTable.getTableHeader().setBackground(TABLE_HEADER);
        slotTable.getTableHeader().setForeground(Color.WHITE);
        slotTable.getTableHeader().setReorderingAllowed(false);
        
        // Custom renderer for status column
        DefaultTableCellRenderer statusRenderer = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                c.setForeground(TEXT_BLACK);
                
                if (column == 1) { // Status column
                    String status = value.toString();
                    switch (status) {
                        case "Available":
                            c.setBackground(new Color(220, 255, 220));
                            c.setForeground(new Color(0, 150, 0));
                            break;
                        case "Occupied":
                            c.setBackground(new Color(255, 220, 220));
                            c.setForeground(new Color(200, 0, 0));
                            break;
                        case "Reserved":
                            c.setBackground(new Color(255, 255, 200));
                            c.setForeground(new Color(180, 120, 0));
                            break;
                        case "Maintenance":
                            c.setBackground(new Color(220, 230, 255));
                            c.setForeground(new Color(0, 0, 150));
                            break;
                        default:
                            c.setBackground(CARD_BG);
                    }
                } else {
                    c.setBackground(CARD_BG);
                }
                
                if (isSelected) {
                    c.setBackground(new Color(230, 240, 255));
                }
                
                setHorizontalAlignment(JLabel.CENTER);
                return c;
            }
        };
        
        // Apply renderers
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        
        for (int i = 0; i < slotTable.getColumnCount(); i++) {
            if (i == 1) {
                slotTable.getColumnModel().getColumn(i).setCellRenderer(statusRenderer);
            } else {
                slotTable.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
            }
        }
        
        // Set column widths
        slotTable.getColumnModel().getColumn(0).setPreferredWidth(200);
        slotTable.getColumnModel().getColumn(1).setPreferredWidth(200);
        
        JScrollPane scrollPane = new JScrollPane(slotTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        
        // Controls panel
        JPanel controlsPanel = new JPanel(new BorderLayout());
        controlsPanel.setBackground(CARD_BG);
        controlsPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(230, 230, 230)),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        
        // Search panel
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        searchPanel.setBackground(CARD_BG);
        
        JLabel searchLabel = new JLabel("Search:");
        searchLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        searchLabel.setForeground(TEXT_BLACK);
        searchPanel.add(searchLabel);
        
        searchField = new JTextField(20);
        searchField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        searchField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        searchPanel.add(searchField);
        
        JButton searchButton = createSmallButton("🔍 Search", ACCENT_BLUE);
        searchButton.addActionListener(e -> searchSlots(searchField.getText()));
        searchPanel.add(searchButton);
        
        controlsPanel.add(searchPanel, BorderLayout.WEST);
        
        // Filter panel
        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        filterPanel.setBackground(CARD_BG);
        
        JLabel filterLabel = new JLabel("Filter by Status:");
        filterLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        filterLabel.setForeground(TEXT_BLACK);
        filterPanel.add(filterLabel);
        
        String[] statusOptions = {"All", "Available", "Occupied", "Reserved", "Maintenance"};
        statusFilter = new JComboBox<>(statusOptions);
        statusFilter.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        statusFilter.setBackground(Color.WHITE);
        statusFilter.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        statusFilter.addActionListener(e -> filterByStatus((String) statusFilter.getSelectedItem()));
        filterPanel.add(statusFilter);
        
        controlsPanel.add(filterPanel, BorderLayout.EAST);
        
        // Action buttons
        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        actionPanel.setBackground(CARD_BG);
        
        JButton editButton = createSmallButton("✏️ EDIT", ACCENT_YELLOW);
        editButton.addActionListener(e -> editSelectedSlot());
        actionPanel.add(editButton);
        
        JButton deleteButton = createSmallButton("🗑️ DELETE", ACCENT_RED);
        deleteButton.addActionListener(e -> deleteSelectedSlot());
        actionPanel.add(deleteButton);
        
        JButton toggleButton = createSmallButton("🔄 TOGGLE STATUS", ACCENT_BLUE);
        toggleButton.addActionListener(e -> toggleSlotStatus());
        actionPanel.add(toggleButton);
        
        controlsPanel.add(actionPanel, BorderLayout.CENTER);
        
        tablePanel.add(scrollPane, BorderLayout.CENTER);
        tablePanel.add(controlsPanel, BorderLayout.SOUTH);
        add(tablePanel, BorderLayout.CENTER);
    }
    
    private JButton createSmallButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 12));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.setFocusPainted(false);
        
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(brighter(color));
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(color);
            }
        });
        
        return button;
    }
    
    private void createInfoPanel() {
        JPanel infoPanel = new JPanel(new BorderLayout());
        infoPanel.setBackground(BOTTOM_BG); // Black background
        infoPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        
        infoLabel = new JLabel();
        infoLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        infoLabel.setForeground(BOTTOM_TEXT); // White text
        infoPanel.add(infoLabel, BorderLayout.WEST);
        
        timestampLabel = new JLabel();
        timestampLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        timestampLabel.setForeground(new Color(180, 180, 180)); // Light gray text
        infoPanel.add(timestampLabel, BorderLayout.EAST);
        
        add(infoPanel, BorderLayout.SOUTH);
        updateInfoPanel();
    }
    
    private void updateInfoPanel() {
        if (infoLabel != null && timestampLabel != null) {
            int total = slotData.size();
            int available = getStatusCount("Available");
            int occupied = getStatusCount("Occupied");
            int reserved = getStatusCount("Reserved");
            int maintenance = getStatusCount("Maintenance");
            
            double availablePercent = total > 0 ? (available * 100.0 / total) : 0;
            double occupiedPercent = total > 0 ? (occupied * 100.0 / total) : 0;
            
            infoLabel.setText("📊 Total Slots: " + total + 
                            " | 🟢 Available: " + available + " (" + String.format("%.1f", availablePercent) + "%)" +
                            " | 🔴 Occupied: " + occupied + " (" + String.format("%.1f", occupiedPercent) + "%)" +
                            " | 🟡 Reserved: " + reserved +
                            " | 🔵 Maintenance: " + maintenance);
            
            timestampLabel.setText("Last updated: " + new SimpleDateFormat("HH:mm:ss").format(new Date()));
        }
    }
    
    private int getStatusCount(String status) {
        int count = 0;
        for (Vector<Object> row : slotData) {
            if (row.get(1).equals(status)) {
                count++;
            }
        }
        return count;
    }
    
    public void refreshTable() {
        slotTableModel.setRowCount(0);
        for (Vector<Object> row : slotData) {
            slotTableModel.addRow(row);
        }
        updateInfoPanel();
    }
    
    private void searchSlots(String query) {
        if (query.isEmpty()) {
            refreshTable();
            return;
        }
        
        slotTableModel.setRowCount(0);
        for (Vector<Object> row : slotData) {
            boolean match = false;
            for (Object cell : row) {
                if (cell.toString().toLowerCase().contains(query.toLowerCase())) {
                    match = true;
                    break;
                }
            }
            if (match) {
                slotTableModel.addRow(row);
            }
        }
        updateInfoPanel();
    }
    
    private void filterByStatus(String status) {
        if (status.equals("All")) {
            refreshTable();
            return;
        }
        
        slotTableModel.setRowCount(0);
        for (Vector<Object> row : slotData) {
            if (row.get(1).equals(status)) {
                slotTableModel.addRow(row);
            }
        }
        updateInfoPanel();
    }
    
    private void showAddSlotDialog() {
        JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "Add New Slot", true);
        dialog.setSize(400, 300);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout());
        
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(CARD_BG);
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;
        
        addFormField(formPanel, gbc, "Zone:", new JComboBox<>(new String[]{"A", "B", "C", "D", "E"}), 0);
        addFormField(formPanel, gbc, "Slot Number:", new JTextField("01"), 1);
        addFormField(formPanel, gbc, "Status:", new JComboBox<>(new String[]{"Available", "Occupied", "Reserved", "Maintenance"}), 2);
        
        dialog.add(formPanel, BorderLayout.CENTER);
        
        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        buttonPanel.setBackground(CARD_BG);
        
        JButton saveButton = createActionButton("ADD SLOT", ACCENT_GREEN);
        saveButton.addActionListener(e -> {
            String zone = "A";
            String number = "01";
            String status = "Available";
            addSlot(zone + "-" + number, status);
            refreshTable();
            dialog.dispose();
            JOptionPane.showMessageDialog(this, "Slot added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        });
        
        JButton cancelButton = createActionButton("CANCEL", new Color(150, 150, 150));
        cancelButton.addActionListener(e -> dialog.dispose());
        
        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);
        dialog.add(buttonPanel, BorderLayout.SOUTH);
        
        dialog.setVisible(true);
    }
    
    private void addFormField(JPanel panel, GridBagConstraints gbc, String label, JComponent field, int row) {
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.anchor = GridBagConstraints.WEST;
        panel.add(new JLabel(label), gbc);
        
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panel.add(field, gbc);
    }
    
    private void editSelectedSlot() {
        int row = slotTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a slot to edit.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        JOptionPane.showMessageDialog(this, "Edit slot: " + slotTable.getValueAt(row, 0), "Edit Slot", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void deleteSelectedSlot() {
        int row = slotTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a slot to delete.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String slot = (String) slotTable.getValueAt(row, 0);
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Delete slot " + slot + "?", 
            "Confirm Delete", 
            JOptionPane.YES_NO_OPTION, 
            JOptionPane.WARNING_MESSAGE);
        
        if (confirm == JOptionPane.YES_OPTION) {
            slotData.remove(row);
            refreshTable();
            JOptionPane.showMessageDialog(this, "Slot deleted successfully!", "Deleted", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    private void toggleSlotStatus() {
        int row = slotTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a slot to toggle status.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String[] statuses = {"Available", "Occupied", "Reserved", "Maintenance"};
        String current = (String) slotData.get(row).get(1);
        String next = statuses[(Arrays.asList(statuses).indexOf(current) + 1) % statuses.length];
        
        slotData.get(row).set(1, next);
        refreshTable();
        JOptionPane.showMessageDialog(this, "Slot status changed to: " + next, "Status Updated", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void generateReport() {
        int total = slotData.size();
        int available = getStatusCount("Available");
        int occupied = getStatusCount("Occupied");
        
        String report = String.format(
            "<html><div style='width:300px;'>" +
            "<h3>Parking Slot Report</h3>" +
            "<p><b>Total Slots:</b> %d</p>" +
            "<p><b>Available:</b> %d (%.1f%%)</p>" +
            "<p><b>Occupied:</b> %d (%.1f%%)</p>" +
            "<p><b>Utilization Rate:</b> %.1f%%</p>" +
            "</div></html>",
            total, available, (available * 100.0 / total),
            occupied, (occupied * 100.0 / total),
            (occupied * 100.0 / total)
        );
        
        JOptionPane.showMessageDialog(this, report, "Parking Slot Report", JOptionPane.INFORMATION_MESSAGE);
    }
    
    public int getTotalSlots() {
        return slotData.size();
    }
}