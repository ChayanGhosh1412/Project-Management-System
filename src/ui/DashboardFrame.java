package ui;

import javax.swing.*;
import java.awt.*;

public class DashboardFrame extends JFrame {

    private JPanel contentPanel;

    public DashboardFrame() {

        setTitle("Project Management System");
        setSize(1100,700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // ================= TITLE =================

        JLabel title = new JLabel(
                "PROJECT MANAGEMENT SYSTEM",
                SwingConstants.CENTER);

        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setBorder(BorderFactory.createEmptyBorder(15,10,15,10));

        add(title, BorderLayout.NORTH);

        // ================= SIDEBAR =================

        JPanel sidePanel = new JPanel();
        sidePanel.setPreferredSize(new Dimension(220,700));
        sidePanel.setLayout(new GridLayout(8,1,10,10));
        sidePanel.setBackground(new Color(44,62,80));
        sidePanel.setBorder(BorderFactory.createEmptyBorder(15,10,15,10));

        JButton employee = new JButton("Employee");
        JButton client = new JButton("Client");
        JButton project = new JButton("Project");
        JButton assignment = new JButton("Assignment");
        JButton issue = new JButton("Issue Tracker");
        JButton billing = new JButton("Billing");
        JButton feedback = new JButton("Feedback");
        JButton logout = new JButton("Logout");

        JButton[] buttons = {
                employee,
                client,
                project,
                assignment,
                issue,
                billing,
                feedback,
                logout
        };

        for (JButton btn : buttons) {

            btn.setFocusPainted(false);
            btn.setFont(new Font("Segoe UI", Font.BOLD, 15));
            btn.setBackground(new Color(52,73,94));
            btn.setForeground(Color.WHITE);
            btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

            sidePanel.add(btn);
        }

        add(sidePanel, BorderLayout.WEST);

        // ================= CONTENT PANEL =================

        contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(Color.WHITE);

        JLabel welcome = new JLabel(
                "<html><center><h1>Welcome to Project Management System</h1>"
                        + "<br>Select a module from the left menu.</center></html>",
                SwingConstants.CENTER);

        welcome.setFont(new Font("Segoe UI", Font.PLAIN, 22));

        contentPanel.add(welcome, BorderLayout.CENTER);

        add(contentPanel, BorderLayout.CENTER);

        // ================= BUTTON ACTIONS =================

        employee.addActionListener(e -> openPanel(new EmployeeFrame()));

        client.addActionListener(e -> openPanel(new ClientFrame()));

        project.addActionListener(e -> openPanel(new ProjectFrame()));

        assignment.addActionListener(e -> openPanel(new AssignmentFrame()));

        issue.addActionListener(e -> openPanel(new IssueFrame()));

        billing.addActionListener(e -> openPanel(new BillingFrame()));

        feedback.addActionListener(e -> openPanel(new FeedbackFrame()));

        logout.addActionListener(e -> {

            dispose();
            new LoginFrame();

        });

        setVisible(true);
    }

    // ================= LOAD PANELS =================

    private void openPanel(JPanel panel) {

        contentPanel.removeAll();

        contentPanel.add(panel, BorderLayout.CENTER);

        contentPanel.revalidate();

        contentPanel.repaint();

    }

}

