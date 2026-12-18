
package SmartCropCalendar;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;

public class LoginFrame extends JFrame {

    private JTextField username;
    private JPasswordField password;

    private final Color DARK_GREEN = new Color(20, 83, 45);
    private final Color GREEN = new Color(34, 139, 84);
    private final Color WHITE = Color.WHITE;
    private final Color TEXT = new Color(45, 55, 50);

    public LoginFrame() {

        setTitle("Smart Crop Calendar | Login");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setSize(950, 650);
        setMinimumSize(new Dimension(850, 600));

        setLocationRelativeTo(null);
        setResizable(true);

        JPanel main = new JPanel(new GridLayout(1, 2));

        main.add(createLeftPanel());
        main.add(createRightPanel());

        setContentPane(main);
    }

    // LEFT BRANDING PANEL
    private JPanel createLeftPanel() {

        JPanel panel = new JPanel(new BorderLayout());

        panel.setBackground(DARK_GREEN);

        panel.setBorder(
            BorderFactory.createEmptyBorder(45, 40, 30, 40)
        );

        JLabel logo = new JLabel("SMART CROP");

        logo.setFont(new Font("Arial", Font.BOLD, 27));
        logo.setForeground(WHITE);

        JLabel calendar = new JLabel("CALENDAR");

        calendar.setFont(new Font("Arial", Font.BOLD, 24));
        calendar.setForeground(new Color(180, 230, 190));

        JPanel logoPanel = new JPanel(new GridLayout(2, 1));

        logoPanel.setOpaque(false);

        logoPanel.add(logo);
        logoPanel.add(calendar);

        JPanel center = new JPanel();

        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        center.setOpaque(false);

        JLabel welcome = new JLabel(
            "<html>Grow Smarter,<br>Harvest Better.</html>"
        );

        welcome.setFont(new Font("Arial", Font.BOLD, 35));
        welcome.setForeground(WHITE);

        JLabel description = new JLabel(
            "<html><div style='width:300px;'>"
            + "Plan your crops, manage farming activities "
            + "and make smarter agricultural decisions "
            + "with Smart Crop Calendar."
            + "</div></html>"
        );

        description.setFont(new Font("Arial", Font.PLAIN, 15));

        description.setForeground(
            new Color(215, 235, 220)
        );

        center.add(welcome);

        center.add(Box.createVerticalStrut(22));

        center.add(description);

        JLabel footer = new JLabel(
            "<html><b>CREATED BY IMRAN</b><br>"
            + "Student ID: 252-35-500</html>"
        );

        footer.setForeground(new Color(210, 235, 215));

        footer.setFont(new Font("Arial", Font.PLAIN, 12));

        panel.add(logoPanel, BorderLayout.NORTH);
        panel.add(center, BorderLayout.CENTER);
        panel.add(footer, BorderLayout.SOUTH);

        return panel;
    }

