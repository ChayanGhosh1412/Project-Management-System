package ui;

import model.Issue;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class IssueFrame extends JPanel {

    private ArrayList<Issue> issueList = new ArrayList<>();

    private DefaultTableModel tableModel;

    private JTable table;

    public IssueFrame() {

        setLayout(new BorderLayout(15,15));
        setBackground(new Color(245,247,250));

        JLabel title = new JLabel("Issue Tracker",SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI",Font.BOLD,24));

        add(title,BorderLayout.NORTH);

        JPanel form = new JPanel(new GridLayout(8,2,10,10));
        form.setBorder(BorderFactory.createTitledBorder("Issue Details"));

        JTextField idField = new JTextField();
        JTextField projectField = new JTextField();
        JTextField titleField = new JTextField();
        JTextField reporterField = new JTextField();
        JTextField assignedField = new JTextField();

        JTextArea descriptionArea = new JTextArea(3,20);

        JScrollPane descScroll = new JScrollPane(descriptionArea);

        JComboBox<String> priorityBox =
                new JComboBox<>(new String[]{
                        "Low",
                        "Medium",
                        "High",
                        "Critical"
                });

        JComboBox<String> statusBox =
                new JComboBox<>(new String[]{
                        "Open",
                        "In Progress",
                        "Resolved",
                        "Closed"
                });

        form.add(new JLabel("Issue ID"));
        form.add(idField);

        form.add(new JLabel("Project Name"));
        form.add(projectField);

        form.add(new JLabel("Issue Title"));
        form.add(titleField);

        form.add(new JLabel("Reported By"));
        form.add(reporterField);

        form.add(new JLabel("Assigned To"));
        form.add(assignedField);

        form.add(new JLabel("Priority"));
        form.add(priorityBox);

        form.add(new JLabel("Status"));
        form.add(statusBox);

        form.add(new JLabel("Description"));
        form.add(descScroll);

        JButton addButton = new JButton("Add");
        JButton updateButton = new JButton("Update");
        JButton deleteButton = new JButton("Delete");
        JButton clearButton = new JButton("Clear");

        JPanel buttonPanel = new JPanel();

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);

        JPanel top = new JPanel(new BorderLayout());

        top.add(form,BorderLayout.CENTER);
        top.add(buttonPanel,BorderLayout.SOUTH);

        add(top,BorderLayout.NORTH);

        String cols[]={
                "ID",
                "Project",
                "Issue",
                "Reporter",
                "Assigned",
                "Priority",
                "Status"
        };

        tableModel = new DefaultTableModel(cols,0);

        table = new JTable(tableModel);

        table.setRowHeight(28);

        add(new JScrollPane(table),BorderLayout.CENTER);

        addButton.addActionListener(e->{

            try{

                Issue issue = new Issue();

                issue.setIssueId(Integer.parseInt(idField.getText()));
                issue.setProjectName(projectField.getText());
                issue.setIssueTitle(titleField.getText());
                issue.setReportedBy(reporterField.getText());
                issue.setAssignedTo(assignedField.getText());
                issue.setPriority(priorityBox.getSelectedItem().toString());
                issue.setStatus(statusBox.getSelectedItem().toString());
                issue.setDescription(descriptionArea.getText());

                issueList.add(issue);

                tableModel.addRow(new Object[]{

                        issue.getIssueId(),
                        issue.getProjectName(),
                        issue.getIssueTitle(),
                        issue.getReportedBy(),
                        issue.getAssignedTo(),
                        issue.getPriority(),
                        issue.getStatus()

                });

                clear(idField,projectField,titleField,reporterField,
                        assignedField,descriptionArea,
                        priorityBox,statusBox);

            }

            catch(Exception ex){

                JOptionPane.showMessageDialog(this,
                        "Invalid Input");

            }

        });

        table.getSelectionModel().addListSelectionListener(e->{

            if(!e.getValueIsAdjusting()){

                int row=table.getSelectedRow();

                if(row!=-1){

                    idField.setText(tableModel.getValueAt(row,0).toString());
                    projectField.setText(tableModel.getValueAt(row,1).toString());
                    titleField.setText(tableModel.getValueAt(row,2).toString());
                    reporterField.setText(tableModel.getValueAt(row,3).toString());
                    assignedField.setText(tableModel.getValueAt(row,4).toString());

                    priorityBox.setSelectedItem(tableModel.getValueAt(row,5));
                    statusBox.setSelectedItem(tableModel.getValueAt(row,6));

                }

            }

        });

        updateButton.addActionListener(e->{

            int row = table.getSelectedRow();

            if(row==-1){

                JOptionPane.showMessageDialog(this,"Select an Issue");

                return;

            }

            tableModel.setValueAt(idField.getText(),row,0);
            tableModel.setValueAt(projectField.getText(),row,1);
            tableModel.setValueAt(titleField.getText(),row,2);
            tableModel.setValueAt(reporterField.getText(),row,3);
            tableModel.setValueAt(assignedField.getText(),row,4);
            tableModel.setValueAt(priorityBox.getSelectedItem(),row,5);
            tableModel.setValueAt(statusBox.getSelectedItem(),row,6);

        });

        deleteButton.addActionListener(e->{

            int row = table.getSelectedRow();

            if(row==-1){

                JOptionPane.showMessageDialog(this,"Select an Issue");

                return;

            }

            issueList.remove(row);
            tableModel.removeRow(row);

        });

        clearButton.addActionListener(e->

                clear(idField,projectField,titleField,
                        reporterField,assignedField,
                        descriptionArea,
                        priorityBox,statusBox));

    }

    private void clear(

            JTextField id,
            JTextField project,
            JTextField title,
            JTextField reporter,
            JTextField assigned,
            JTextArea desc,
            JComboBox<String> priority,
            JComboBox<String> status){

        id.setText("");
        project.setText("");
        title.setText("");
        reporter.setText("");
        assigned.setText("");
        desc.setText("");
        priority.setSelectedIndex(0);
        status.setSelectedIndex(0);

    }

}