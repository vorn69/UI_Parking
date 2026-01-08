    // PaymentPanel.java - Payment Management Component
    import java.awt.*;
    import java.text.DecimalFormat;
    import java.text.SimpleDateFormat;
    import java.util.*;
    import javax.swing.*;
    import javax.swing.table.*;

    public class PaymentPanel extends JPanel {
        
        // Payment data
        private DefaultTableModel paymentTableModel;
        private JTable paymentTable;
        private Vector<Vector<Object>> paymentData;
        
        // UI Components
        private JTextField searchField;
        private JComboBox<String> filterCombo;
        private JLabel infoLabel;
        private JLabel timestampLabel;
        
        // Formatting
        private DecimalFormat currencyFormat = new DecimalFormat("#,##0.00");
        private SimpleDateFormat dateFormat = new SimpleDateFormat("MMMM dd, yyyy");
        
        public PaymentPanel() {
            setLayout(new BorderLayout(20, 20));
            setBackground(new Color(245, 247, 250));
            setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));
            
            initializePaymentData();
            createHeaderPanel();
            createInfoPanel(); // Create info panel BEFORE table panel
            createTablePanel();
            
            // Initial data load
            refreshTable();
        }
        
        private void initializePaymentData() {
            // Initialize with sample data matching your image
            paymentData = new Vector<>();
            
            // Add sample payments
            addSamplePayment("PAY-0001", 300.00, 300000.99, "Paid in full", "July 12, 2021", "Credit Card", "John Doe");
            addSamplePayment("PAY-0002", 150.00, 150.00, "Regular payment", "July 11, 2021", "Cash", "Jane Smith");
            addSamplePayment("PAY-0003", 500.00, 250.00, "Partial payment", "July 10, 2021", "Bank Transfer", "Bob Wilson");
            addSamplePayment("PAY-0004", 750.00, 750.00, "Early bird discount", "July 09, 2021", "Credit Card", "Alice Brown");
            addSamplePayment("PAY-0005", 200.00, 0.00, "Pending", "July 08, 2021", "N/A", "Charlie Lee");
            addSamplePayment("PAY-0006", 1200.00, 1200.00, "Monthly subscription", "July 07, 2021", "Debit Card", "Diana King");
            addSamplePayment("PAY-0007", 450.00, 450.00, "Corporate account", "July 06, 2021", "Company Account", "Eve Miller");
            addSamplePayment("PAY-0008", 600.00, 300.00, "Installment 1/2", "July 05, 2021", "Bank Transfer", "Frank Jones");
            addSamplePayment("PAY-0009", 180.00, 180.00, "Weekend parking", "July 04, 2021", "Mobile Payment", "Grace Taylor");
            addSamplePayment("PAY-0010", 950.00, 950.00, "VIP parking", "July 03, 2021", "Credit Card", "Henry Brown");
            addSamplePayment("PAY-0011", 320.00, 320.00, "Regular customer", "July 02, 2021", "Cash", "Ivy White");
            addSamplePayment("PAY-0012", 280.00, 140.00, "Half paid", "July 01, 2021", "Credit Card", "Jack Black");
            addSamplePayment("PAY-0013", 800.00, 800.00, "Overnight parking", "June 30, 2021", "Debit Card", "Karen Green");
            addSamplePayment("PAY-0014", 420.00, 420.00, "Business trip", "June 29, 2021", "Corporate Card", "Leo Blue");
            addSamplePayment("PAY-0015", 1500.00, 1500.00, "Monthly pass", "June 28, 2021", "Bank Transfer", "Mona Purple");
        }
        
        private void addSamplePayment(String refNo, double amountDue, double amountPaid, 
                                    String remarks, String paymentDate, String paidBy, String customer) {
            Vector<Object> row = new Vector<>();
            row.add(refNo);
            row.add(currencyFormat.format(amountDue));
            row.add(currencyFormat.format(amountPaid));
            row.add(remarks);
            row.add(paymentDate);
            row.add(paidBy);
            row.add(customer);
            paymentData.add(row);
        }
        
        private void createHeaderPanel() {
            JPanel headerPanel = new JPanel(new BorderLayout());
            headerPanel.setBackground(new Color(245, 247, 250));
            
            JLabel titleLabel = new JLabel("PAYMENT MANAGEMENT");
            titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
            titleLabel.setForeground(new Color(30, 33, 35));
            headerPanel.add(titleLabel, BorderLayout.WEST);
            
            // Action buttons
            JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
            buttonPanel.setBackground(new Color(245, 247, 250));
            
            // Record New Payment button
            JButton addButton = new JButton("💰 RECORD PAYMENT");
            addButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
            addButton.setBackground(new Color(39, 174, 96));
            addButton.setForeground(Color.WHITE);
            addButton.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
            addButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
            addButton.addActionListener(e -> showRecordPaymentDialog());
            buttonPanel.add(addButton);
            
            // Refresh button
            JButton refreshButton = new JButton("⟳ REFRESH");
            refreshButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
            refreshButton.setBackground(new Color(41, 128, 185));
            refreshButton.setForeground(Color.WHITE);
            refreshButton.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
            refreshButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
            refreshButton.addActionListener(e -> refreshTable());
            buttonPanel.add(refreshButton);
            
            // Generate Invoice button
            JButton invoiceButton = new JButton("🧾 GENERATE INVOICE");
            invoiceButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
            invoiceButton.setBackground(new Color(155, 89, 182));
            invoiceButton.setForeground(Color.WHITE);
            invoiceButton.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
            invoiceButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
            invoiceButton.addActionListener(e -> generateInvoice());
            buttonPanel.add(invoiceButton);
            
            // Financial Report button
            JButton reportButton = new JButton("📊 FINANCIAL REPORT");
            reportButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
            reportButton.setBackground(new Color(243, 156, 18));
            reportButton.setForeground(Color.WHITE);
            reportButton.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
            reportButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
            reportButton.addActionListener(e -> generateFinancialReport());
            buttonPanel.add(reportButton);
            
            headerPanel.add(buttonPanel, BorderLayout.EAST);
            add(headerPanel, BorderLayout.NORTH);
        }
        
        private void createTablePanel() {
            JPanel tablePanel = new JPanel(new BorderLayout());
            tablePanel.setBackground(Color.WHITE);
            tablePanel.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220), 1));
            
            // Table column names matching your image
            String[] columnNames = {
                "Reference No.", "Amount Due", "Amount Paid", 
                "Remarks", "Payment Date", "Paid by", "Customer"
            };
            
            // Initialize table model
            paymentTableModel = new DefaultTableModel(columnNames, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false; // Make table non-editable
                }
                
                @Override
                public Class<?> getColumnClass(int columnIndex) {
                    return String.class; // All columns are strings
                }
            };
            
            paymentTable = new JTable(paymentTableModel);
            paymentTable.setFont(new Font("Segoe UI", Font.PLAIN, 13)); // Slightly smaller font
            paymentTable.setRowHeight(35);
            paymentTable.setShowGrid(true);
            paymentTable.setGridColor(new Color(240, 240, 240));
            paymentTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
            paymentTable.getTableHeader().setBackground(new Color(70, 73, 75));
            paymentTable.getTableHeader().setForeground(Color.WHITE);
            paymentTable.getTableHeader().setReorderingAllowed(false);
            
            // Set column widths
            paymentTable.getColumnModel().getColumn(0).setPreferredWidth(120); // Ref No
            paymentTable.getColumnModel().getColumn(1).setPreferredWidth(100); // Amount Due
            paymentTable.getColumnModel().getColumn(2).setPreferredWidth(120); // Amount Paid
            paymentTable.getColumnModel().getColumn(3).setPreferredWidth(150); // Remarks
            paymentTable.getColumnModel().getColumn(4).setPreferredWidth(120); // Payment Date
            paymentTable.getColumnModel().getColumn(5).setPreferredWidth(100); // Paid by
            paymentTable.getColumnModel().getColumn(6).setPreferredWidth(120); // Customer
            
            // Custom cell renderer for payment status
            DefaultTableCellRenderer paymentRenderer = new DefaultTableCellRenderer() {
                @Override
                public Component getTableCellRendererComponent(JTable table, Object value,
                        boolean isSelected, boolean hasFocus, int row, int column) {
                    Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                    
                    try {
                        if (column == 1 || column == 2) { // Amount columns
                            // Right align for amounts
                            setHorizontalAlignment(JLabel.RIGHT);
                            setForeground(new Color(0, 100, 0)); // Green for amounts
                            
                            // Check if amount paid matches amount due
                            if (column == 2 && row < table.getRowCount()) {
                                String amountDueStr = table.getValueAt(row, 1).toString().replace(",", "");
                                String amountPaidStr = table.getValueAt(row, 2).toString().replace(",", "");
                                
                                try {
                                    double amountDue = Double.parseDouble(amountDueStr);
                                    double amountPaid = Double.parseDouble(amountPaidStr);
                                    
                                    if (amountPaid < amountDue) {
                                        setForeground(new Color(200, 0, 0)); // Red for partial payments
                                        setBackground(new Color(255, 240, 240));
                                    } else if (amountPaid == amountDue) {
                                        setForeground(new Color(0, 150, 0)); // Green for full payments
                                        setBackground(new Color(240, 255, 240));
                                    }
                                } catch (NumberFormatException e) {
                                    // Ignore formatting errors
                                }
                            }
                        } else if (column == 3) { // Remarks column
                            setHorizontalAlignment(JLabel.LEFT);
                            String remarks = value.toString();
                            if (remarks.contains("Danger") || remarks.contains("Overdue")) {
                                setForeground(Color.RED);
                                setBackground(new Color(255, 240, 240));
                            } else if (remarks.contains("Pending")) {
                                setForeground(new Color(200, 150, 0));
                                setBackground(new Color(255, 255, 220));
                            } else {
                                setForeground(Color.BLACK);
                                setBackground(Color.WHITE);
                            }
                        } else {
                            setHorizontalAlignment(JLabel.CENTER);
                            setForeground(Color.BLACK);
                            setBackground(Color.WHITE);
                        }
                        
                        if (isSelected) {
                            setBackground(new Color(200, 220, 255));
                        }
                        
                    } catch (Exception e) {
                        // Fallback styling
                        setHorizontalAlignment(JLabel.CENTER);
                        setForeground(Color.BLACK);
                        setBackground(Color.WHITE);
                    }
                    
                    return c;
                }
            };
            
            // Apply renderer to all columns
            for (int i = 0; i < paymentTable.getColumnCount(); i++) {
                paymentTable.getColumnModel().getColumn(i).setCellRenderer(paymentRenderer);
            }
            
            // Add scroll pane
            JScrollPane scrollPane = new JScrollPane(paymentTable);
            scrollPane.setBorder(BorderFactory.createEmptyBorder());
            
            // Add table controls panel
            JPanel controlsPanel = createControlsPanel();
            
            tablePanel.add(scrollPane, BorderLayout.CENTER);
            tablePanel.add(controlsPanel, BorderLayout.SOUTH);
            
            add(tablePanel, BorderLayout.CENTER);
        }
        
        private void createInfoPanel() {
            JPanel infoPanel = new JPanel(new BorderLayout());
            infoPanel.setBackground(new Color(240, 248, 255));
            infoPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(173, 216, 230), 1),
                BorderFactory.createEmptyBorder(15, 20, 15, 20)
            ));
            
            infoLabel = new JLabel();
            infoLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            infoLabel.setForeground(new Color(50, 50, 50));
            infoPanel.add(infoLabel, BorderLayout.WEST);
            
            timestampLabel = new JLabel();
            timestampLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            timestampLabel.setForeground(new Color(100, 100, 100));
            infoPanel.add(timestampLabel, BorderLayout.EAST);
            
            add(infoPanel, BorderLayout.SOUTH);
        }
        
        private JPanel createControlsPanel() {
            JPanel controlsPanel = new JPanel(new BorderLayout());
            controlsPanel.setBackground(Color.WHITE);
            controlsPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(220, 220, 220)),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
            ));
            
            // Search panel
            JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
            searchPanel.setBackground(Color.WHITE);
            
            JLabel searchLabel = new JLabel("Search:");
            searchLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            searchPanel.add(searchLabel);
            
            searchField = new JTextField(20);
            searchField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            searchField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
            ));
            searchPanel.add(searchField);
            
            JButton searchButton = new JButton("🔍");
            searchButton.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            searchButton.setBackground(new Color(41, 128, 185));
            searchButton.setForeground(Color.WHITE);
            searchButton.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
            searchButton.addActionListener(e -> searchPayments(searchField.getText()));
            searchPanel.add(searchButton);
            
            controlsPanel.add(searchPanel, BorderLayout.WEST);
            
            // Filter panel
            JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
            filterPanel.setBackground(Color.WHITE);
            
            JLabel filterLabel = new JLabel("Filter by:");
            filterLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            filterPanel.add(filterLabel);
            
            String[] filterOptions = {"All", "Paid", "Partial", "Pending", "Overdue"};
            filterCombo = new JComboBox<>(filterOptions);
            filterCombo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            filterCombo.addActionListener(e -> filterPayments((String) filterCombo.getSelectedItem()));
            filterPanel.add(filterCombo);
            
            controlsPanel.add(filterPanel, BorderLayout.EAST);
            
            // Action buttons for selected row
            JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
            actionPanel.setBackground(Color.WHITE);
            
            JButton editButton = new JButton("✏️ EDIT");
            editButton.setFont(new Font("Segoe UI", Font.BOLD, 12));
            editButton.setBackground(new Color(243, 156, 18));
            editButton.setForeground(Color.WHITE);
            editButton.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
            editButton.addActionListener(e -> editSelectedPayment());
            actionPanel.add(editButton);
            
            JButton deleteButton = new JButton("🗑️ DELETE");
            deleteButton.setFont(new Font("Segoe UI", Font.BOLD, 12));
            deleteButton.setBackground(new Color(231, 76, 60));
            deleteButton.setForeground(Color.WHITE);
            deleteButton.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
            deleteButton.addActionListener(e -> deleteSelectedPayment());
            actionPanel.add(deleteButton);
            
            JButton receiptButton = new JButton("🧾 VIEW RECEIPT");
            receiptButton.setFont(new Font("Segoe UI", Font.BOLD, 12));
            receiptButton.setBackground(new Color(52, 152, 219));
            receiptButton.setForeground(Color.WHITE);
            receiptButton.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
            receiptButton.addActionListener(e -> viewPaymentReceipt());
            actionPanel.add(receiptButton);
            
            JButton markPaidButton = new JButton("✅ MARK AS PAID");
            markPaidButton.setFont(new Font("Segoe UI", Font.BOLD, 12));
            markPaidButton.setBackground(new Color(39, 174, 96));
            markPaidButton.setForeground(Color.WHITE);
            markPaidButton.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
            markPaidButton.addActionListener(e -> markAsPaid());
            actionPanel.add(markPaidButton);
            
            controlsPanel.add(actionPanel, BorderLayout.CENTER);
            
            return controlsPanel;
        }
        
        private void updateInfoPanel() {
            if (infoLabel != null && timestampLabel != null) {
                double totalDue = 0;
                double totalPaid = 0;
                int totalPayments = paymentData.size();
                int paidCount = 0;
                int partialCount = 0;
                int pendingCount = 0;
                
                for (Vector<Object> row : paymentData) {
                    try {
                        String dueStr = row.get(1).toString().replace(",", "");
                        String paidStr = row.get(2).toString().replace(",", "");
                        
                        double due = Double.parseDouble(dueStr);
                        double paid = Double.parseDouble(paidStr);
                        
                        totalDue += due;
                        totalPaid += paid;
                        
                        if (paid == 0) pendingCount++;
                        else if (paid < due) partialCount++;
                        else if (paid >= due) paidCount++;
                        
                    } catch (NumberFormatException e) {
                        // Skip invalid amounts
                    }
                }
                
                double balance = totalDue - totalPaid;
                double collectionRate = (totalDue > 0) ? (totalPaid / totalDue * 100) : 0;
                
                infoLabel.setText("💰 Total Due: $" + currencyFormat.format(totalDue) + 
                                " | 💵 Total Paid: $" + currencyFormat.format(totalPaid) + 
                                " | ⚖️ Balance: $" + currencyFormat.format(balance) +
                                " | 📈 Collection Rate: " + String.format("%.1f", collectionRate) + "%");
                
                timestampLabel.setText("Last updated: " + new SimpleDateFormat("HH:mm:ss").format(new Date()));
            }
        }
        
        // Public method to refresh table
        public void refreshTable() {
            if (paymentTableModel != null) {
                paymentTableModel.setRowCount(0);
                for (Vector<Object> row : paymentData) {
                    paymentTableModel.addRow(row);
                }
                updateInfoPanel();
            }
        }
        
        private void showRecordPaymentDialog() {
            JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), 
                                        "Record New Payment", true);
            dialog.setSize(550, 650);
            dialog.setLocationRelativeTo(this);
            dialog.setLayout(new BorderLayout());
            
            JPanel formPanel = new JPanel(new GridBagLayout());
            formPanel.setBackground(Color.WHITE);
            formPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
            GridBagConstraints gbc = new GridBagConstraints();
            gbc.fill = GridBagConstraints.HORIZONTAL;
            gbc.insets = new Insets(10, 10, 10, 10);
            
            // Form fields
            gbc.gridx = 0; gbc.gridy = 0;
            formPanel.add(new JLabel("Customer:"), gbc);
            gbc.gridx = 1;
            String[] customers = {"John Doe", "Jane Smith", "Bob Wilson", "Alice Brown", 
                                "Charlie Lee", "Diana King", "Eve Miller", "Frank Jones"};
            JComboBox<String> customerCombo = new JComboBox<>(customers);
            customerCombo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            formPanel.add(customerCombo, gbc);
            
            gbc.gridx = 0; gbc.gridy = 1;
            formPanel.add(new JLabel("Booking Reference:"), gbc);
            gbc.gridx = 1;
            String[] bookings = {"BKG-001", "BKG-002", "BKG-003", "BKG-004", "BKG-005", 
                                "BKG-006", "BKG-007", "BKG-008"};
            JComboBox<String> bookingCombo = new JComboBox<>(bookings);
            bookingCombo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            formPanel.add(bookingCombo, gbc);
            
            gbc.gridx = 0; gbc.gridy = 2;
            formPanel.add(new JLabel("Amount Due ($):"), gbc);
            gbc.gridx = 1;
            JSpinner amountDueSpinner = new JSpinner(new SpinnerNumberModel(100.0, 0.0, 10000.0, 10.0));
            amountDueSpinner.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            formPanel.add(amountDueSpinner, gbc);
            
            gbc.gridx = 0; gbc.gridy = 3;
            formPanel.add(new JLabel("Amount Paid ($):"), gbc);
            gbc.gridx = 1;
            JSpinner amountPaidSpinner = new JSpinner(new SpinnerNumberModel(100.0, 0.0, 10000.0, 10.0));
            amountPaidSpinner.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            formPanel.add(amountPaidSpinner, gbc);
            
            gbc.gridx = 0; gbc.gridy = 4;
            formPanel.add(new JLabel("Payment Method:"), gbc);
            gbc.gridx = 1;
            String[] methods = {"Cash", "Credit Card", "Debit Card", "Bank Transfer", 
                            "Mobile Payment", "Corporate Account", "Check"};
            JComboBox<String> methodCombo = new JComboBox<>(methods);
            methodCombo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            formPanel.add(methodCombo, gbc);
            
            gbc.gridx = 0; gbc.gridy = 5;
            formPanel.add(new JLabel("Payment Date:"), gbc);
            gbc.gridx = 1;
            JTextField dateField = new JTextField(dateFormat.format(new Date()));
            dateField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            formPanel.add(dateField, gbc);
            
            gbc.gridx = 0; gbc.gridy = 6;
            formPanel.add(new JLabel("Remarks:"), gbc);
            gbc.gridx = 1;
            JTextArea remarksArea = new JTextArea(3, 20);
            remarksArea.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            remarksArea.setLineWrap(true);
            JScrollPane remarksScroll = new JScrollPane(remarksArea);
            formPanel.add(remarksScroll, gbc);
            
            dialog.add(formPanel, BorderLayout.CENTER);
            
            // Buttons panel
            JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 20));
            buttonPanel.setBackground(Color.WHITE);
            
            JButton saveButton = new JButton("RECORD PAYMENT");
            saveButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
            saveButton.setBackground(new Color(39, 174, 96));
            saveButton.setForeground(Color.WHITE);
            saveButton.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));
            saveButton.addActionListener(e -> {
                String refNo = "PAY-" + String.format("%04d", paymentData.size() + 1);
                double amountDue = (Double) amountDueSpinner.getValue();
                double amountPaid = (Double) amountPaidSpinner.getValue();
                String remarks = remarksArea.getText();
                String paymentDate = dateField.getText();
                String paidBy = (String) methodCombo.getSelectedItem();
                String customer = (String) customerCombo.getSelectedItem();
                
                addSamplePayment(refNo, amountDue, amountPaid, remarks, paymentDate, paidBy, customer);
                refreshTable();
                dialog.dispose();
                
                JOptionPane.showMessageDialog(this, 
                    "Payment recorded successfully!\n" +
                    "Reference: " + refNo + "\n" +
                    "Amount: $" + currencyFormat.format(amountPaid),
                    "Success", 
                    JOptionPane.INFORMATION_MESSAGE);
            });
            
            JButton cancelButton = new JButton("CANCEL");
            cancelButton.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            cancelButton.setBackground(new Color(200, 200, 200));
            cancelButton.setForeground(Color.BLACK);
            cancelButton.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));
            cancelButton.addActionListener(e -> dialog.dispose());
            
            buttonPanel.add(saveButton);
            buttonPanel.add(cancelButton);
            
            dialog.add(buttonPanel, BorderLayout.SOUTH);
            dialog.setVisible(true);
        }
        
        private void editSelectedPayment() {
            int selectedRow = paymentTable.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, 
                    "Please select a payment to edit.", 
                    "No Selection", 
                    JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            String refNo = (String) paymentTable.getValueAt(selectedRow, 0);
            
            JOptionPane.showMessageDialog(this, 
                "Edit functionality for payment " + refNo + " would open here.\n" +
                "This would show a dialog similar to 'Record Payment' but pre-filled with existing data.",
                "Edit Payment", 
                JOptionPane.INFORMATION_MESSAGE);
        }
        
        private void deleteSelectedPayment() {
            int selectedRow = paymentTable.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, 
                    "Please select a payment to delete.", 
                    "No Selection", 
                    JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            String refNo = (String) paymentTable.getValueAt(selectedRow, 0);
            int response = JOptionPane.showConfirmDialog(this, 
                "Are you sure you want to delete payment " + refNo + "?\n" +
                "This action cannot be undone.",
                "Confirm Delete", 
                JOptionPane.YES_NO_OPTION, 
                JOptionPane.WARNING_MESSAGE);
            
            if (response == JOptionPane.YES_OPTION) {
                paymentData.remove(selectedRow);
                refreshTable();
                JOptionPane.showMessageDialog(this, 
                    "Payment " + refNo + " has been deleted.", 
                    "Deleted", 
                    JOptionPane.INFORMATION_MESSAGE);
            }
        }
        
        private void viewPaymentReceipt() {
            int selectedRow = paymentTable.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, 
                    "Please select a payment to view receipt.", 
                    "No Selection", 
                    JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            Vector<Object> row = paymentData.get(selectedRow);
            
            String receipt = String.format(
                "<html><div style='width:500px; padding:20px; font-family: Arial, sans-serif;'>" +
                "<div style='text-align:center; border-bottom: 2px solid #4CAF50; padding-bottom: 15px; margin-bottom: 20px;'>" +
                "<h1 style='color:#4CAF50; margin:0;'>PARKING SYSTEM</h1>" +
                "<h3 style='color:#666; margin:5px 0;'>PAYMENT RECEIPT</h3>" +
                "</div>" +
                "<table style='width:100%%; font-size:14px; border-collapse: collapse;'>" +
                "<tr><td style='padding:8px; border-bottom:1px solid #eee;'><b>Receipt No:</b></td><td style='padding:8px; border-bottom:1px solid #eee;'>%s</td></tr>" +
                "<tr><td style='padding:8px; border-bottom:1px solid #eee;'><b>Date:</b></td><td style='padding:8px; border-bottom:1px solid #eee;'>%s</td></tr>" +
                "<tr><td style='padding:8px; border-bottom:1px solid #eee;'><b>Customer:</b></td><td style='padding:8px; border-bottom:1px solid #eee;'>%s</td></tr>" +
                "<tr><td style='padding:8px; border-bottom:1px solid #eee;'><b>Payment Method:</b></td><td style='padding:8px; border-bottom:1px solid #eee;'>%s</td></tr>" +
                "<tr><td style='padding:8px; border-bottom:1px solid #eee;'><b>Amount Due:</b></td><td style='padding:8px; border-bottom:1px solid #eee; text-align:right;'>$%s</td></tr>" +
                "<tr><td style='padding:8px; border-bottom:1px solid #eee;'><b>Amount Paid:</b></td><td style='padding:8px; border-bottom:1px solid #eee; text-align:right; font-weight:bold; color:#4CAF50;'>$%s</td></tr>" +
                "<tr><td style='padding:8px; border-bottom:1px solid #eee;'><b>Remarks:</b></td><td style='padding:8px; border-bottom:1px solid #eee;'>%s</td></tr>" +
                "</table>" +
                "<div style='margin-top:30px; padding:15px; background:#f9f9f9; border-radius:5px;'>" +
                "<p style='text-align:center; margin:0;'>Thank you for your payment!</p>" +
                "</div>" +
                "<div style='margin-top:20px; text-align:center; font-size:12px; color:#999;'>" +
                "<p>This is an electronic receipt. No signature required.</p>" +
                "</div>" +
                "</div></html>",
                row.get(0), row.get(4), row.get(6), row.get(5), 
                row.get(1), row.get(2), row.get(3)
            );
            
            JOptionPane.showMessageDialog(this, receipt, "Payment Receipt: " + row.get(0), JOptionPane.INFORMATION_MESSAGE);
        }
        
        private void markAsPaid() {
            int selectedRow = paymentTable.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, 
                    "Please select a payment to mark as paid.", 
                    "No Selection", 
                    JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            String refNo = (String) paymentTable.getValueAt(selectedRow, 0);
            Vector<Object> row = paymentData.get(selectedRow);
            
            try {
                String dueStr = row.get(1).toString().replace(",", "");
                double amountDue = Double.parseDouble(dueStr);
                
                String amountPaidStr = JOptionPane.showInputDialog(this, 
                    "Enter amount paid for " + refNo + ":\n" +
                    "Amount Due: $" + currencyFormat.format(amountDue),
                    currencyFormat.format(amountDue));
                
                if (amountPaidStr != null && !amountPaidStr.trim().isEmpty()) {
                    try {
                        double amountPaid = Double.parseDouble(amountPaidStr.replace(",", ""));
                        
                        // Update the row
                        row.set(2, currencyFormat.format(amountPaid));
                        row.set(3, "Paid on " + dateFormat.format(new Date()));
                        
                        paymentData.set(selectedRow, row);
                        refreshTable();
                        
                        JOptionPane.showMessageDialog(this, 
                            "Payment marked as paid!\n" +
                            "Reference: " + refNo + "\n" +
                            "Amount Paid: $" + currencyFormat.format(amountPaid),
                            "Payment Updated", 
                            JOptionPane.INFORMATION_MESSAGE);
                    } catch (NumberFormatException e) {
                        JOptionPane.showMessageDialog(this, 
                            "Invalid amount entered. Please enter a valid number.", 
                            "Error", 
                            JOptionPane.ERROR_MESSAGE);
                    }
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, 
                    "Error parsing payment amount.", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
            }
        }
        
        private void searchPayments(String query) {
            if (query.isEmpty()) {
                refreshTable();
                return;
            }
            
            paymentTableModel.setRowCount(0);
            for (Vector<Object> row : paymentData) {
                boolean matches = false;
                for (Object cell : row) {
                    if (cell.toString().toLowerCase().contains(query.toLowerCase())) {
                        matches = true;
                        break;
                    }
                }
                if (matches) {
                    paymentTableModel.addRow(row);
                }
            }
            updateInfoPanel();
        }
        
        private void filterPayments(String filter) {
            if (filter.equals("All")) {
                refreshTable();
                return;
            }
            
            paymentTableModel.setRowCount(0);
            for (Vector<Object> row : paymentData) {
                boolean include = false;
                
                try {
                    String dueStr = row.get(1).toString().replace(",", "");
                    String paidStr = row.get(2).toString().replace(",", "");
                    
                    double due = Double.parseDouble(dueStr);
                    double paid = Double.parseDouble(paidStr);
                    
                    switch (filter) {
                        case "Paid":
                            include = (paid >= due);
                            break;
                        case "Partial":
                            include = (paid > 0 && paid < due);
                            break;
                        case "Pending":
                            include = (paid == 0);
                            break;
                        case "Overdue":
                            // Simple overdue logic (for demo)
                            String remarks = row.get(3).toString().toLowerCase();
                            include = remarks.contains("danger") || remarks.contains("overdue");
                            break;
                    }
                } catch (NumberFormatException e) {
                    // Skip if amount parsing fails
                }
                
                if (include) {
                    paymentTableModel.addRow(row);
                }
            }
            updateInfoPanel();
        }
        
        private void generateInvoice() {
            int selectedRow = paymentTable.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, 
                    "Please select a payment to generate invoice.", 
                    "No Selection", 
                    JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            Vector<Object> row = paymentData.get(selectedRow);
            
            String invoice = String.format(
                "<html><div style='width:600px; padding:25px; font-family: Arial, sans-serif;'>" +
                "<div style='text-align:center; border-bottom: 3px solid #2C3E50; padding-bottom: 20px; margin-bottom: 25px;'>" +
                "<h1 style='color:#2C3E50; margin:0;'>PARKING MANAGEMENT SYSTEM</h1>" +
                "<h3 style='color:#7F8C8D; margin:10px 0;'>INVOICE</h3>" +
                "</div>" +
                "<table style='width:100%%; margin-bottom:20px;'>" +
                "<tr><td style='width:50%%; vertical-align:top;'>" +
                "<h4 style='margin:0 0 10px 0; color:#2C3E50;'>Bill To:</h4>" +
                "<p style='margin:5px 0; font-size:14px;'>%s<br>" +
                "Customer ID: CUST-%03d<br>" +
                "Date: %s</p>" +
                "</td><td style='width:50%%; vertical-align:top; text-align:right;'>" +
                "<h4 style='margin:0 0 10px 0; color:#2C3E50;'>Invoice Details:</h4>" +
                "<p style='margin:5px 0; font-size:14px;'>Invoice #: %s<br>" +
                "Payment Method: %s<br>" +
                "Status: %s</p>" +
                "</td></tr>" +
                "</table>" +
                "<table style='width:100%%; border-collapse: collapse; margin:20px 0;'>" +
                "<thead><tr style='background:#34495E; color:white;'>" +
                "<th style='padding:12px; text-align:left;'>Description</th>" +
                "<th style='padding:12px; text-align:right;'>Amount Due</th>" +
                "<th style='padding:12px; text-align:right;'>Amount Paid</th>" +
                "<th style='padding:12px; text-align:right;'>Balance</th>" +
                "</tr></thead>" +
                "<tbody><tr style='border-bottom:1px solid #ddd;'>" +
                "<td style='padding:12px;'>Parking Services</td>" +
                "<td style='padding:12px; text-align:right;'>$%s</td>" +
                "<td style='padding:12px; text-align:right;'>$%s</td>" +
                "<td style='padding:12px; text-align:right;'>$%s</td>" +
                "</tr></tbody>" +
                "</table>" +
                "<div style='margin-top:30px; padding:20px; background:#ECF0F1; border-radius:5px;'>" +
                "<p style='margin:0; font-size:14px;'><b>Remarks:</b> %s</p>" +
                "</div>" +
                "<div style='margin-top:30px; text-align:center; font-size:12px; color:#7F8C8D;'>" +
                "<p>Thank you for choosing our parking services.<br>" +
                "For any inquiries, please contact: support@parkingsystem.com</p>" +
                "</div>" +
                "</div></html>",
                row.get(6), selectedRow + 1, row.get(4), row.get(0), row.get(5),
                (Double.parseDouble(row.get(2).toString().replace(",", "")) >= 
                Double.parseDouble(row.get(1).toString().replace(",", ""))) ? "PAID" : "PENDING",
                row.get(1), row.get(2), 
                currencyFormat.format(Double.parseDouble(row.get(1).toString().replace(",", "")) - 
                                    Double.parseDouble(row.get(2).toString().replace(",", ""))),
                row.get(3)
            );
            
            JOptionPane.showMessageDialog(this, invoice, "Invoice: " + row.get(0), JOptionPane.INFORMATION_MESSAGE);
        }
        
        private void generateFinancialReport() {
            double totalDue = 0;
            double totalPaid = 0;
            int totalPayments = paymentData.size();
            int paidCount = 0;
            int partialCount = 0;
            int pendingCount = 0;
            
            Map<String, Double> paymentMethods = new HashMap<>();
            Map<String, Double> customerTotals = new HashMap<>();
            
            for (Vector<Object> row : paymentData) {
                try {
                    String dueStr = row.get(1).toString().replace(",", "");
                    String paidStr = row.get(2).toString().replace(",", "");
                    String method = row.get(5).toString();
                    String customer = row.get(6).toString();
                    
                    double due = Double.parseDouble(dueStr);
                    double paid = Double.parseDouble(paidStr);
                    
                    totalDue += due;
                    totalPaid += paid;
                    
                    // Count payment status
                    if (paid == 0) pendingCount++;
                    else if (paid < due) partialCount++;
                    else if (paid >= due) paidCount++;
                    
                    // Track payment methods
                    paymentMethods.put(method, paymentMethods.getOrDefault(method, 0.0) + paid);
                    
                    // Track customer totals
                    customerTotals.put(customer, customerTotals.getOrDefault(customer, 0.0) + paid);
                    
                } catch (NumberFormatException e) {
                    // Skip invalid amounts
                }
            }
            
            double balance = totalDue - totalPaid;
            double collectionRate = (totalDue > 0) ? (totalPaid / totalDue * 100) : 0;
            
            // Find top payment method
            String topMethod = "";
            double topMethodAmount = 0;
            for (Map.Entry<String, Double> entry : paymentMethods.entrySet()) {
                if (entry.getValue() > topMethodAmount) {
                    topMethod = entry.getKey();
                    topMethodAmount = entry.getValue();
                }
            }
            
            // Find top customer
            String topCustomer = "";
            double topCustomerAmount = 0;
            for (Map.Entry<String, Double> entry : customerTotals.entrySet()) {
                if (entry.getValue() > topCustomerAmount) {
                    topCustomer = entry.getKey();
                    topCustomerAmount = entry.getValue();
                }
            }
            
            String report = String.format(
                "<html><div style='width:600px; padding:25px; font-family: Arial, sans-serif;'>" +
                "<div style='text-align:center; border-bottom: 3px solid #2C3E50; padding-bottom: 20px; margin-bottom: 25px;'>" +
                "<h1 style='color:#2C3E50; margin:0;'>FINANCIAL REPORT</h1>" +
                "<h3 style='color:#7F8C8D; margin:10px 0;'>%s</h3>" +
                "</div>" +
                "<table style='width:100%%; font-size:14px; border-collapse: collapse; margin-bottom:20px;'>" +
                "<tr><td style='padding:10px; border-bottom:1px solid #eee;'><b>Total Revenue Expected:</b></td><td style='padding:10px; border-bottom:1px solid #eee; text-align:right; color:#2C3E50;'>$%s</td></tr>" +
                "<tr><td style='padding:10px; border-bottom:1px solid #eee;'><b>Total Revenue Collected:</b></td><td style='padding:10px; border-bottom:1px solid #eee; text-align:right; color:#27AE60;'>$%s</td></tr>" +
                "<tr><td style='padding:10px; border-bottom:1px solid #eee;'><b>Outstanding Balance:</b></td><td style='padding:10px; border-bottom:1px solid #eee; text-align:right; color:%s;'>$%s</td></tr>" +
                "<tr><td style='padding:10px; border-bottom:1px solid #eee;'><b>Collection Rate:</b></td><td style='padding:10px; border-bottom:1px solid #eee; text-align:right; color:%s;'>%.1f%%</td></tr>" +
                "</table>" +
                "<h4 style='color:#2C3E50; margin:20px 0 10px 0;'>Payment Status Breakdown:</h4>" +
                "<table style='width:100%%; font-size:14px; border-collapse: collapse; margin-bottom:20px;'>" +
                "<tr><td style='padding:8px;'>✅ Paid in Full:</td><td style='padding:8px; text-align:right;'>%d (%.1f%%)</td></tr>" +
                "<tr><td style='padding:8px;'>⚠️ Partial Payments:</td><td style='padding:8px; text-align:right;'>%d (%.1f%%)</td></tr>" +
                "<tr><td style='padding:8px;'>⏳ Pending Payments:</td><td style='padding:8px; text-align:right;'>%d (%.1f%%)</td></tr>" +
                "</table>" +
                "<h4 style='color:#2C3E50; margin:20px 0 10px 0;'>Key Insights:</h4>" +
                "<ul style='font-size:14px; color:#555;'>" +
                "<li>Top Payment Method: <b>%s</b> ($%s)</li>" +
                "<li>Top Customer: <b>%s</b> ($%s)</li>" +
                "<li>Average Payment: <b>$%s</b></li>" +
                "</ul>" +
                "<div style='margin-top:30px; padding:15px; background:#ECF0F1; border-radius:5px;'>" +
                "<p style='margin:0; font-size:13px; color:#2C3E50;'>" +
                "<b>Recommendations:</b><br>" +
                "%s" +
                "</p>" +
                "</div>" +
                "</div></html>",
                new SimpleDateFormat("MMMM yyyy").format(new Date()),
                currencyFormat.format(totalDue),
                currencyFormat.format(totalPaid),
                (balance > 0) ? "#E74C3C" : "#27AE60",
                currencyFormat.format(Math.abs(balance)),
                (collectionRate >= 90) ? "#27AE60" : (collectionRate >= 70) ? "#F39C12" : "#E74C3C",
                collectionRate,
                paidCount, (paidCount * 100.0 / totalPayments),
                partialCount, (partialCount * 100.0 / totalPayments),
                pendingCount, (pendingCount * 100.0 / totalPayments),
                topMethod, currencyFormat.format(topMethodAmount),
                topCustomer, currencyFormat.format(topCustomerAmount),
                currencyFormat.format(totalPaid / Math.max(1, paidCount + partialCount)),
                (collectionRate < 70) ? "⚠️ Low collection rate - follow up on pending payments" :
                (collectionRate < 90) ? "📈 Good performance - focus on partial payments" :
                "✅ Excellent collection rate - maintain current strategies"
            );
            
            JOptionPane.showMessageDialog(this, report, "Financial Report", JOptionPane.INFORMATION_MESSAGE);
        }
        
        // Public methods to access payment data
        public int getTotalPayments() {
            return paymentData.size();
        }
        
        public Vector<Vector<Object>> getPaymentData() {
            return paymentData;
        }
    }