    // RIGHT LOGIN PANEL
    private JPanel createRightPanel() {

        JPanel panel = new JPanel(new GridBagLayout());

        panel.setBackground(WHITE);

        JPanel form = new JPanel();

        form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));

        form.setBackground(WHITE);

        form.setPreferredSize(new Dimension(330, 500));

        JLabel title = new JLabel("Welcome Back!");

        title.setFont(new Font("Arial", Font.BOLD, 29));
        title.setForeground(DARK_GREEN);

        title.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitle = new JLabel("Login to your account");

        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(Color.GRAY);

        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        username = new JTextField();
        password = new JPasswordField();

        styleField(username);
        styleField(password);

        JButton login = createButton("LOGIN", GREEN);

        JButton register = createButton(
            "CREATE ACCOUNT",
            DARK_GREEN
        );

        // TITLE
        form.add(title);

        form.add(Box.createVerticalStrut(8));

        form.add(subtitle);

        form.add(Box.createVerticalStrut(28));

        // USERNAME
        form.add(createLabel("USERNAME"));

        form.add(Box.createVerticalStrut(8));

        form.add(username);

        form.add(Box.createVerticalStrut(18));

        // PASSWORD
        form.add(createLabel("PASSWORD"));

        form.add(Box.createVerticalStrut(8));

        form.add(password);

        form.add(Box.createVerticalStrut(20));

        // DEMO LOGIN CARD
        JPanel demoPanel = new JPanel();

        demoPanel.setLayout(
            new BoxLayout(demoPanel, BoxLayout.Y_AXIS)
        );

        demoPanel.setBackground(
            new Color(240, 248, 242)
        );

        demoPanel.setBorder(
            BorderFactory.createCompoundBorder(
                new LineBorder(
                    new Color(190, 220, 195),
                    1,
                    true
                ),
                BorderFactory.createEmptyBorder(
                    12, 12, 12, 12
                )
            )
        );

        demoPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        demoPanel.setMaximumSize(
            new Dimension(330, 105)
        );

        JLabel demoTitle = new JLabel(
            "DEMO LOGIN CREDENTIALS"
        );

        demoTitle.setFont(
            new Font("Arial", Font.BOLD, 12)
        );

        demoTitle.setForeground(DARK_GREEN);

        JLabel farmerInfo = new JLabel(
            "FARMER  |  Username: demo1  |  Password: demo1"
        );

        JLabel researcherInfo = new JLabel(
            "RESEARCHER  |  Username: demo2  |  Password: demo2"
        );

        farmerInfo.setFont(
            new Font("Arial", Font.PLAIN, 10)
        );

        researcherInfo.setFont(
            new Font("Arial", Font.PLAIN, 10)
        );

        farmerInfo.setForeground(TEXT);
        researcherInfo.setForeground(TEXT);

        demoPanel.add(demoTitle);

        demoPanel.add(Box.createVerticalStrut(9));

        demoPanel.add(farmerInfo);

        demoPanel.add(Box.createVerticalStrut(6));

        demoPanel.add(researcherInfo);

        form.add(demoPanel);

        form.add(Box.createVerticalStrut(20));

        // LOGIN BUTTON
        form.add(login);

        form.add(Box.createVerticalStrut(12));

        // REGISTER BUTTON
        form.add(register);

        form.add(Box.createVerticalStrut(20));

        // COPYRIGHT
        JLabel bottom = new JLabel(
            "© 2026 Smart Crop Calendar"
        );

        bottom.setFont(
            new Font("Arial", Font.PLAIN, 11)
        );

        bottom.setForeground(Color.GRAY);

        bottom.setAlignmentX(Component.LEFT_ALIGNMENT);

        form.add(bottom);

        // LOGIN ACTION
        login.addActionListener(e -> doLogin());

        password.addActionListener(e -> doLogin());

        // REGISTER ACTION
        register.addActionListener(e -> {
            new RegisterFrame(this).setVisible(true);
        });

        panel.add(form);

        return panel;
    }

    // LABEL DESIGN
    private JLabel createLabel(String text) {

        JLabel label = new JLabel(text);

        label.setFont(
            new Font("Arial", Font.BOLD, 12)
        );

        label.setForeground(TEXT);

        label.setAlignmentX(Component.LEFT_ALIGNMENT);

        return label;
    }

    // INPUT FIELD DESIGN
    private void styleField(JTextField field) {

        field.setFont(
            new Font("Arial", Font.PLAIN, 14)
        );

        field.setForeground(TEXT);

        field.setBackground(
            new Color(248, 250, 248)
        );

        field.setPreferredSize(
            new Dimension(330, 43)
        );

        field.setMinimumSize(
            new Dimension(330, 43)
        );

        field.setMaximumSize(
            new Dimension(330, 43)
        );

        field.setBorder(
            BorderFactory.createCompoundBorder(
                new LineBorder(
                    new Color(210, 225, 215),
                    1,
                    true
                ),
                BorderFactory.createEmptyBorder(
                    8, 12, 8, 12
                )
            )
        );

        field.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    // BUTTON DESIGN
    private JButton createButton(
        String text,
        Color color
    ) {

        JButton button = new JButton(text);

        button.setFont(
            new Font("Arial", Font.BOLD, 13)
        );

        button.setForeground(WHITE);

        button.setBackground(color);

        button.setFocusPainted(false);

        button.setBorderPainted(false);

        button.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        button.setPreferredSize(
            new Dimension(330, 43)
        );

        button.setMinimumSize(
            new Dimension(330, 43)
        );

        button.setMaximumSize(
            new Dimension(330, 43)
        );

        button.setAlignmentX(Component.LEFT_ALIGNMENT);

        button.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {

                button.setBackground(GREEN);
            }

            @Override
            public void mouseExited(MouseEvent e) {

                button.setBackground(color);
            }
        });

        return button;
    }

    // LOGIN FUNCTION
    private void doLogin() {

        User user = DataStore.authenticate(
            username.getText().trim(),
            new String(password.getPassword())
        );

        if (user == null) {

            JOptionPane.showMessageDialog(
                this,
                "Invalid username or password.",
                "Login Failed",
                JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        dispose();

        if (user.getRole().equals("Researcher")) {

            new ResearcherDashboard(user).setVisible(true);

        } else {

            new FarmerDashboard(user).setVisible(true);
        }
    }
}
