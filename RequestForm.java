package SmartCropCalendar;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class RequestForm extends JFrame {

    private JTextField titleField;
    private JTextArea descriptionArea;

    private String farmerName;

    private final Color DARK_GREEN = new Color(25, 85, 55);
    private final Color PRIMARY_GREEN = new Color(46, 125, 75);
    private final Color LIGHT_GREEN = new Color(235, 245, 237);
    private final Color TEXT_COLOR = new Color(45, 65, 50);
    private final Color WHITE = Color.WHITE;

    public RequestForm(String farmerName) {

        this.farmerName = farmerName;

        setTitle("Smart Crop Calendar - Send Request");
        setSize(760, 550);
        setMinimumSize(new Dimension(650, 500));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLayout(new BorderLayout());

        // Main Container
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(WHITE);

        // Left Branding Panel
        JPanel brandingPanel = new JPanel();
        brandingPanel.setLayout(new BoxLayout(brandingPanel, BoxLayout.Y_AXIS));
        brandingPanel.setBackground(DARK_GREEN);
        brandingPanel.setPreferredSize(new Dimension(230, 550));
        brandingPanel.setBorder(new EmptyBorder(35, 25, 25, 25));

        JLabel logo = new JLabel("🌱");
        logo.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 55));
        logo.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel appName = new JLabel("<html>SMART<br>CROP<br>CALENDAR</html>");
        appName.setFont(new Font("Arial", Font.BOLD, 25));
        appName.setForeground(WHITE);
        appName.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel tagline = new JLabel(
                "<html>Growing Better<br>Farming Together</html>"
        );
        tagline.setFont(new Font("Arial", Font.PLAIN, 14));
        tagline.setForeground(new Color(205, 230, 210));
        tagline.setAlignmentX(Component.LEFT_ALIGNMENT);

        JSeparator separator = new JSeparator();
        separator.setForeground(new Color(120, 170, 130));
        separator.setMaximumSize(new Dimension(180, 1));
        separator.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel info = new JLabel(
                "<html><div style='width:160px;'>"
                + "Share your farming problems "
                + "with our agricultural researchers. "
                + "Get guidance and improve your crop production."
                + "</div></html>"
        );
        info.setFont(new Font("Arial", Font.PLAIN, 13));
        info.setForeground(WHITE);
        info.setAlignmentX(Component.LEFT_ALIGNMENT);

        brandingPanel.add(logo);
        brandingPanel.add(Box.createVerticalStrut(15));
        brandingPanel.add(appName);
        brandingPanel.add(Box.createVerticalStrut(12));
        brandingPanel.add(tagline);
        brandingPanel.add(Box.createVerticalStrut(25));
        brandingPanel.add(separator);
        brandingPanel.add(Box.createVerticalStrut(25));
        brandingPanel.add(info);

        brandingPanel.add(Box.createVerticalGlue());

        JLabel creator = new JLabel(
                "<html>CREATED BY IMRAN<br>Student ID: 252-35-500</html>"
        );
        creator.setFont(new Font("Arial", Font.PLAIN, 11));
        creator.setForeground(new Color(210, 230, 215));
        creator.setAlignmentX(Component.LEFT_ALIGNMENT);

        brandingPanel.add(creator);

        // Right Form Panel
        JPanel formPanel = new JPanel(new BorderLayout(15, 20));
        formPanel.setBackground(WHITE);
        formPanel.setBorder(new EmptyBorder(35, 35, 25, 35));

        // Heading
        JPanel headingPanel = new JPanel();
        headingPanel.setLayout(new BoxLayout(headingPanel, BoxLayout.Y_AXIS));
        headingPanel.setBackground(WHITE);

        JLabel heading = new JLabel("Send Request to Researcher");
        heading.setFont(new Font("Arial", Font.BOLD, 23));
        heading.setForeground(DARK_GREEN);

        JLabel subHeading = new JLabel(
                "Describe your farming problem and get expert guidance."
        );
        subHeading.setFont(new Font("Arial", Font.PLAIN, 12));
        subHeading.setForeground(Color.GRAY);

        headingPanel.add(heading);
        headingPanel.add(Box.createVerticalStrut(8));
        headingPanel.add(subHeading);

        // Form Fields
        JPanel fieldsPanel = new JPanel(new BorderLayout(10, 18));
        fieldsPanel.setBackground(WHITE);

        // Problem Title
        JPanel titlePanel = new JPanel(new BorderLayout(5, 8));
        titlePanel.setBackground(WHITE);

        JLabel titleLabel = new JLabel("Problem Title");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 14));
        titleLabel.setForeground(TEXT_COLOR);

        titleField = new JTextField();
        titleField.setFont(new Font("Arial", Font.PLAIN, 14));
        titleField.setPreferredSize(new Dimension(100, 42));
        titleField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(205, 220, 208)),
                new EmptyBorder(5, 12, 5, 12)
        ));

        titlePanel.add(titleLabel, BorderLayout.NORTH);
        titlePanel.add(titleField, BorderLayout.CENTER);

        // Description
        JPanel descriptionPanel = new JPanel(new BorderLayout(5, 8));
        descriptionPanel.setBackground(WHITE);

        JLabel descriptionLabel = new JLabel("Describe Your Problem");
        descriptionLabel.setFont(new Font("Arial", Font.BOLD, 14));
        descriptionLabel.setForeground(TEXT_COLOR);

        descriptionArea = new JTextArea(8, 30);
        descriptionArea.setFont(new Font("Arial", Font.PLAIN, 14));
        descriptionArea.setLineWrap(true);
        descriptionArea.setWrapStyleWord(true);
        descriptionArea.setForeground(TEXT_COLOR);
        descriptionArea.setBorder(new EmptyBorder(10, 10, 10, 10));

        JScrollPane scrollPane = new JScrollPane(descriptionArea);
        scrollPane.setBorder(BorderFactory.createLineBorder(
                new Color(205, 220, 208)
        ));

        descriptionPanel.add(descriptionLabel, BorderLayout.NORTH);
        descriptionPanel.add(scrollPane, BorderLayout.CENTER);

        fieldsPanel.add(titlePanel, BorderLayout.NORTH);
        fieldsPanel.add(descriptionPanel, BorderLayout.CENTER);

        // Buttons
        JButton submitButton = new JButton("Submit Request");
        JButton cancelButton = new JButton("Cancel");

        styleButton(submitButton, PRIMARY_GREEN, WHITE);
        styleButton(cancelButton, LIGHT_GREEN, DARK_GREEN);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        buttonPanel.setBackground(WHITE);

        buttonPanel.add(cancelButton);
        buttonPanel.add(submitButton);

        submitButton.addActionListener(e -> submitRequest());
        cancelButton.addActionListener(e -> dispose());

        // Assemble
        JPanel contentPanel = new JPanel(new BorderLayout(0, 25));
        contentPanel.setBackground(WHITE);

        contentPanel.add(headingPanel, BorderLayout.NORTH);
        contentPanel.add(fieldsPanel, BorderLayout.CENTER);

        formPanel.add(contentPanel, BorderLayout.CENTER);
        formPanel.add(buttonPanel, BorderLayout.SOUTH);

        mainPanel.add(brandingPanel, BorderLayout.WEST);
        mainPanel.add(formPanel, BorderLayout.CENTER);

        add(mainPanel);

        setVisible(true);
    }

    private void styleButton(JButton button, Color background, Color foreground) {

        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setBackground(background);
        button.setForeground(foreground);
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(12, 20, 12, 20));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setOpaque(true);
    }

    private void submitRequest() {

        String title = titleField.getText().trim();
        String description = descriptionArea.getText().trim();

        if (title.isEmpty() || description.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please fill in all fields!",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        RequestManager.sendRequest(
                farmerName,
                title,
                description
        );

        JOptionPane.showMessageDialog(
                this,
                "Your request has been sent successfully!",
                "Success",
                JOptionPane.INFORMATION_MESSAGE
        );

        dispose();
    }
}
