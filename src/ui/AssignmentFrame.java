package ui;

import model.Assignment;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class AssignmentFrame extends JPanel {

    private ArrayList<Assignment> assignmentList = new ArrayList<>();

    private DefaultTableModel tableModel;

    private JTable table;

    public AssignmentFrame() {

        setLayout(new BorderLayout(15,15));
        setBackground(new Color(245,247,250));

        JLabel title = new JLabel("Assignment Tracker", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD,24));

        add(title, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridLayout(4,2,10,10));
        form.setBorder(BorderFactory.createTitledBorder("Assignment Details"));

        JTextField idField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField projectField = new JTextField();

        JButton addButton = new JButton("Assign");
        JButton updateButton = new JButton("Update");
        JButton deleteButton = new JButton("Delete");

        addButton.setBackground(new Color(41,128,185));
        addButton.setForeground(Color.WHITE);

        updateButton.setBackground(new Color(243,156,18));
        updateButton.setForeground(Color.WHITE);

        deleteButton.setBackground(new Color(192,57,43));
        deleteButton.setForeground(Color.WHITE);

        form.add(new JLabel("Employee ID"));
        form.add(idField);

        form.add(new JLabel("Employee Name"));
        form.add(nameField);

        form.add(new JLabel("Project Name"));
        form.add(projectField);

        JPanel buttonPanel = new JPanel();

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);

        JPanel topPanel = new JPanel(new BorderLayout());

        topPanel.add(form, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(topPanel, BorderLayout.NORTH);

        String[] columns = {
                "Employee ID",
                "Employee Name",
                "Project Name"
        };

        tableModel = new DefaultTableModel(columns,0);

        table = new JTable(tableModel);

        table.setRowHeight(25);

        add(new JScrollPane(table), BorderLayout.CENTER);

        // ================= ADD =================

        addButton.addActionListener(e -> {

            try{

                Assignment assignment = new Assignment();

                assignment.setEmployeeId(
                        Integer.parseInt(idField.getText()));

                assignment.setEmployeeName(
                        nameField.getText());

                assignment.setProjectName(
                        projectField.getText());

                assignmentList.add(assignment);

                tableModel.addRow(new Object[]{

                        assignment.getEmployeeId(),

                        assignment.getEmployeeName(),

                        assignment.getProjectName()

                });

                clearFields(idField,nameField,projectField);

            }

            catch(Exception ex){

                JOptionPane.showMessageDialog(this,"Invalid Input");

            }

        });

        // ================= SELECT ROW =================

        table.getSelectionModel().addListSelectionListener(e->{

            if(!e.getValueIsAdjusting()){

                int row = table.getSelectedRow();

                if(row!=-1){

                    idField.setText(
                            tableModel.getValueAt(row,0).toString());

                    nameField.setText(
                            tableModel.getValueAt(row,1).toString());

                    projectField.setText(
                            tableModel.getValueAt(row,2).toString());

                }

            }

        });

        // ================= UPDATE =================

        updateButton.addActionListener(e->{

            int row = table.getSelectedRow();

            if(row==-1){

                JOptionPane.showMessageDialog(
                        this,
                        "Select a row first");

                return;

            }

            tableModel.setValueAt(idField.getText(),row,0);
            tableModel.setValueAt(nameField.getText(),row,1);
            tableModel.setValueAt(projectField.getText(),row,2);

            Assignment assignment = assignmentList.get(row);

            assignment.setEmployeeId(
                    Integer.parseInt(idField.getText()));

            assignment.setEmployeeName(
                    nameField.getText());

            assignment.setProjectName(
                    projectField.getText());

            JOptionPane.showMessageDialog(
                    this,
                    "Assignment Updated");

            clearFields(idField,nameField,projectField);

        });

        // ================= DELETE =================

        deleteButton.addActionListener(e->{

            int row = table.getSelectedRow();

            if(row==-1){

                JOptionPane.showMessageDialog(
                        this,
                        "Select a row first");

                return;

            }

            assignmentList.remove(row);

            tableModel.removeRow(row);

            clearFields(idField,nameField,projectField);

            JOptionPane.showMessageDialog(
                    this,
                    "Assignment Deleted");

        });

    }

    private void clearFields(
            JTextField id,
            JTextField name,
            JTextField project){

        id.setText("");
        name.setText("");
        project.setText("");

    }

}