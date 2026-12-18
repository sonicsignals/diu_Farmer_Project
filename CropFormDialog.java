
package SmartCropCalendar;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;

public class CropFormDialog extends JDialog {

    private static final long serialVersionUID = 1L;

    private final JTextField name = new JTextField();
    private final JTextField season = new JTextField();
    private final JTextField planting = new JTextField();
    private final JTextField fertilizer = new JTextField();
    private final JTextField irrigation = new JTextField();
    private final JTextField harvest = new JTextField();

    private final JTextArea notes = new JTextArea(4, 22);

    private Crop result;

    private final Color DARK_GREEN = new Color(20, 83, 45);
    private final Color GREEN = new Color(34, 139, 84);
    private final Color WHITE = Color.WHITE;
    private final Color TEXT = new Color(45, 55, 50);
    private final Color LIGHT_BG = new Color(248, 250, 248);

    public CropFormDialog(JFrame owner, Crop existing) {

        super(
            owner,
            existing == null ? "Add Crop Information" : "Edit Crop Information",
            true
        );

        setSize(850, 650);
        setMinimumSize(new Dimension(750, 600));
        setLocationRelativeTo(owner);
        setResizable(false);

        JPanel main = new JPanel(new GridLayout(1, 2));

        main.add(createLeftPanel());
        main.add(createRightPanel(existing));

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
            "<html>Grow Better,<br>Plan Smarter.</html>"
        );

        heading.setFont(new Font("Arial", Font.BOLD, 32));
        heading.setForeground(WHITE);

        JLabel description = new JLabel(
            "<html><div style='width:230px;'>"
            + "Manage crop information, planting schedules, "
            + "fertilizer plans, irrigation guidance and "
            + "harvesting details in one place."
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

    // RIGHT CROP FORM PANEL
    private JPanel createRightPanel(Crop existing) {

        JPanel panel = new JPanel(new GridBagLayout());

        panel.setBackground(WHITE);

        JPanel form = new JPanel();

        form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));
        form.setBackground(WHITE);

        form.setPreferredSize(new Dimension(330, 560));

        JLabel title = new JLabel(
            existing == null ? "Add New Crop" : "Edit Crop"
        );

        title.setFont(new Font("Arial", Font.BOLD, 27));
        title.setForeground(DARK_GREEN);

        JLabel subtitle = new JLabel(
            "Enter your agricultural information"
        );

        subtitle.setFont(new Font("Arial", Font.PLAIN, 12));
        subtitle.setForeground(Color.GRAY);

        // INPUT DESIGN
        styleField(name);
        styleField(season);
        styleField(planting);
        styleField(fertilizer);
        styleField(irrigation);
        styleField(harvest);

        styleNotes();

        // LOAD EXISTING DATA
        if (existing != null) {

            name.setText(existing.getName());
            season.setText(existing.getSeason());
            planting.setText(existing.getPlanting());
            fertilizer.setText(existing.getFertilizer());
            irrigation.setText(existing.getIrrigation());
            harvest.setText(existing.getHarvest());
            notes.setText(existing.getNotes());
        }

        form.add(title);

        form.add(Box.createVerticalStrut(6));

        form.add(subtitle);

        form.add(Box.createVerticalStrut(20));

        addField(form, "CROP NAME", name);

        addField(form, "SEASON", season);

        addField(form, "PLANTING TIME", planting);

        addField(form, "FERTILIZER SCHEDULE", fertilizer);

        addField(form, "IRRIGATION GUIDANCE", irrigation);

        addField(form, "HARVEST TIME", harvest);

        // NOTES
        JLabel notesLabel = createLabel("ADDITIONAL NOTES");

        form.add(notesLabel);

        form.add(Box.createVerticalStrut(7));

        JScrollPane scrollPane = new JScrollPane(notes);

        scrollPane.setPreferredSize(new Dimension(330, 65));
        scrollPane.setMinimumSize(new Dimension(330, 65));
        scrollPane.setMaximumSize(new Dimension(330, 65));

