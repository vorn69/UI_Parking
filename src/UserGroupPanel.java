// UserGroupPanel.java - Corrected to match image layout
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.table.*;

public class UserGroupPanel extends JPanel {
    
    // Color constants
    private final Color MAIN_BG = new Color(245, 247, 250);
    private final Color CARD_BG = Color.WHITE;
    private final Color TEXT_BLACK = Color.BLACK;
    private final Color TEXT_GRAY = new Color(120, 120, 120);
    private final Color TEXT_WHITE = Color.WHITE;
    private final Color ACCENT_BLUE = new Color(0, 122, 255);
    private final Color ACCENT_GREEN = new Color(52, 199, 89);
    private final Color BORDER_COLOR = new Color(230, 230, 230);
    private final Color BOTTOM_BG = Color.BLACK;
    private final Color BOTTOM_TEXT = Color.WHITE;
    
    // Components
    private JTable userGroupTable;
    private DefaultTableModel tableModel;
    private JTextField groupNameField;
    private JTextArea descriptionArea;
    private JCheckBox allowAddCheck, allowEditCheck, allowDeleteCheck;
    private JCheckBox allowPrintCheck, allowImportCheck, allowExportCheck;
    
    // Sample data
    private Object[][] sampleData = {
        {"Admin...", "Full", true, true, true, true, true, true}
    };
    
    private String[] columnNames = {
        "Gro...", "Des...", "Add", "Edit", "Dele...", "Print", "Imp...", "Exp..."
    };
    
    public UserGroupPanel() {
        setLayout(new BorderLayout());
        setBackground(MAIN_BG);
        initializeComponents();
        setupLayout();
        loadSampleData();
        addBottomPanel();
    }
    
    private void initializeComponents() {
        // Create table with truncated column names as shown in image
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public Class<?> getColumnClass(int column) {
                return column == 0 ? String.class : 
                       column == 1 ? String.class : 
                       Boolean.class;
            }
            
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        userGroupTable = new JTable(tableModel);
        userGroupTable.setRowHeight(40);
        userGroupTable.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        userGroupTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        userGroupTable.getTableHeader().setBackground(new Color(248, 249, 250));
        userGroupTable.getTableHeader().setForeground(TEXT_BLACK);
        userGroupTable.setShowGrid(true);
        userGroupTable.setGridColor(new Color(240, 240, 240));
        userGroupTable.setSelectionBackground(new Color(220, 240, 255));
        userGroupTable.setSelectionForeground(TEXT_BLACK);
        
        // Set column widths
        userGroupTable.getColumnModel().getColumn(0).setPreferredWidth(100); // Gro...
        userGroupTable.getColumnModel().getColumn(1).setPreferredWidth(80);  // Des...
        userGroupTable.getColumnModel().getColumn(2).setPreferredWidth(60);  // Add
        userGroupTable.getColumnModel().getColumn(3).setPreferredWidth(60);  // Edit
        userGroupTable.getColumnModel().getColumn(4).setPreferredWidth(70);  // Dele...
        userGroupTable.getColumnModel().getColumn(5).setPreferredWidth(60);  // Print
        userGroupTable.getColumnModel().getColumn(6).setPreferredWidth(70);  // Imp...
        userGroupTable.getColumnModel().getColumn(7).setPreferredWidth(70);  // Exp...
        
        // Center boolean columns
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        for (int i = 2; i < columnNames.length; i++) {
            userGroupTable.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }
        
        // Create form components
        groupNameField = createTextField("Enter Group Name...");
        descriptionArea = createTextArea("Enter description...");
        
        // Create checkboxes with text from image
        allowAddCheck = createCheckBox("Allow Add");
        allowEditCheck = createCheckBox("Allow Edit");
        allowDeleteCheck = createCheckBox("Allow Delete");
        allowPrintCheck = createCheckBox("Allow Print");
        allowImportCheck = createCheckBox("Allow Import");
        allowExportCheck = createCheckBox("Allow Export");
    }
    
