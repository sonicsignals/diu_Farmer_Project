package SmartCropCalendar;

import javax.swing.*;
import javax.swing.table.*;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

import java.awt.*;
import java.util.List;
import java.util.regex.Pattern;

public class FarmerDashboard extends JFrame {

    private static final long serialVersionUID = -9176554177075700350L;
	// ================= COLORS =================

    private final Color DARK = new Color(15, 55, 40);
    private final Color GREEN = new Color(22, 163, 74);
    private final Color LIGHT_GREEN = new Color(220, 252, 231);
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
                    new String[]{
                        "Crop", "Season", "Planting",
                        "Fertilizer", "Irrigation", "Harvest"
                    }, 0) {

        @Override
        public boolean isCellEditable(int r, int c) {
            return false;
        }
    };
    
    
    

    private final DefaultTableModel requestModel =
            new DefaultTableModel(
                    new String[]{
                        "Title", "Description", "Status", "Researcher Reply"
                    }, 0) {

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

    private JTextArea details;

    // ================= CONSTRUCTOR =================

    public FarmerDashboard(User user) {

        this.user = user;

        setTitle("SmartCropCalendar - Farmer Dashboard");
        setSize(1350, 800);
        setMinimumSize(new Dimension(950, 650));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        getContentPane().setBackground(BG);
        setLayout(new BorderLayout());

        createSidebar();
        createMainContent();

        loadCrops("");
        loadMyRequests();

        updateStatistics();

        showPage("dashboard", dashboardButton, "Farmer Dashboard");
        cropTable.setForeground(Color.BLACK);
        cropTable.setSelectionForeground(Color.BLACK);
        cropTable.getTableHeader().setForeground(Color.BLACK);
        
        requestTable.setForeground(Color.BLACK);
        requestTable.setSelectionForeground(Color.BLACK);
        requestTable.getTableHeader().setForeground(Color.BLACK);
        
    }

    // ================= SIDEBAR =================

    private void createSidebar() {

        JPanel sidebar = new JPanel(new BorderLayout());

        sidebar.setBackground(DARK);
        sidebar.setPreferredSize(new Dimension(225, 0));

        JPanel top = new JPanel();
        top.setBackground(DARK);
        top.setLayout(new BoxLayout(top, BoxLayout.Y_AXIS));

        JLabel logo = new JLabel("  SMARTCROP");
        logo.setForeground(WHITE);
        logo.setFont(new Font("Arial", Font.BOLD, 24));
        logo.setBorder(new EmptyBorder(30, 10, 5, 5));

        JLabel subtitle = new JLabel("  Smart Agriculture Platform");
        subtitle.setForeground(new Color(170, 210, 185));
        subtitle.setFont(new Font("Arial", Font.PLAIN, 12));
        subtitle.setBorder(new EmptyBorder(0, 15, 35, 5));

        top.add(logo);
        top.add(subtitle);

        JPanel menu = new JPanel();
        menu.setBackground(DARK);
        menu.setLayout(new BoxLayout(menu, BoxLayout.Y_AXIS));

        dashboardButton = createMenuButton("▦   Dashboard");
        cropButton = createMenuButton("🌱   Browse Crops");
        requestButton = createMenuButton("✉   My Requests");

        dashboardButton.addActionListener(e ->
                showPage("dashboard", dashboardButton, "Farmer Dashboard"));

        cropButton.addActionListener(e -> {
            loadCrops("");
            showPage("crops", cropButton, "Browse Crops");
        });

        requestButton.addActionListener(e -> {
            loadMyRequests();
            showPage("requests", requestButton, "My Requests");
        });

        menu.add(dashboardButton);
        menu.add(cropButton);
        menu.add(requestButton);

        JPanel bottom = new JPanel();
        bottom.setBackground(DARK);
        bottom.setLayout(new BoxLayout(bottom, BoxLayout.Y_AXIS));

        JLabel role = new JLabel("  FARMER ACCOUNT");
        role.setForeground(new Color(170, 210, 185));
        role.setFont(new Font("Arial", Font.BOLD, 11));

        JLabel name = new JLabel("  " + user.getName());
        name.setForeground(WHITE);
        name.setFont(new Font("Arial", Font.BOLD, 14));

        JButton logout = createButton("Logout", RED);

        logout.setMaximumSize(new Dimension(185, 42));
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

        bottom.add(role);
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

        pageTitle = new JLabel("Farmer Dashboard");

        pageTitle.setFont(new Font("Arial", Font.BOLD, 25));
        pageTitle.setForeground(DARK);

        JLabel welcome = new JLabel(
                "Welcome back, " + user.getName() + "  |  Farmer"
        );

        welcome.setFont(new Font("Arial", Font.PLAIN, 13));
        welcome.setForeground(new Color(100, 116, 139));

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

        JPanel heading = new JPanel(new GridLayout(2, 1, 0, 5));

        heading.setOpaque(false);

        JLabel title = new JLabel("Your Agriculture Overview");

        title.setFont(new Font("Arial", Font.BOLD, 23));
        title.setForeground(DARK);

        JLabel description = new JLabel(
                "Explore crops and get agricultural guidance."
        );

        description.setForeground(Color.GRAY);

        heading.add(title);
        heading.add(description);

        // STATISTICS

        JPanel stats = new JPanel(new GridLayout(1, 4, 15, 15));

        stats.setOpaque(false);

        cropCount = new JLabel("0");
        requestCount = new JLabel("0");
        pendingCount = new JLabel("0");
        repliedCount = new JLabel("0");

        stats.add(createStatCard(
                "AVAILABLE CROPS", cropCount, GREEN, "🌱"));

        stats.add(createStatCard(
                "MY REQUESTS", requestCount, BLUE, "✉"));

        stats.add(createStatCard(
                "PENDING", pendingCount, ORANGE, "◷"));

        stats.add(createStatCard(
                "REPLIED", repliedCount, PURPLE, "✓"));

        // WELCOME CARD

        JPanel welcomeCard = new JPanel(new BorderLayout(15, 15));

        welcomeCard.setBackground(WHITE);
        welcomeCard.setBorder(new EmptyBorder(30, 30, 30, 30));

        JLabel welcomeTitle = new JLabel(
                "Welcome to SmartCropCalendar!"
        );

        welcomeTitle.setFont(new Font("Arial", Font.BOLD, 25));
        welcomeTitle.setForeground(GREEN);

        JTextArea welcomeText = new JTextArea(
                "Your smart agriculture companion.\n\n"
                + "Browse available crops, explore planting schedules, "
                + "fertilizer guidance, irrigation information and harvest "
                + "details.\n\n"
                + "You can also submit questions to agricultural researchers "
                + "and track their replies from My Requests."
        );

        welcomeText.setEditable(false);
        welcomeText.setOpaque(false);
        welcomeText.setLineWrap(true);
        welcomeText.setWrapStyleWord(true);
        welcomeText.setFont(new Font("Arial", Font.PLAIN, 15));
        welcomeText.setForeground(new Color(75, 90, 80));

        welcomeCard.add(welcomeTitle, BorderLayout.NORTH);
        welcomeCard.add(welcomeText, BorderLayout.CENTER);

        // QUICK ACTIONS

        JPanel quickActions = new JPanel(new GridLayout(1, 3, 12, 12));

        quickActions.setOpaque(false);

        JButton browse = createButton("Browse Crops", GREEN);
        JButton submit = createButton("Submit Request", BLUE);
        JButton myRequests = createButton("My Requests", PURPLE);

        browse.addActionListener(e -> {
            loadCrops("");
            showPage("crops", cropButton, "Browse Crops");
        });

        submit.addActionListener(e -> submitRequest());

        myRequests.addActionListener(e -> {
            loadMyRequests();
            showPage("requests", requestButton, "My Requests");
        });

        quickActions.add(browse);
        quickActions.add(submit);
        quickActions.add(myRequests);

        JPanel center = new JPanel(new BorderLayout(20, 20));

        center.setOpaque(false);
        center.add(stats, BorderLayout.NORTH);
        center.add(welcomeCard, BorderLayout.CENTER);

        page.add(heading, BorderLayout.NORTH);
        page.add(center, BorderLayout.CENTER);
        page.add(quickActions, BorderLayout.SOUTH);

        return page;
    }

    // ================= STATISTICS CARD =================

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

        JLabel title = new JLabel("Explore Agriculture Crops");

        title.setFont(new Font("Arial", Font.BOLD, 23));
        title.setForeground(DARK);

        JTextField search = new JTextField();

        search.setPreferredSize(new Dimension(260, 38));
        search.setFont(new Font("Arial", Font.PLAIN, 14));
        search.setToolTipText("Search crop name or season");

        cropSorter = new TableRowSorter<>(cropModel);

        cropTable.setRowSorter(cropSorter);

        addLiveSearch(search, cropSorter);

        top.add(title, BorderLayout.WEST);
        top.add(search, BorderLayout.EAST);

        styleTable(cropTable);

        cropTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        cropTable.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {
                showSelectedCropDetails();
            }
        });

        // DETAILS PANEL

        details = new JTextArea(6, 30);

        details.setEditable(false);
        details.setLineWrap(true);
        details.setWrapStyleWord(true);

        details.setFont(new Font("Arial", Font.PLAIN, 14));
        details.setForeground(DARK);
        details.setBackground(WHITE);

        details.setBorder(new EmptyBorder(12, 12, 12, 12));

        JPanel detailPanel = new JPanel(new BorderLayout());

        detailPanel.setBackground(WHITE);
        detailPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(GREEN),
                "Selected Crop Information"
        ));

        detailPanel.add(new JScrollPane(details), BorderLayout.CENTER);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));

        buttons.setOpaque(false);

        JButton view = createButton("View Details", BLUE);
        JButton showAll = createButton("Show All", PURPLE);
        JButton request = createButton("Ask Researcher", GREEN);

        view.addActionListener(e -> viewDetails());

        showAll.addActionListener(e -> {
            search.setText("");
            loadCrops("");
        });

        request.addActionListener(e -> submitRequest());

        buttons.add(view);
        buttons.add(showAll);
        buttons.add(request);

        JPanel lower = new JPanel(new BorderLayout(10, 10));

        lower.setOpaque(false);

        lower.add(detailPanel, BorderLayout.CENTER);
        lower.add(buttons, BorderLayout.SOUTH);

        page.add(top, BorderLayout.NORTH);
        page.add(createTablePanel(cropTable), BorderLayout.CENTER);
        page.add(lower, BorderLayout.SOUTH);

        return page;
    }

    // ================= REQUEST PAGE =================

    private JPanel createRequestPage() {

        JPanel page = new JPanel(new BorderLayout(15, 15));

        page.setBackground(BG);
        page.setBorder(new EmptyBorder(20, 20, 20, 20));

        JPanel top = new JPanel(new BorderLayout(10, 10));

        top.setOpaque(false);

        JLabel title = new JLabel("Track Your Requests");

        title.setFont(new Font("Arial", Font.BOLD, 23));
        title.setForeground(DARK);
        
        JTextField search = new JTextField();

        search.setPreferredSize(new Dimension(260, 38));
        search.setToolTipText("Search title or status");
        search.setForeground(Color.DARK_GRAY);

        requestSorter = new TableRowSorter<>(requestModel);

        requestTable.setRowSorter(requestSorter);

        addLiveSearch(search, requestSorter);

        top.add(title, BorderLayout.WEST);
        top.add(search, BorderLayout.EAST);

        styleTable(requestTable);

        requestTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        requestTable.getColumnModel().getColumn(2)
                .setCellRenderer(new StatusRenderer());

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));

        buttons.setOpaque(false);

        JButton submit = createButton("+ Submit Request", GREEN);
        JButton refresh = createButton("Refresh", BLUE);
        JButton detailsButton = createButton("View Details", PURPLE);

        submit.addActionListener(e -> submitRequest());

        refresh.addActionListener(e -> {
            loadMyRequests();
            updateStatistics();
        });

        detailsButton.addActionListener(e -> viewMyRequestDetails());

        buttons.add(submit);
        buttons.add(refresh);
        buttons.add(detailsButton);

        page.add(top, BorderLayout.NORTH);
        page.add(createTablePanel(requestTable), BorderLayout.CENTER);
        page.add(buttons, BorderLayout.SOUTH);

        return page;
    }

    // ================= LIVE SEARCH =================

    private void addLiveSearch(
            JTextField field,
            TableRowSorter<DefaultTableModel> sorter) {

        field.getDocument().addDocumentListener(
                new DocumentListener() {

            private void filter() {

                String value = field.getText().trim();

                if (value.isEmpty()) {
                    sorter.setRowFilter(null);
                } else {
                    sorter.setRowFilter(
                            RowFilter.regexFilter(
                                    "(?i)" + Pattern.quote(value)
                            )
                    );
                }
            }

            @Override
            public void insertUpdate(DocumentEvent e) {
                filter();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                filter();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                filter();
            }
        });
    }

    // ================= TABLE PANEL =================

    private JPanel createTablePanel(JTable table) {

        JPanel panel = new JPanel(new BorderLayout());

        panel.setBackground(WHITE);
        panel.setBorder(BorderFactory.createLineBorder(
                new Color(220, 230, 224)
        ));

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

        table.setSelectionBackground(LIGHT_GREEN);
        table.setSelectionForeground(DARK);

        table.setShowGrid(true);
        table.setGridColor(new Color(230, 238, 232));

        table.setAutoResizeMode(
                JTable.AUTO_RESIZE_SUBSEQUENT_COLUMNS
        );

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
                JTable table,
                Object value,
                boolean selected,
                boolean focus,
                int row,
                int column) {

            Component c = super.getTableCellRendererComponent(
                    table, value, selected, focus, row, column
            );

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

        button.addMouseListener(new java.awt.event.MouseAdapter() {

            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                button.setBackground(color.darker());
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                button.setBackground(color);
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

        button.setMaximumSize(new Dimension(225, 52));

        button.setBorder(new EmptyBorder(12, 20, 12, 10));

        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return button;
    }

    // ================= NAVIGATION =================

    private void showPage(
            String page,
            JButton activeButton,
            String title) {

        cardLayout.show(mainContent, page);

        pageTitle.setText(title);

        JButton[] buttons = {
            dashboardButton,
            cropButton,
            requestButton
        };

        for (JButton b : buttons) {
            b.setBackground(DARK);
        }

        activeButton.setBackground(GREEN);
    }

    // ================= LOAD CROPS =================

    private void loadCrops(String query) {

        cropModel.setRowCount(0);

        if (details != null) {
            details.setText("");
        }

        for (Crop c : DataStore.getCrops()) {

            if (c.getName().toLowerCase().contains(query.toLowerCase())
                    || c.getSeason().toLowerCase().contains(query.toLowerCase())) {

                cropModel.addRow(new Object[]{
                    c.getName(),
                    c.getSeason(),
                    c.getPlanting(),
                    c.getFertilizer(),
                    c.getIrrigation(),
                    c.getHarvest()
                });
            }
        }

        updateStatistics();
    }

    // ================= SELECTED CROP DETAILS =================

    private void showSelectedCropDetails() {

        if (details == null) return;

        int row = cropTable.getSelectedRow();

        if (row < 0) return;

        row = cropTable.convertRowIndexToModel(row);

        String cropName = String.valueOf(
                cropModel.getValueAt(row, 0)
        );

        String season = String.valueOf(
                cropModel.getValueAt(row, 1)
        );

        for (Crop c : DataStore.getCrops()) {

            if (c.getName().equals(cropName)
                    && c.getSeason().equals(season)) {

                details.setText(
                        "Crop: " + c.getName()
                        + "\nSeason: " + c.getSeason()
                        + "\nPlanting Time: " + c.getPlanting()
                        + "\nFertilizer Schedule: " + c.getFertilizer()
                        + "\nIrrigation Guidance: " + c.getIrrigation()
                        + "\nHarvest Time: " + c.getHarvest()
                        + "\nAdditional Notes: " + c.getNotes()
                );

                details.setCaretPosition(0);

                return;
            }
        }
    }

    // ================= VIEW CROP DETAILS =================

    private void viewDetails() {

        int row = cropTable.getSelectedRow();

        if (row < 0) {

            JOptionPane.showMessageDialog(
                    this, "Please select a crop first."
            );

            return;
        }

        showSelectedCropDetails();

        JOptionPane.showMessageDialog(
                this,
                new JScrollPane(new JTextArea(details.getText())),
                "Crop Details",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    // ================= SUBMIT REQUEST =================

    private void submitRequest() {

        JTextField titleField = new JTextField();

        JTextArea descriptionArea = new JTextArea(7, 30);

        descriptionArea.setLineWrap(true);
        descriptionArea.setWrapStyleWord(true);

        descriptionArea.setFont(new Font("Arial", Font.PLAIN, 14));

        JPanel panel = new JPanel(new BorderLayout(10, 10));

        panel.setPreferredSize(new Dimension(420, 260));

        JLabel heading = new JLabel("Ask an Agriculture Researcher");

        heading.setFont(new Font("Arial", Font.BOLD, 18));
        heading.setForeground(GREEN);

        JPanel form = new JPanel(new GridLayout(0, 1, 5, 5));

        form.add(new JLabel("Request Title"));
        form.add(titleField);

        form.add(new JLabel("Request Description"));

        panel.add(heading, BorderLayout.NORTH);
        panel.add(form, BorderLayout.NORTH);
        panel.add(new JScrollPane(descriptionArea), BorderLayout.CENTER);

        int result = JOptionPane.showConfirmDialog(
                this,
                panel,
                "Submit Farmer Request",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (result != JOptionPane.OK_OPTION) {
            return;
        }

        String title = titleField.getText().trim();

        String description = descriptionArea.getText().trim();

        if (title.isEmpty() || description.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please fill in all fields.",
                    "Missing Information",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        List<FarmerRequest> requests = DataStore.getRequests();

        FarmerRequest newRequest = new FarmerRequest(
                user.getName(),
                title,
                description
        );

        requests.add(newRequest);

        DataStore.saveRequests(requests);

        loadMyRequests();

        updateStatistics();

        JOptionPane.showMessageDialog(
                this,
                "Your request has been submitted successfully!\nStatus: Pending",
                "Request Submitted",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    // ================= LOAD MY REQUESTS =================

    private void loadMyRequests() {

        requestModel.setRowCount(0);

        List<FarmerRequest> requests = DataStore.getRequests();

        for (FarmerRequest r : requests) {

            if (r.getFarmerName().equalsIgnoreCase(user.getName())) {

                requestModel.addRow(new Object[]{
                    r.getTitle(),
                    r.getDescription(),
                    r.getStatus(),
                    r.getReply().isEmpty()
                            ? "No Reply Yet"
                            : r.getReply()
                });
            }
        }

        updateStatistics();
    }

    // ================= VIEW MY REQUEST DETAILS =================

    private void viewMyRequestDetails() {

        int row = requestTable.getSelectedRow();

        if (row < 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a request first."
            );

            return;
        }

        row = requestTable.convertRowIndexToModel(row);

        JTextArea area = new JTextArea(
                "Request Title: "
                + requestModel.getValueAt(row, 0)
                + "\n\nDescription:\n"
                + requestModel.getValueAt(row, 1)
                + "\n\nStatus: "
                + requestModel.getValueAt(row, 2)
                + "\n\nResearcher Reply:\n"
                + requestModel.getValueAt(row, 3)
        );

        area.setEditable(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);

        area.setFont(new Font("Arial", Font.PLAIN, 14));
        area.setBorder(new EmptyBorder(12, 12, 12, 12));

        JOptionPane.showMessageDialog(
                this,
                new JScrollPane(area),
                "My Request Details",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    // ================= STATISTICS =================

    private void updateStatistics() {

        if (cropCount == null) return;

        List<Crop> crops = DataStore.getCrops();

        List<FarmerRequest> requests = DataStore.getRequests();

        int myRequests = 0;
        int pending = 0;
        int replied = 0;

        for (FarmerRequest r : requests) {

            if (r.getFarmerName().equalsIgnoreCase(user.getName())) {

                myRequests++;

                if ("Pending".equalsIgnoreCase(r.getStatus())) {
                    pending++;
                } else if ("Replied".equalsIgnoreCase(r.getStatus())) {
                    replied++;
                }
            }
        }

        cropCount.setText(String.valueOf(crops.size()));
        requestCount.setText(String.valueOf(myRequests));
        pendingCount.setText(String.valueOf(pending));
        repliedCount.setText(String.valueOf(replied));
    }
}
