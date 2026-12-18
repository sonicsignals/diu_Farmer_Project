
package SmartCropCalendar;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class RegisterFrame extends JDialog {

    private final JTextField name = new JTextField();
    private final JTextField username = new JTextField();
    private final JPasswordField password = new JPasswordField();

    private final JComboBox<String> role =
            new JComboBox<>(new String[]{"Farmer", "Researcher"});

    private final Color DARK_GREEN = new Color(20, 83, 45);
    private final Color GREEN = new Color(34, 139, 84);
    private final Color WHITE = Color.WHITE;
    private final Color TEXT = new Color(45, 55, 50);

    public RegisterFrame(JFrame owner) {

        super(owner, "Smart Crop Calendar | Registration", true);

        setSize(850, 620);
        setMinimumSize(new Dimension(750, 580));
        setLocationRelativeTo(owner);
        setResizable(false);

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
                BorderFactory.createEmptyBorder(45, 35, 30, 30)
        );

        JLabel logo = new JLabel("SMART CROP");

        logo.setFont(new Font("Arial", Font.BOLD, 25));
        logo.setForeground(WHITE);

        JLabel calendar = new JLabel("CALENDAR");

        calendar.setFont(new Font("Arial", Font.BOLD, 23));
        calendar.setForeground(new Color(180, 230, 190));

        JPanel logoPanel = new JPanel(new GridLayout(2, 1));

        logoPanel.setOpaque(false);

        logoPanel.add(logo);
        logoPanel.add(calendar);

        JPanel center = new JPanel();

        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        center.setOpaque(false);

        JLabel heading = new JLabel(
                "<html>Join Our<br>Smart Farming<br>Community.</html>"
        );

        heading.setFont(new Font("Arial", Font.BOLD, 30));
        heading.setForeground(WHITE);

        JLabel description = new JLabel(
                "<html><div style='width:230px;'>"
                + "Create your account and start managing "
                + "your agricultural activities with "
                + "Smart Crop Calendar."
                + "</div></html>"
        );

        description.setFont(new Font("Arial", Font.PLAIN, 14));
        description.setForeground(new Color(215, 235, 220));

        center.add(heading);

        center.add(Box.createVerticalStrut(20));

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

    // RIGHT REGISTRATION PANEL
    private JPanel createRightPanel() {

        JPanel panel = new JPanel(new GridBagLayout());

        panel.setBackground(WHITE);

        JPanel form = new JPanel();

        form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));
        form.setBackground(WHITE);

        form.setPreferredSize(new Dimension(320, 500));

        JLabel title = new JLabel("Create Account");

        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(DARK_GREEN);

        JLabel subtitle = new JLabel("Register to get started");

        subtitle.setFont(new Font("Arial", Font.PLAIN, 13));
        subtitle.setForeground(Color.GRAY);

        styleField(name);
        styleField(username);
        styleField(password);
        styleComboBox(role);

        // TITLE
        form.add(title);

        form.add(Box.createVerticalStrut(7));

        form.add(subtitle);

        form.add(Box.createVerticalStrut(25));

        // FULL NAME
        form.add(createLabel("FULL NAME"));

        form.add(Box.createVerticalStrut(7));

        form.add(name);

        form.add(Box.createVerticalStrut(15));

        // USERNAME
        form.add(createLabel("USERNAME"));

        form.add(Box.createVerticalStrut(7));

        form.add(username);

        form.add(Box.createVerticalStrut(15));

        // PASSWORD
        form.add(createLabel("PASSWORD"));

        form.add(Box.createVerticalStrut(7));

        form.add(password);

        form.add(Box.createVerticalStrut(15));

        // ROLE
        form.add(createLabel("ACCOUNT TYPE"));

        form.add(Box.createVerticalStrut(7));

        form.add(role);

        form.add(Box.createVerticalStrut(25));

        // REGISTER BUTTON
        JButton register = createButton("CREATE ACCOUNT", GREEN);

        form.add(register);

        form.add(Box.createVerticalStrut(12));

        // BACK BUTTON
        JButton back = createButton("BACK TO LOGIN", DARK_GREEN);

        form.add(back);

        form.add(Box.createVerticalStrut(20));

        JLabel copyright = new JLabel(
                "© 2026 Smart Crop Calendar"
        );

        copyright.setFont(new Font("Arial", Font.PLAIN, 10));
        copyright.setForeground(Color.GRAY);

        copyright.setAlignmentX(Component.LEFT_ALIGNMENT);

        form.add(copyright);

        // ACTION LISTENERS
        register.addActionListener(e -> register());

        password.addActionListener(e -> register());

        back.addActionListener(e -> dispose());

        panel.add(form);

        return panel;
    }

    // LABEL DESIGN
    private JLabel createLabel(String text) {

        JLabel label = new JLabel(text);

        label.setFont(new Font("Arial", Font.BOLD, 11));
        label.setForeground(TEXT);

        label.setAlignmentX(Component.LEFT_ALIGNMENT);

        return label;
    }

    // INPUT FIELD DESIGN
    private void styleField(JTextField field) {

        field.setFont(new Font("Arial", Font.PLAIN, 13));
        field.setForeground(TEXT);

        field.setBackground(new Color(248, 250, 248));

        field.setPreferredSize(new Dimension(320, 40));
        field.setMinimumSize(new Dimension(320, 40));
        field.setMaximumSize(new Dimension(320, 40));

        field.setBorder(
                BorderFactory.createCompoundBorder(
                        new LineBorder(
                                new Color(210, 225, 215),
                                1,
                                true
                        ),
                        BorderFactory.createEmptyBorder(7, 12, 7, 12)
                )
        );

        field.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    // COMBOBOX DESIGN
    private void styleComboBox(JComboBox<String> combo) {

        combo.setFont(new Font("Arial", Font.PLAIN, 13));

        combo.setBackground(new Color(248, 250, 248));

        combo.setForeground(TEXT);

        combo.setPreferredSize(new Dimension(320, 40));
        combo.setMinimumSize(new Dimension(320, 40));
        combo.setMaximumSize(new Dimension(320, 40));

        combo.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    // BUTTON DESIGN
    private JButton createButton(String text, Color color) {

        JButton button = new JButton(text);

        button.setFont(new Font("Arial", Font.BOLD, 12));

        button.setForeground(WHITE);
        button.setBackground(color);

        button.setFocusPainted(false);
        button.setBorderPainted(false);

        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.setPreferredSize(new Dimension(320, 42));
        button.setMinimumSize(new Dimension(320, 42));
        button.setMaximumSize(new Dimension(320, 42));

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

    // REGISTRATION FUNCTION
    private void register() {

        String n = name.getText().trim();

        String u = username.getText().trim();

        String p = new String(password.getPassword());

        if (n.isEmpty() || u.isEmpty() || p.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please fill in all fields.",
                    "Missing Information",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        if (u.contains(" ")) {

            JOptionPane.showMessageDialog(
                    this,
                    "Username cannot contain spaces.",
                    "Invalid Username",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        if (DataStore.usernameExists(u)) {

            JOptionPane.showMessageDialog(
                    this,
                    "This username is already used.",
                    "Registration Failed",
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        List<User> users = DataStore.getUsers();

        users.add(
                new User(
                        n,
                        u,
                        p,
                        (String) role.getSelectedItem()
                )
        );

        DataStore.saveUsers(users);

        JOptionPane.showMessageDialog(
                this,
                "Registration Successful!\nYou can now log in.",
                "Success",
                JOptionPane.INFORMATION_MESSAGE
        );

        dispose();
    }
}