    private void setupLayout() {
        // Main container
        JPanel mainContainer = new JPanel(new BorderLayout());
        mainContainer.setBackground(MAIN_BG);
        mainContainer.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Title
        JLabel titleLabel = new JLabel("User-Group Data table");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titleLabel.setForeground(TEXT_BLACK);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        mainContainer.add(titleLabel, BorderLayout.NORTH);
        
        // Content panel (table on left, form on right)
        JPanel contentPanel = new JPanel(new GridBagLayout());
        contentPanel.setBackground(MAIN_BG);
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;
        gbc.insets = new Insets(0, 0, 0, 10);
        
        // Left panel - Table
        JPanel tablePanel = createTablePanel();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 1;
        contentPanel.add(tablePanel, gbc);
        
        // Right panel - Form
        JPanel formPanel = createFormPanel();
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.gridwidth = 1;
        gbc.insets = new Insets(0, 10, 0, 0);
        contentPanel.add(formPanel, gbc);
        
        mainContainer.add(contentPanel, BorderLayout.CENTER);
        add(mainContainer, BorderLayout.CENTER);
    }
    
    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(CARD_BG);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_COLOR, 1),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        
        // Add table scroll pane
        JScrollPane tableScroll = new JScrollPane(userGroupTable);
        tableScroll.setBorder(BorderFactory.createLineBorder(BORDER_COLOR));
        panel.add(tableScroll, BorderLayout.CENTER);
        
        // Table footer with entries count
        JLabel entriesLabel = new JLabel("Showing 1 to 1 of 1 entries");
        entriesLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        entriesLabel.setForeground(TEXT_GRAY);
        entriesLabel.setBorder(BorderFactory.createEmptyBorder(15, 0, 0, 0));
        panel.add(entriesLabel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JPanel createFormPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(CARD_BG);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_COLOR, 1),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));
        
        JLabel formTitle = new JLabel("Add User Group");
        formTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        formTitle.setForeground(TEXT_BLACK);
        formTitle.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        panel.add(formTitle, BorderLayout.NORTH);
        
        // Form content
        JPanel formContent = new JPanel();
        formContent.setLayout(new BoxLayout(formContent, BoxLayout.Y_AXIS));
        formContent.setBackground(CARD_BG);
        
        // Group Name field
        formContent.add(Box.createVerticalStrut(10));
        groupNameField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        formContent.add(groupNameField);
        
        // Description label
        formContent.add(Box.createVerticalStrut(20));
        JLabel descLabel = new JLabel("Description");
        descLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        descLabel.setForeground(TEXT_BLACK);
        descLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        formContent.add(descLabel);
        
        // Description text area
        formContent.add(Box.createVerticalStrut(5));
        JScrollPane descScroll = new JScrollPane(descriptionArea);
        descScroll.setMaximumSize(new Dimension(Integer.MAX_VALUE, 100));
        descScroll.setBorder(BorderFactory.createLineBorder(BORDER_COLOR));
        descScroll.setAlignmentX(Component.LEFT_ALIGNMENT);
        formContent.add(descScroll);
        
        // Permissions label
        formContent.add(Box.createVerticalStrut(20));
        JLabel permLabel = new JLabel("Permissions");
        permLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        permLabel.setForeground(TEXT_BLACK);
        permLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        formContent.add(permLabel);
        
        // Permissions checkboxes (2 columns)
        formContent.add(Box.createVerticalStrut(10));
        JPanel checkPanel = new JPanel(new GridLayout(3, 2, 15, 10));
        checkPanel.setBackground(CARD_BG);
        checkPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 120));
        checkPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        checkPanel.add(allowAddCheck);
        checkPanel.add(allowEditCheck);
        checkPanel.add(allowDeleteCheck);
        checkPanel.add(allowPrintCheck);
        checkPanel.add(allowImportCheck);
        checkPanel.add(allowExportCheck);
        
        formContent.add(checkPanel);
        
        // Buttons panel
        formContent.add(Box.createVerticalStrut(30));
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        buttonPanel.setBackground(CARD_BG);
        buttonPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
        buttonPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JButton clearButton = new JButton("Clear");
        clearButton.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        clearButton.setBackground(new Color(248, 249, 250));
        clearButton.setForeground(TEXT_BLACK);
        clearButton.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_COLOR),
            BorderFactory.createEmptyBorder(8, 20, 8, 20)
        ));
        clearButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        clearButton.setFocusPainted(false);
        clearButton.addActionListener(e -> clearForm());
        
        JButton addButton = new JButton("Add Group");
        addButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        addButton.setBackground(ACCENT_GREEN);
        addButton.setForeground(TEXT_WHITE);
        addButton.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));
        addButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        addButton.setFocusPainted(false);
        addButton.addActionListener(e -> addUserGroup());
        
        buttonPanel.add(clearButton);
        buttonPanel.add(addButton);
        formContent.add(buttonPanel);
        
        // Add vertical glue to push everything to top
        formContent.add(Box.createVerticalGlue());
        
        panel.add(formContent, BorderLayout.CENTER);
        return panel;
    }
    
    private JTextField createTextField(String placeholder) {
        JTextField field = new JTextField();
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_COLOR),
            BorderFactory.createEmptyBorder(12, 15, 12, 15)
        ));
        
        field.setText(placeholder);
        field.setForeground(TEXT_GRAY);
        
        field.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (field.getText().equals(placeholder)) {
                    field.setText("");
                    field.setForeground(TEXT_BLACK);
                }
            }
            
            @Override
            public void focusLost(FocusEvent e) {
                if (field.getText().isEmpty()) {
                    field.setText(placeholder);
                    field.setForeground(TEXT_GRAY);
                }
            }
        });
        
        return field;
    }
    
    private JTextArea createTextArea(String placeholder) {
        JTextArea area = new JTextArea(3, 20);
        area.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        
        area.setText(placeholder);
        area.setForeground(TEXT_GRAY);
        
        area.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (area.getText().equals(placeholder)) {
                    area.setText("");
                    area.setForeground(TEXT_BLACK);
                }
            }
            
            @Override
            public void focusLost(FocusEvent e) {
                if (area.getText().isEmpty()) {
                    area.setText(placeholder);
                    area.setForeground(TEXT_GRAY);
                }
            }
        });
        
        return area;
    }
    
    private JCheckBox createCheckBox(String text) {
        JCheckBox checkBox = new JCheckBox(text);
        checkBox.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        checkBox.setBackground(CARD_BG);
        checkBox.setForeground(TEXT_BLACK);
        checkBox.setFocusPainted(false);
        checkBox.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return checkBox;
    }
    
    private void loadSampleData() {
        tableModel.setRowCount(0);
        for (Object[] row : sampleData) {
            tableModel.addRow(row);
        }
    }
    
    private void addUserGroup() {
        String name = groupNameField.getText().equals("Enter Group Name...") ? "" : groupNameField.getText();
        String description = descriptionArea.getText().equals("Enter description...") ? "" : descriptionArea.getText();
        
        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Please enter a group name!", 
                "Validation Error", 
                JOptionPane.WARNING_MESSAGE);
            groupNameField.requestFocus();
            return;
        }
        
        // Truncate for table display (like in the image)
        String displayName = name.length() > 6 ? name.substring(0, 6) + "..." : name;
        String displayDesc = description.length() > 3 ? description.substring(0, 3) + "..." : 
                            (description.isEmpty() ? "..." : description);
        
        Object[] newRow = {
            displayName,
            displayDesc,
            allowAddCheck.isSelected(),
            allowEditCheck.isSelected(),
            allowDeleteCheck.isSelected(),
            allowPrintCheck.isSelected(),
            allowImportCheck.isSelected(),
            allowExportCheck.isSelected()
        };
        
        tableModel.addRow(newRow);
        clearForm();
        
        JOptionPane.showMessageDialog(this, 
            "User group '" + name + "' has been added successfully!", 
            "Success", 
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void clearForm() {
        groupNameField.setText("Enter Group Name...");
        groupNameField.setForeground(TEXT_GRAY);
        
        descriptionArea.setText("Enter description...");
        descriptionArea.setForeground(TEXT_GRAY);
        
        allowAddCheck.setSelected(false);
        allowEditCheck.setSelected(false);
        allowDeleteCheck.setSelected(false);
        allowPrintCheck.setSelected(false);
        allowImportCheck.setSelected(false);
        allowExportCheck.setSelected(false);
        
        groupNameField.requestFocus();
    }
    
    private void addBottomPanel() {
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBackground(BOTTOM_BG);
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        
        JLabel infoLabel = new JLabel("👥 User Groups: 1 Active | 📊 Permissions: 6 Total | 🔄 Last Updated: Just now");
        infoLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        infoLabel.setForeground(BOTTOM_TEXT);
        bottomPanel.add(infoLabel, BorderLayout.WEST);
        
        JButton refreshButton = new JButton("🔄 Refresh");
        refreshButton.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        refreshButton.setBackground(new Color(60, 60, 60));
        refreshButton.setForeground(BOTTOM_TEXT);
        refreshButton.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));
        refreshButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        refreshButton.setFocusPainted(false);
        refreshButton.addActionListener(e -> refreshTable());
        
        bottomPanel.add(refreshButton, BorderLayout.EAST);
        add(bottomPanel, BorderLayout.SOUTH);
    }
    
    public void refreshTable() {
        loadSampleData();
        clearForm();
        JOptionPane.showMessageDialog(this, 
            "User groups refreshed successfully!", 
            "Refresh Complete", 
            JOptionPane.INFORMATION_MESSAGE);
    }
}