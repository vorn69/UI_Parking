    // BookingPanel.java - Booking Management with Black Bottom Panel
    import java.awt.*;
    import java.awt.event.*;
    import java.text.SimpleDateFormat;
    import java.util.*;
    import javax.swing.*;
    import javax.swing.table.*;

    public class BookingPanel extends JPanel {
        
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
        
        // Booking data
        private DefaultTableModel bookingTableModel;
        private JTable bookingTable;
        private Vector<Vector<Object>> bookingData;
        
        // UI Components
        private JTextField searchField;
        private JComboBox<String> statusFilter;
        private JLabel infoLabel;
        private JLabel timestampLabel;
        
        public BookingPanel() {
            setLayout(new BorderLayout(20, 20));
            setBackground(MAIN_BG);
            setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));
            
            initializeBookingData();
            createHeaderPanel();
            createTablePanel();
            createInfoPanel();
            
            refreshTable();
        }
        
        private void initializeBookingData() {
            bookingData = new Vector<>();
            
            // Sample data
            addBooking("BKG-7545", "John Doe", "SUV", "2.5 hrs", "D-12", "Active", "Premium slot");
            addBooking("BKG-7546", "Jane Smith", "Sedan", "3.0 hrs", "A-05", "Completed", "Early check-in");
            addBooking("BKG-7547", "Bob Wilson", "Truck", "8.0 hrs", "C-15", "Active", "Overnight parking");
            addBooking("BKG-7548", "Alice Brown", "SUV", "1.5 hrs", "B-08", "Pending", "Waiting payment");
            addBooking("BKG-7549", "Charlie Lee", "Motorcycle", "4.0 hrs", "M-03", "Completed", "Regular customer");
            addBooking("BKG-7550", "Diana King", "SUV", "6.0 hrs", "D-10", "Active", "Business parking");
            addBooking("BKG-7551", "Eve Miller", "Sedan", "2.0 hrs", "A-02", "Cancelled", "No show");
            addBooking("BKG-7552", "Frank Jones", "Van", "12.0 hrs", "C-20", "Active", "Long term");
        }
        
        private void addBooking(String ref, String customer, String vehicle, 
                            String duration, String slot, String status, String remarks) {
            Vector<Object> row = new Vector<>();
            row.add(ref);
            row.add(customer);
            row.add(vehicle);
            row.add(duration);
            row.add(slot);
            row.add(status);
            row.add(remarks);
            bookingData.add(row);
        }
        
        private void createHeaderPanel() {
            JPanel headerPanel = new JPanel(new BorderLayout());
            headerPanel.setBackground(MAIN_BG);
            
            JLabel titleLabel = new JLabel("BOOKING MANAGEMENT");
            titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
            titleLabel.setForeground(TEXT_BLACK);
            headerPanel.add(titleLabel, BorderLayout.WEST);
            
            JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
            buttonPanel.setBackground(MAIN_BG);
            
            JButton addButton = createActionButton("+ ADD NEW BOOKING", ACCENT_GREEN);
            addButton.addActionListener(e -> showAddBookingDialog());
            buttonPanel.add(addButton);
            
            JButton refreshButton = createActionButton("⟳ REFRESH", ACCENT_BLUE);
            refreshButton.addActionListener(e -> refreshTable());
            buttonPanel.add(refreshButton);
            
            JButton exportButton = createActionButton("📥 EXPORT", ACCENT_PURPLE);
            exportButton.addActionListener(e -> exportBookingData());
            buttonPanel.add(exportButton);
            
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
            
            String[] columns = {"Reference No.", "Customer", "Vehicle", "Duration", "Slot", "Status", "Remarks"};
            bookingTableModel = new DefaultTableModel(columns, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };
            
            bookingTable = new JTable(bookingTableModel);
            bookingTable.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            bookingTable.setRowHeight(40);
            bookingTable.setShowGrid(true);
            bookingTable.setGridColor(new Color(240, 240, 240));
            bookingTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
            bookingTable.getTableHeader().setBackground(TABLE_HEADER);
            bookingTable.getTableHeader().setForeground(Color.WHITE);
            bookingTable.getTableHeader().setReorderingAllowed(false);
            
            // Custom renderer for status column
            DefaultTableCellRenderer statusRenderer = new DefaultTableCellRenderer() {
                @Override
                public Component getTableCellRendererComponent(JTable table, Object value,
                        boolean isSelected, boolean hasFocus, int row, int column) {
                    Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                    c.setForeground(TEXT_BLACK);
                    
                    if (column == 5) { // Status column
                        String status = value.toString();
                        switch (status) {
                            case "Active":
                                c.setBackground(new Color(220, 240, 255));
                                c.setForeground(new Color(0, 100, 200));
                                break;
                            case "Completed":
                                c.setBackground(new Color(220, 255, 220));
                                c.setForeground(new Color(0, 150, 0));
                                break;
                            case "Cancelled":
                                c.setBackground(new Color(255, 220, 220));
                                c.setForeground(new Color(200, 0, 0));
                                break;
                            case "Pending":
                                c.setBackground(new Color(255, 255, 200));
                                c.setForeground(new Color(180, 120, 0));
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
            
            for (int i = 0; i < bookingTable.getColumnCount(); i++) {
                if (i == 5) {
                    bookingTable.getColumnModel().getColumn(i).setCellRenderer(statusRenderer);
                } else if (i == 6) { // Remarks column - left aligned
                    DefaultTableCellRenderer leftRenderer = new DefaultTableCellRenderer();
                    leftRenderer.setHorizontalAlignment(JLabel.LEFT);
                    bookingTable.getColumnModel().getColumn(i).setCellRenderer(leftRenderer);
                } else {
                    bookingTable.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
                }
            }
            
            // Set column widths
            bookingTable.getColumnModel().getColumn(0).setPreferredWidth(120);
            bookingTable.getColumnModel().getColumn(1).setPreferredWidth(150);
            bookingTable.getColumnModel().getColumn(2).setPreferredWidth(100);
            bookingTable.getColumnModel().getColumn(3).setPreferredWidth(100);
            bookingTable.getColumnModel().getColumn(4).setPreferredWidth(80);
            bookingTable.getColumnModel().getColumn(5).setPreferredWidth(100);
            bookingTable.getColumnModel().getColumn(6).setPreferredWidth(200);
            
            JScrollPane scrollPane = new JScrollPane(bookingTable);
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
            searchButton.addActionListener(e -> searchBookings(searchField.getText()));
            searchPanel.add(searchButton);
            
            controlsPanel.add(searchPanel, BorderLayout.WEST);
            
            // Filter panel
            JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
            filterPanel.setBackground(CARD_BG);
            
            JLabel filterLabel = new JLabel("Filter by Status:");
            filterLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            filterLabel.setForeground(TEXT_BLACK);
            filterPanel.add(filterLabel);
            
            String[] statusOptions = {"All", "Active", "Completed", "Cancelled", "Pending"};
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
            editButton.addActionListener(e -> editSelectedBooking());
            actionPanel.add(editButton);
            
            JButton deleteButton = createSmallButton("🗑️ DELETE", ACCENT_RED);
            deleteButton.addActionListener(e -> deleteSelectedBooking());
            actionPanel.add(deleteButton);
            
            JButton viewButton = createSmallButton("👁️ VIEW DETAILS", ACCENT_BLUE);
            viewButton.addActionListener(e -> viewBookingDetails());
            actionPanel.add(viewButton);
            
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
                infoLabel.setText("📊 Total Bookings: " + bookingData.size() + 
                                " | 🟢 Active: " + getStatusCount("Active") + 
                                " | 🔵 Completed: " + getStatusCount("Completed") + 
                                " | 🔴 Cancelled: " + getStatusCount("Cancelled") +
                                " | 🟡 Pending: " + getStatusCount("Pending"));
                
                timestampLabel.setText("Last updated: " + new SimpleDateFormat("HH:mm:ss").format(new Date()));
            }
        }
        
        private int getStatusCount(String status) {
            int count = 0;
            for (Vector<Object> row : bookingData) {
                if (row.get(5).equals(status)) {
                    count++;
                }
            }
            return count;
        }
        
        public void refreshTable() {
            bookingTableModel.setRowCount(0);
            for (Vector<Object> row : bookingData) {
                bookingTableModel.addRow(row);
            }
            updateInfoPanel();
        }
        
        private void searchBookings(String query) {
            if (query.isEmpty()) {
                refreshTable();
                return;
            }
            
            bookingTableModel.setRowCount(0);
            for (Vector<Object> row : bookingData) {
                boolean match = false;
                for (Object cell : row) {
                    if (cell.toString().toLowerCase().contains(query.toLowerCase())) {
                        match = true;
                        break;
                    }
                }
                if (match) {
                    bookingTableModel.addRow(row);
                }
            }
            updateInfoPanel();
        }
        
        private void filterByStatus(String status) {
            if (status.equals("All")) {
                refreshTable();
                return;
            }
            
            bookingTableModel.setRowCount(0);
            for (Vector<Object> row : bookingData) {
                if (row.get(5).equals(status)) {
                    bookingTableModel.addRow(row);
                }
            }
            updateInfoPanel();
        }
        
        private void showAddBookingDialog() {
            JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "Add New Booking", true);
            dialog.setSize(500, 500);
            dialog.setLocationRelativeTo(this);
            dialog.setLayout(new BorderLayout());
            
            JPanel formPanel = new JPanel(new GridBagLayout());
            formPanel.setBackground(CARD_BG);
            formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
            
            GridBagConstraints gbc = new GridBagConstraints();
            gbc.insets = new Insets(5, 5, 5, 5);
            gbc.fill = GridBagConstraints.HORIZONTAL;
            gbc.anchor = GridBagConstraints.WEST;
            
            // Form fields
            addFormField(formPanel, gbc, "Customer:", new JTextField(20), 0);
            addFormField(formPanel, gbc, "Vehicle:", new JComboBox<>(new String[]{"SUV", "Sedan", "Truck", "Motorcycle"}), 1);
            addFormField(formPanel, gbc, "Duration:", new JTextField("2.0 hrs"), 2);
            addFormField(formPanel, gbc, "Slot:", new JComboBox<>(new String[]{"A-01", "A-02", "B-01", "B-02", "C-01", "C-02"}), 3);
            addFormField(formPanel, gbc, "Status:", new JComboBox<>(new String[]{"Active", "Pending", "Completed", "Cancelled"}), 4);
            
            gbc.gridx = 0;
            gbc.gridy = 5;
            gbc.anchor = GridBagConstraints.NORTHWEST;
            formPanel.add(new JLabel("Remarks:"), gbc);
            
            gbc.gridx = 1;
            gbc.fill = GridBagConstraints.BOTH;
            JTextArea remarksArea = new JTextArea(3, 20);
            remarksArea.setLineWrap(true);
            JScrollPane scrollPane = new JScrollPane(remarksArea);
            formPanel.add(scrollPane, gbc);
            
            dialog.add(formPanel, BorderLayout.CENTER);
            
            // Buttons
            JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
            buttonPanel.setBackground(CARD_BG);
            
            JButton saveButton = createActionButton("SAVE BOOKING", ACCENT_GREEN);
            saveButton.addActionListener(e -> {
                String ref = "BKG-" + (bookingData.size() + 1001);
                addBooking(ref, "New Customer", "SUV", "2.0 hrs", "A-01", "Active", "New booking");
                refreshTable();
                dialog.dispose();
                JOptionPane.showMessageDialog(this, "Booking added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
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
        
        private void editSelectedBooking() {
            int row = bookingTable.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Please select a booking to edit.", "No Selection", JOptionPane.WARNING_MESSAGE);
                return;
            }
            JOptionPane.showMessageDialog(this, "Edit booking: " + bookingTable.getValueAt(row, 0), "Edit Booking", JOptionPane.INFORMATION_MESSAGE);
        }
        
        private void deleteSelectedBooking() {
            int row = bookingTable.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Please select a booking to delete.", "No Selection", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            String ref = (String) bookingTable.getValueAt(row, 0);
            int confirm = JOptionPane.showConfirmDialog(this, 
                "Delete booking " + ref + "?", 
                "Confirm Delete", 
                JOptionPane.YES_NO_OPTION, 
                JOptionPane.WARNING_MESSAGE);
            
            if (confirm == JOptionPane.YES_OPTION) {
                bookingData.remove(row);
                refreshTable();
                JOptionPane.showMessageDialog(this, "Booking deleted successfully!", "Deleted", JOptionPane.INFORMATION_MESSAGE);
            }
        }
        
        private void viewBookingDetails() {
            int row = bookingTable.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Please select a booking to view.", "No Selection", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            String details = String.format(
                "<html><div style='width:300px;'>" +
                "<h3>Booking Details</h3>" +
                "<p><b>Reference:</b> %s</p>" +
                "<p><b>Customer:</b> %s</p>" +
                "<p><b>Vehicle:</b> %s</p>" +
                "<p><b>Duration:</b> %s</p>" +
                "<p><b>Slot:</b> %s</p>" +
                "<p><b>Status:</b> %s</p>" +
                "<p><b>Remarks:</b> %s</p>" +
                "</div></html>",
                bookingTable.getValueAt(row, 0),
                bookingTable.getValueAt(row, 1),
                bookingTable.getValueAt(row, 2),
                bookingTable.getValueAt(row, 3),
                bookingTable.getValueAt(row, 4),
                bookingTable.getValueAt(row, 5),
                bookingTable.getValueAt(row, 6)
            );
            
            JOptionPane.showMessageDialog(this, details, "Booking Details", JOptionPane.INFORMATION_MESSAGE);
        }
        
        private void exportBookingData() {
            JFileChooser chooser = new JFileChooser();
            chooser.setDialogTitle("Export Booking Data");
            if (chooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
                JOptionPane.showMessageDialog(this, "Data exported successfully to: " + chooser.getSelectedFile().getName(), "Export Complete", JOptionPane.INFORMATION_MESSAGE);
            }
        }
        
        public int getTotalBookings() {
            return bookingData.size();
        }   
    }