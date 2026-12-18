
package SmartCropCalendar;

import javax.swing.*;
import javax.swing.table.*;
import javax.swing.border.EmptyBorder;
import javax.swing.RowFilter;

import java.awt.*;
import java.util.List;

public class ResearcherDashboard extends JFrame {

    // ================= COLORS =================

    private final Color GREEN = new Color(22, 163, 74);
    private final Color DARK = new Color(15, 55, 40);
    private final Color BG = new Color(244, 248, 246);
    private final Color WHITE = Color.WHITE;
    private final Color BLUE = new Color(37, 99, 235);
    private final Color PURPLE = new Color(124, 58, 237);
    private final Color ORANGE = new Color(234, 142, 20);
    private final Color RED = new Color(220, 53, 69);

    private final User user;

    // ================= TABLE MODELS =================

    private final DefaultTableModel cropModel =
            new DefaultTableModel(
                    new String[]{"Crop", "Season", "Planting",
                            "Fertilizer", "Irrigation", "Harvest"}, 0) {

                @Override
                public boolean isCellEditable(int r, int c) {
                    return false;
                }
            };

    private final DefaultTableModel requestModel =
            new DefaultTableModel(
                    new String[]{"Farmer", "Title", "Description",
                            "Status", "Reply"}, 0) {

                @Override
                public boolean isCellEditable(int r, int c) {
                    return false;
                }
            };

    private final JTable cropTable = new JTable(cropModel);
    private final JTable requestTable = new JTable(requestModel);

    private TableRowSorter<DefaultTableModel> cropSorter;
    private TableRowSorter<DefaultTableModel> requestSorter;

    // ================= DASHBOARD LABELS =================

    private JLabel cropCount;
    private JLabel requestCount;
    private JLabel pendingCount;
    private JLabel repliedCount;

    private JLabel pageTitle;

    private JButton dashboardButton;
    private JButton cropButton;
    private JButton requestButton;

    private final CardLayout cardLayout = new CardLayout();
    private final JPanel mainContent = new JPanel(cardLayout);

    // ================= CONSTRUCTOR =================

    public ResearcherDashboard(User user) {

        this.user = user;

        setTitle("SmartCropCalendar - Researcher Panel");
        setSize(1350, 800);
        setMinimumSize(new Dimension(950, 650));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        getContentPane().setBackground(BG);
        setLayout(new BorderLayout());

        createSidebar();
        createMainContent();

        loadCrops();
        loadRequests();
        updateStatistics();

        showPage("dashboard", dashboardButton, "Dashboard");
        
        cropTable.setForeground(Color.BLACK);
        cropTable.setSelectionForeground(Color.BLACK);
        cropTable.getTableHeader().setForeground(Color.BLACK);

        requestTable.setForeground(Color.BLACK);
        requestTable.setSelectionForeground(Color.BLACK);
        requestTable.getTableHeader().setForeground(Color.BLACK);
    }

    // ================= SIDEBAR =================

