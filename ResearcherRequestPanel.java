package SmartCropCalendar;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class ResearcherRequestPanel extends JFrame {

    private DefaultListModel<String> listModel;
    private JList<String> requestList;
    private JTextArea detailsArea;

    private List<FarmerRequest> requests;

    public ResearcherRequestPanel() {

        setTitle("Farmer Requests");
        setSize(750, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        listModel = new DefaultListModel<>();
        requestList = new JList<>(listModel);

        detailsArea = new JTextArea();
        detailsArea.setEditable(false);
        detailsArea.setLineWrap(true);

        JButton refreshButton = new JButton("Refresh");
        JButton replyButton = new JButton("Reply to Farmer");

        JPanel leftPanel = new JPanel(new BorderLayout());

        leftPanel.add(new JLabel("Farmer Requests"), BorderLayout.NORTH);
        leftPanel.add(new JScrollPane(requestList), BorderLayout.CENTER);
        leftPanel.add(refreshButton, BorderLayout.SOUTH);

        JPanel rightPanel = new JPanel(new BorderLayout());

        rightPanel.add(new JLabel("Request Details"), BorderLayout.NORTH);
        rightPanel.add(new JScrollPane(detailsArea), BorderLayout.CENTER);
        rightPanel.add(replyButton, BorderLayout.SOUTH);

        JSplitPane splitPane = new JSplitPane(
                JSplitPane.HORIZONTAL_SPLIT,
                leftPanel,
                rightPanel
        );

        splitPane.setDividerLocation(280);

        add(splitPane);

        requestList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                showSelectedRequest();
            }
        });

        refreshButton.addActionListener(e -> loadRequests());

        replyButton.addActionListener(e -> sendReply());

        loadRequests();

        setVisible(true);
    }

    private void loadRequests() {

        requests = RequestManager.getAllRequests();

        listModel.clear();

        for (FarmerRequest r : requests) {

            listModel.addElement(
                    r.getFarmerName() + " - " +
                    r.getTitle() + " [" + r.getStatus() + "]"
            );
        }

        detailsArea.setText("");
    }

    private void showSelectedRequest() {

        int index = requestList.getSelectedIndex();

        if (index < 0 || index >= requests.size()) return;

        FarmerRequest r = requests.get(index);

        detailsArea.setText(
                "Farmer: " + r.getFarmerName()
                + "\n\nTitle: " + r.getTitle()
                + "\n\nProblem:\n" + r.getDescription()
                + "\n\nStatus: " + r.getStatus()
                + "\n\nResearcher Reply:\n" + r.getReply()
        );
    }

    private void sendReply() {

        int index = requestList.getSelectedIndex();

        if (index < 0) {

            JOptionPane.showMessageDialog(
                    this, "Please select a request first!"
            );

            return;
        }

        String reply = JOptionPane.showInputDialog(
                this, "Write your reply:"
        );

        if (reply == null || reply.trim().isEmpty()) return;

        boolean success = RequestManager.replyToRequest(
                index, reply.trim()
        );

        if (success) {

            JOptionPane.showMessageDialog(
                    this, "Reply sent successfully!"
            );

            loadRequests();
            requestList.setSelectedIndex(index);
        }
    }
}