        scrollPane.setBorder(
            new LineBorder(new Color(210, 225, 215), 1, true)
        );

        scrollPane.setAlignmentX(Component.LEFT_ALIGNMENT);

        form.add(scrollPane);

        form.add(Box.createVerticalStrut(18));

        // BUTTONS
        JButton save = createButton("SAVE CROP", GREEN);

        JButton cancel = createButton("CANCEL", DARK_GREEN);

        form.add(save);

        form.add(Box.createVerticalStrut(10));

        form.add(cancel);

        form.add(Box.createVerticalStrut(13));

        JLabel copyright = new JLabel(
            "© 2026 Smart Crop Calendar"
        );

        copyright.setFont(new Font("Arial", Font.PLAIN, 10));
        copyright.setForeground(Color.GRAY);
        copyright.setAlignmentX(Component.LEFT_ALIGNMENT);

        form.add(copyright);

        // ACTION LISTENERS
        save.addActionListener(e -> saveCrop());

        cancel.addActionListener(e -> dispose());

        panel.add(form);

        return panel;
    }

    // ADD FORM FIELD
    private void addField(
        JPanel form,
        String labelText,
        JTextField field
    ) {

        form.add(createLabel(labelText));

        form.add(Box.createVerticalStrut(6));

        form.add(field);

        form.add(Box.createVerticalStrut(12));
    }

    // LABEL DESIGN
    private JLabel createLabel(String text) {

        JLabel label = new JLabel(text);

        label.setFont(new Font("Arial", Font.BOLD, 10));
        label.setForeground(TEXT);

        label.setAlignmentX(Component.LEFT_ALIGNMENT);

        return label;
    }

    // INPUT FIELD DESIGN
    private void styleField(JTextField field) {

        field.setFont(new Font("Arial", Font.PLAIN, 12));

        field.setForeground(TEXT);

        field.setBackground(LIGHT_BG);

        field.setPreferredSize(new Dimension(330, 35));
        field.setMinimumSize(new Dimension(330, 35));
        field.setMaximumSize(new Dimension(330, 35));

        field.setBorder(
            BorderFactory.createCompoundBorder(
                new LineBorder(
                    new Color(210, 225, 215),
                    1,
                    true
                ),
                BorderFactory.createEmptyBorder(6, 10, 6, 10)
            )
        );

        field.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    // NOTES DESIGN
    private void styleNotes() {

        notes.setFont(new Font("Arial", Font.PLAIN, 12));

        notes.setForeground(TEXT);

        notes.setBackground(LIGHT_BG);

        notes.setLineWrap(true);

        notes.setWrapStyleWord(true);

        notes.setBorder(
            BorderFactory.createEmptyBorder(7, 9, 7, 9)
        );
    }

    // BUTTON DESIGN
    private JButton createButton(String text, Color color) {

        JButton button = new JButton(text);

        button.setFont(new Font("Arial", Font.BOLD, 11));

        button.setForeground(WHITE);

        button.setBackground(color);

        button.setFocusPainted(false);

        button.setBorderPainted(false);

        button.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        button.setPreferredSize(new Dimension(330, 38));
        button.setMinimumSize(new Dimension(330, 38));
        button.setMaximumSize(new Dimension(330, 38));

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

    // SAVE CROP FUNCTION
    private void saveCrop() {

        String cropName = name.getText().trim();

        String cropSeason = season.getText().trim();

        if (cropName.isEmpty() || cropSeason.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "Crop name and season are required.",
                "Missing Information",
                JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        result = new Crop(
            cropName,
            cropSeason,
            planting.getText().trim(),
            fertilizer.getText().trim(),
            irrigation.getText().trim(),
            harvest.getText().trim(),
            notes.getText().trim()
        );

        dispose();
    }

    // RETURN CROP DATA
    public Crop getResult() {

        return result;
    }
}