    private void createSidebar() {

        JPanel sidebar = new JPanel();
        sidebar.setBackground(DARK);
        sidebar.setPreferredSize(new Dimension(235, 0));
        sidebar.setLayout(new BorderLayout());

        JPanel top = new JPanel();
        top.setBackground(DARK);
        top.setLayout(new BoxLayout(top, BoxLayout.Y_AXIS));

        JLabel logo = new JLabel("  SMARTCROP");
        logo.setForeground(WHITE);
        logo.setFont(new Font("Arial", Font.BOLD, 24));
        logo.setBorder(new EmptyBorder(30, 10, 5, 5));

        JLabel subtitle = new JLabel("  Agriculture Management");
        subtitle.setForeground(new Color(170, 210, 185));
        subtitle.setFont(new Font("Arial", Font.PLAIN, 12));
        subtitle.setBorder(new EmptyBorder(0, 15, 35, 5));

        top.add(logo);
        top.add(subtitle);

        JPanel menu = new JPanel();
        menu.setBackground(DARK);
        menu.setLayout(new BoxLayout(menu, BoxLayout.Y_AXIS));

        dashboardButton = createMenuButton("▦   Dashboard");
        cropButton = createMenuButton("🌱   Crop Management");
        requestButton = createMenuButton("✉   Farmer Requests");

        dashboardButton.addActionListener(e ->
                showPage("dashboard", dashboardButton, "Dashboard"));

        cropButton.addActionListener(e -> {
            loadCrops();
            showPage("crops", cropButton, "Crop Management");
        });

        requestButton.addActionListener(e -> {
            loadRequests();
            showPage("requests", requestButton, "Farmer Requests");
        });

        menu.add(dashboardButton);
        menu.add(cropButton);
        menu.add(requestButton);

        JPanel bottom = new JPanel();
        bottom.setBackground(DARK);
        bottom.setLayout(new BoxLayout(bottom, BoxLayout.Y_AXIS));

        JLabel researcher = new JLabel("  RESEARCHER");
        researcher.setForeground(new Color(170, 210, 185));
        researcher.setFont(new Font("Arial", Font.BOLD, 11));

        JLabel name = new JLabel("  " + user.getName());
        name.setForeground(WHITE);
        name.setFont(new Font("Arial", Font.BOLD, 14));

        JButton logout = createButton("Logout", RED);
        logout.setMaximumSize(new Dimension(190, 42));
        logout.setAlignmentX(Component.CENTER_ALIGNMENT);

        logout.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to logout?",
                    "Logout",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirm == JOptionPane.YES_OPTION) {
                dispose();
                new LoginFrame().setVisible(true);
            }
        });

        bottom.add(researcher);
        bottom.add(Box.createVerticalStrut(8));
        bottom.add(name);
        bottom.add(Box.createVerticalStrut(25));
        bottom.add(logout);
        bottom.add(Box.createVerticalStrut(25));

        sidebar.add(top, BorderLayout.NORTH);
        sidebar.add(menu, BorderLayout.CENTER);
        sidebar.add(bottom, BorderLayout.SOUTH);

        add(sidebar, BorderLayout.WEST);
    }

    // ================= MAIN CONTENT =================

    private void createMainContent() {

        JPanel container = new JPanel(new BorderLayout());
        container.setBackground(BG);

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(WHITE);
        header.setBorder(new EmptyBorder(18, 25, 18, 25));

        pageTitle = new JLabel("Dashboard");
        pageTitle.setFont(new Font("Arial", Font.BOLD, 25));
        pageTitle.setForeground(DARK);

        JLabel welcome = new JLabel(
                "Welcome back, " + user.getName() + "  |  Researcher"
        );

        welcome.setForeground(new Color(100, 116, 139));
        welcome.setFont(new Font("Arial", Font.PLAIN, 13));

        JPanel titlePanel = new JPanel(new GridLayout(2, 1, 0, 5));
        titlePanel.setOpaque(false);
        titlePanel.add(pageTitle);
        titlePanel.add(welcome);

        header.add(titlePanel, BorderLayout.WEST);

        mainContent.setBackground(BG);

        mainContent.add(createDashboardPage(), "dashboard");
        mainContent.add(createCropPage(), "crops");
        mainContent.add(createRequestPage(), "requests");

        container.add(header, BorderLayout.NORTH);
        container.add(mainContent, BorderLayout.CENTER);

        add(container, BorderLayout.CENTER);
    }

    // ================= DASHBOARD PAGE =================

    private JPanel createDashboardPage() {

        JPanel page = new JPanel(new BorderLayout(20, 20));
        page.setBackground(BG);
        page.setBorder(new EmptyBorder(25, 25, 25, 25));

        JPanel top = new JPanel(new BorderLayout());
        top.setOpaque(false);

        JLabel heading = new JLabel("Overview");
        heading.setFont(new Font("Arial", Font.BOLD, 23));
        heading.setForeground(DARK);

        JLabel description = new JLabel(
                "Monitor your agriculture management activities."
        );
        description.setForeground(Color.GRAY);

        JPanel text = new JPanel(new GridLayout(2, 1, 0, 5));
        text.setOpaque(false);
        text.add(heading);
        text.add(description);

        top.add(text, BorderLayout.WEST);

        // STATISTICS

        JPanel stats = new JPanel(new GridLayout(1, 4, 15, 15));
        stats.setOpaque(false);

        cropCount = new JLabel("0");
        requestCount = new JLabel("0");
        pendingCount = new JLabel("0");
        repliedCount = new JLabel("0");

        stats.add(createStatCard(
                "TOTAL CROPS", cropCount, GREEN, "🌱"));

        stats.add(createStatCard(
                "FARMER REQUESTS", requestCount, BLUE, "✉"));

        stats.add(createStatCard(
                "PENDING", pendingCount, ORANGE, "◷"));

        stats.add(createStatCard(
                "REPLIED", repliedCount, PURPLE, "✓"));

        // QUICK ACTIONS

        JPanel quick = new JPanel(new GridLayout(1, 2, 15, 15));
        quick.setOpaque(false);

        JButton addCrop = createButton("+ Add New Crop", GREEN);
        JButton viewRequests = createButton("View Farmer Requests", BLUE);

        addCrop.addActionListener(e -> addCrop());
        viewRequests.addActionListener(e -> {
            loadRequests();
            showPage("requests", requestButton, "Farmer Requests");
        });

        quick.add(addCrop);
        quick.add(viewRequests);

        JPanel center = new JPanel(new BorderLayout(15, 25));
        center.setOpaque(false);

        center.add(stats, BorderLayout.NORTH);
        center.add(createWelcomeCard(), BorderLayout.CENTER);

        JPanel bottom = new JPanel(new BorderLayout());
        bottom.setOpaque(false);
        bottom.add(quick, BorderLayout.NORTH);

        page.add(top, BorderLayout.NORTH);
        page.add(center, BorderLayout.CENTER);
        page.add(bottom, BorderLayout.SOUTH);

        return page;
    }

    // ================= WELCOME CARD =================

    private JPanel createWelcomeCard() {

        JPanel card = new JPanel(new BorderLayout(15, 15));
        card.setBackground(WHITE);
        card.setBorder(new EmptyBorder(30, 30, 30, 30));

        JLabel title = new JLabel("Smart Agriculture Management");
        title.setFont(new Font("Arial", Font.BOLD, 25));
        title.setForeground(GREEN);

        JTextArea info = new JTextArea(
                "Manage crop information, monitor farmer requests "
                + "and provide useful agricultural guidance.\n\n"
                + "Use the navigation panel to manage your activities."
        );

        info.setFont(new Font("Arial", Font.PLAIN, 15));
        info.setForeground(new Color(80, 90, 85));
        info.setEditable(false);
        info.setOpaque(false);
        info.setLineWrap(true);
        info.setWrapStyleWord(true);

        card.add(title, BorderLayout.NORTH);
        card.add(info, BorderLayout.CENTER);

        return card;
    }

    // ================= STAT CARD =================

    private JPanel createStatCard(
            String title, JLabel value, Color color, String icon) {

        JPanel card = new JPanel(new BorderLayout(10, 15));

        card.setBackground(WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 5, 0, 0, color),
                new EmptyBorder(18, 15, 18, 15)
        ));

        JLabel heading = new JLabel(icon + "  " + title);
        heading.setFont(new Font("Arial", Font.BOLD, 11));
        heading.setForeground(new Color(100, 116, 139));

        value.setFont(new Font("Arial", Font.BOLD, 34));
        value.setForeground(color);

        card.add(heading, BorderLayout.NORTH);
        card.add(value, BorderLayout.CENTER);

        return card;
    }

    // ================= CROP PAGE =================

    private JPanel createCropPage() {

        JPanel page = new JPanel(new BorderLayout(15, 15));
        page.setBackground(BG);
        page.setBorder(new EmptyBorder(20, 20, 20, 20));

        JPanel top = new JPanel(new BorderLayout(10, 10));
        top.setOpaque(false);

        JLabel title = new JLabel("Crop Database");
        title.setFont(new Font("Arial", Font.BOLD, 23));
        title.setForeground(DARK);

        JTextField search = new JTextField();
        search.setPreferredSize(new Dimension(250, 38));
        search.setFont(new Font("Arial", Font.PLAIN, 14));
        search.setToolTipText("Search crop name, season or planting");

        cropSorter = new TableRowSorter<>(cropModel);
        cropTable.setRowSorter(cropSorter);

        search.getDocument().addDocumentListener(
                new javax.swing.event.DocumentListener() {

            private void filter() {
                String value = search.getText().trim();

                if (value.isEmpty()) {
                    cropSorter.setRowFilter(null);
                } else {
                    cropSorter.setRowFilter(
                            RowFilter.regexFilter("(?i)" +
                                    java.util.regex.Pattern.quote(value))
                    );
                }
            }

            public void insertUpdate(
                    javax.swing.event.DocumentEvent e) {
                filter();
            }

            public void removeUpdate(
                    javax.swing.event.DocumentEvent e) {
                filter();
            }

            public void changedUpdate(
                    javax.swing.event.DocumentEvent e) {
                filter();
            }
        });

        top.add(title, BorderLayout.WEST);
        top.add(search, BorderLayout.EAST);

        styleTable(cropTable);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        buttons.setOpaque(false);

        JButton add = createButton("+ Add Crop", GREEN);
        JButton edit = createButton("Edit Crop", BLUE);
        JButton delete = createButton("Delete Crop", RED);
        JButton refresh = createButton("Refresh", PURPLE);

        buttons.add(add);
        buttons.add(edit);
        buttons.add(delete);
        buttons.add(refresh);

        add.addActionListener(e -> addCrop());
        edit.addActionListener(e -> editCrop());
        delete.addActionListener(e -> deleteCrop());
        refresh.addActionListener(e -> loadCrops());

        page.add(top, BorderLayout.NORTH);
        page.add(createTablePanel(cropTable), BorderLayout.CENTER);
        page.add(buttons, BorderLayout.SOUTH);

        return page;
    }

    // ================= REQUEST PAGE =================

    private JPanel createRequestPage() {

        JPanel page = new JPanel(new BorderLayout(15, 15));
        page.setBackground(BG);
        page.setBorder(new EmptyBorder(20, 20, 20, 20));

        JPanel top = new JPanel(new BorderLayout());
        top.setOpaque(false);

        JLabel title = new JLabel("Farmer Requests");
        title.setFont(new Font("Arial", Font.BOLD, 23));
        title.setForeground(DARK);

        JTextField search = new JTextField();
        search.setPreferredSize(new Dimension(250, 38));
        search.setToolTipText("Search farmer, title or status");

        requestSorter = new TableRowSorter<>(requestModel);
        requestTable.setRowSorter(requestSorter);

        search.getDocument().addDocumentListener(
                new javax.swing.event.DocumentListener() {

            private void filter() {
                String value = search.getText().trim();

                if (value.isEmpty()) {
                    requestSorter.setRowFilter(null);
                } else {
                    requestSorter.setRowFilter(
                            RowFilter.regexFilter("(?i)" +
                                    java.util.regex.Pattern.quote(value))
                    );
                }
            }

            public void insertUpdate(
                    javax.swing.event.DocumentEvent e) {
                filter();
            }

            public void removeUpdate(
                    javax.swing.event.DocumentEvent e) {
                filter();
            }

            public void changedUpdate(
                    javax.swing.event.DocumentEvent e) {
                filter();
            }
        });

        top.add(title, BorderLayout.WEST);
        top.add(search, BorderLayout.EAST);

        styleTable(requestTable);

        // COLOR STATUS

        requestTable.getColumnModel().getColumn(3)
                .setCellRenderer(new StatusRenderer());

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        buttons.setOpaque(false);

        JButton reply = createButton("Reply to Farmer", GREEN);
        JButton details = createButton("View Details", BLUE);
        JButton refresh = createButton("Refresh", PURPLE);

        buttons.add(reply);
        buttons.add(details);
        buttons.add(refresh);

        reply.addActionListener(e -> replyToFarmer());
        details.addActionListener(e -> viewRequest());

        refresh.addActionListener(e -> {
            loadRequests();
            updateStatistics();
        });

        page.add(top, BorderLayout.NORTH);
        page.add(createTablePanel(requestTable), BorderLayout.CENTER);
        page.add(buttons, BorderLayout.SOUTH);

        return page;
    }

    // ================= TABLE PANEL =================

    private JPanel createTablePanel(JTable table) {

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(WHITE);
        panel.setBorder(BorderFactory.createLineBorder(
                new Color(220, 230, 224)));

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(WHITE);

        panel.add(scroll, BorderLayout.CENTER);

        return panel;
    }

    // ================= TABLE STYLE =================

    private void styleTable(JTable table) {

        table.setRowHeight(38);
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.setForeground(new Color(50, 65, 55));
        table.setBackground(WHITE);

        table.setSelectionBackground(new Color(187, 247, 208));
        table.setSelectionForeground(DARK);

        table.setShowGrid(true);
        table.setGridColor(new Color(230, 238, 232));

        table.setAutoResizeMode(JTable.AUTO_RESIZE_SUBSEQUENT_COLUMNS);

        JTableHeader header = table.getTableHeader();
        header.setBackground(DARK);
        header.setForeground(WHITE);
        header.setFont(new Font("Arial", Font.BOLD, 13));
        header.setPreferredSize(new Dimension(0, 42));
        header.setReorderingAllowed(false);
    }

    // ================= STATUS RENDERER =================

    private class StatusRenderer extends DefaultTableCellRenderer {

        @Override
        public Component getTableCellRendererComponent(
                JTable table, Object value,
                boolean selected, boolean focus, int row, int column) {

            Component c = super.getTableCellRendererComponent(
                    table, value, selected, focus, row, column);

            if (!selected) {

                String status = String.valueOf(value);

                if (status.equalsIgnoreCase("Pending")) {
                    c.setForeground(ORANGE);
                } else if (status.equalsIgnoreCase("Replied")) {
                    c.setForeground(GREEN);
                }
            }

            setFont(new Font("Arial", Font.BOLD, 13));

            return c;
        }
    }

    // ================= BUTTON STYLE =================

    private JButton createButton(String text, Color color) {

        JButton button = new JButton(text);

        button.setBackground(color);
        button.setForeground(WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 13));

        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.setPreferredSize(new Dimension(155, 40));

        Color original = color;

        button.addMouseListener(new java.awt.event.MouseAdapter() {

            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                button.setBackground(original.darker());
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                button.setBackground(original);
            }
        });

        return button;
    }

    // ================= MENU BUTTON =================

    private JButton createMenuButton(String text) {

        JButton button = new JButton(text);

        button.setForeground(WHITE);
        button.setBackground(DARK);
        button.setFont(new Font("Arial", Font.BOLD, 13));

        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setFocusPainted(false);
        button.setBorderPainted(false);

        button.setMaximumSize(new Dimension(235, 52));
        button.setBorder(new EmptyBorder(12, 20, 12, 10));

        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return button;
    }

    // ================= NAVIGATION =================

    private void showPage(
            String page, JButton activeButton, String title) {

        cardLayout.show(mainContent, page);

        pageTitle.setText(title);

        JButton[] buttons = {
            dashboardButton, cropButton, requestButton
        };

        for (JButton b : buttons) {
            b.setBackground(DARK);
        }

        activeButton.setBackground(GREEN);
    }

    // ================= LOAD CROPS =================

    private void loadCrops() {

        cropModel.setRowCount(0);

        List<Crop> crops = DataStore.getCrops();

        for (Crop c : crops) {

            cropModel.addRow(new Object[]{
                c.getName(),
                c.getSeason(),
                c.getPlanting(),
                c.getFertilizer(),
                c.getIrrigation(),
                c.getHarvest()
            });
        }

        updateStatistics();
    }

    // ================= ADD CROP =================

    private void addCrop() {

        CropFormDialog dialog = new CropFormDialog(this, null);
        dialog.setVisible(true);

        if (dialog.getResult() != null) {

            List<Crop> crops = DataStore.getCrops();

            crops.add(dialog.getResult());

            DataStore.saveCrops(crops);

            loadCrops();

            JOptionPane.showMessageDialog(
                    this,
                    "Crop added successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    // ================= EDIT CROP =================

    private void editCrop() {

        int row = cropTable.getSelectedRow();

        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Select a crop first.");
            return;
        }

        row = cropTable.convertRowIndexToModel(row);

        List<Crop> crops = DataStore.getCrops();

        CropFormDialog dialog = new CropFormDialog(this, crops.get(row));
        dialog.setVisible(true);

        if (dialog.getResult() != null) {

            crops.get(row).updateFrom(dialog.getResult());

            DataStore.saveCrops(crops);

            loadCrops();

            JOptionPane.showMessageDialog(this, "Crop updated!");
        }
    }

    // ================= DELETE CROP =================

    private void deleteCrop() {

        int row = cropTable.getSelectedRow();

        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Select a crop first.");
            return;
        }

        row = cropTable.convertRowIndexToModel(row);

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this crop?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {

            List<Crop> crops = DataStore.getCrops();

            crops.remove(row);

            DataStore.saveCrops(crops);

            loadCrops();

            JOptionPane.showMessageDialog(this, "Crop deleted!");
        }
    }

    // ================= LOAD REQUESTS =================

    private void loadRequests() {

        requestModel.setRowCount(0);

        List<FarmerRequest> requests = DataStore.getRequests();

        for (FarmerRequest r : requests) {

            requestModel.addRow(new Object[]{
                r.getFarmerName(),
                r.getTitle(),
                r.getDescription(),
                r.getStatus(),
                r.getReply().isEmpty() ? "No Reply" : r.getReply()
            });
        }

        updateStatistics();
    }

    // ================= VIEW REQUEST =================

    private void viewRequest() {

        int row = requestTable.getSelectedRow();

        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Select a request first.");
            return;
        }

        row = requestTable.convertRowIndexToModel(row);

        List<FarmerRequest> requests = DataStore.getRequests();

        if (row >= requests.size()) return;

        FarmerRequest r = requests.get(row);

        JTextArea area = new JTextArea(
                "Farmer: " + r.getFarmerName()
                + "\nTitle: " + r.getTitle()
                + "\n\nDescription:\n" + r.getDescription()
                + "\n\nStatus: " + r.getStatus()
                + "\n\nReply:\n" + r.getReply()
        );

        area.setEditable(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setFont(new Font("Arial", Font.PLAIN, 14));
        area.setBorder(new EmptyBorder(12, 12, 12, 12));

        JOptionPane.showMessageDialog(
                this,
                new JScrollPane(area),
                "Request Details",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    // ================= REPLY TO FARMER =================

    private void replyToFarmer() {

        int row = requestTable.getSelectedRow();

        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Select a request first.");
            return;
        }

        row = requestTable.convertRowIndexToModel(row);

        List<FarmerRequest> requests = DataStore.getRequests();

        if (row >= requests.size()) return;

        FarmerRequest selected = requests.get(row);

        JTextArea replyArea = new JTextArea(7, 35);

        replyArea.setLineWrap(true);
        replyArea.setWrapStyleWord(true);
        replyArea.setFont(new Font("Arial", Font.PLAIN, 14));

        replyArea.setText(selected.getReply());

        int result = JOptionPane.showConfirmDialog(
                this,
                new JScrollPane(replyArea),
                "Reply to " + selected.getFarmerName(),
                JOptionPane.OK_CANCEL_OPTION
        );

        if (result == JOptionPane.OK_OPTION) {

            String reply = replyArea.getText().trim();

            if (reply.isEmpty()) {
                JOptionPane.showMessageDialog(
                        this, "Reply cannot be empty!");
                return;
            }

            selected.setReply(reply);

            DataStore.saveRequests(requests);

            loadRequests();

            JOptionPane.showMessageDialog(
                    this,
                    "Reply sent successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    // ================= STATISTICS =================

    private void updateStatistics() {

        if (cropCount == null) return;

        List<Crop> crops = DataStore.getCrops();
        List<FarmerRequest> requests = DataStore.getRequests();

        int pending = 0;
        int replied = 0;

        for (FarmerRequest r : requests) {

            if ("Pending".equalsIgnoreCase(r.getStatus())) {
                pending++;
            } else if ("Replied".equalsIgnoreCase(r.getStatus())) {
                replied++;
            }
        }

        cropCount.setText(String.valueOf(crops.size()));
        requestCount.setText(String.valueOf(requests.size()));
        pendingCount.setText(String.valueOf(pending));
        repliedCount.setText(String.valueOf(replied));
    }
}
