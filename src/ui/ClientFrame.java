package ui;

import model.Client;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class ClientFrame extends JPanel {

    private ArrayList<Client> clientList = new ArrayList<>();

    private DefaultTableModel tableModel;

    private JTable table;

    public ClientFrame() {

        setLayout(new BorderLayout(15,15));
        setBackground(new Color(245,247,250));

        // ================= TITLE =================

        JLabel title = new JLabel("Client Management", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD,24));

        add(title, BorderLayout.NORTH);

        // ================= FORM =================

        JPanel form = new JPanel(new GridLayout(8,2,10,10));
        form.setBorder(BorderFactory.createTitledBorder("Client Details"));

        JTextField idField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField companyField = new JTextField();
        JTextField emailField = new JTextField();
        JTextField phoneField = new JTextField();
        JTextField projectField = new JTextField();

        JComboBox<String> statusBox = new JComboBox<>(new String[]{
                "Requirement",
                "Feasibility",
                "Development",
                "Testing",
                "Deployment",
                "Maintenance"
        });

        JTextField updateField = new JTextField();
        

        JButton addButton = new JButton("Add Client");
        JButton updateButton = new JButton("Update");
        JButton deleteButton = new JButton("Delete");

        addButton.setBackground(new Color(41,128,185));
        addButton.setForeground(Color.WHITE);

        updateButton.setBackground(new Color(243,156,18));
        updateButton.setForeground(Color.WHITE);

        deleteButton.setBackground(new Color(192,57,43));
        deleteButton.setForeground(Color.WHITE);

        form.add(new JLabel("Client ID"));
        form.add(idField);

        form.add(new JLabel("Client Name"));
        form.add(nameField);

        form.add(new JLabel("Company Name"));
        form.add(companyField);

        form.add(new JLabel("Email"));
        form.add(emailField);

        form.add(new JLabel("Phone"));
        form.add(phoneField);

        form.add(new JLabel("Project Name"));
        form.add(projectField);

        form.add(new JLabel("Project Status"));
        form.add(statusBox);

        form.add(new JLabel("Project Update Request"));
        form.add(updateField);

        

        JPanel buttonPanel = new JPanel();

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);

        JPanel topPanel = new JPanel(new BorderLayout());

        topPanel.add(form, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(topPanel, BorderLayout.NORTH);

        // ================= TABLE =================

        String columns[] = {

                "ID",
                "Client",
                "Company",
                "Email",
                "Phone",
                "Project",
                "Status",
                "Update Request"
        };

        tableModel = new DefaultTableModel(columns,0);

        table = new JTable(tableModel);

        table.setRowHeight(25);

        JScrollPane scrollPane = new JScrollPane(table);

        add(scrollPane, BorderLayout.CENTER);

        // ================= ADD =================

        addButton.addActionListener(e -> {

            try{

                Client client = new Client();

                client.setClientId(Integer.parseInt(idField.getText()));
                client.setClientName(nameField.getText());
                client.setCompanyName(companyField.getText());
                client.setEmail(emailField.getText());
                client.setPhone(phoneField.getText());
                client.setProjectName(projectField.getText());
                client.setProjectStatus(statusBox.getSelectedItem().toString());
                client.setUpdateRequest(updateField.getText());

                clientList.add(client);

                tableModel.addRow(new Object[]{

                        client.getClientId(),
                        client.getClientName(),
                        client.getCompanyName(),
                        client.getEmail(),
                        client.getPhone(),
                        client.getProjectName(),
                        client.getProjectStatus(),
                        client.getUpdateRequest()

                });

                clearFields(idField,nameField,companyField,emailField,
                        phoneField,projectField,updateField,statusBox);

                JOptionPane.showMessageDialog(this,
                        "Client Added Successfully");

            }

            catch(Exception ex){

                JOptionPane.showMessageDialog(this,
                        "Invalid Input");

            }

        });

        // ================= SELECT =================

        table.getSelectionModel().addListSelectionListener(e -> {

            if(!e.getValueIsAdjusting()){

                int row = table.getSelectedRow();

                if(row!=-1){

                    idField.setText(tableModel.getValueAt(row,0).toString());
                    nameField.setText(tableModel.getValueAt(row,1).toString());
                    companyField.setText(tableModel.getValueAt(row,2).toString());
                    emailField.setText(tableModel.getValueAt(row,3).toString());
                    phoneField.setText(tableModel.getValueAt(row,4).toString());
                    projectField.setText(tableModel.getValueAt(row,5).toString());
                    statusBox.setSelectedItem(tableModel.getValueAt(row,6).toString());
                    updateField.setText(tableModel.getValueAt(row,7).toString());
                }

            }

        });

        // ================= UPDATE =================

        updateButton.addActionListener(e -> {

            int row = table.getSelectedRow();

            if(row==-1){

                JOptionPane.showMessageDialog(this,
                        "Please select a client.");

                return;

            }

            Client client = clientList.get(row);

            client.setClientId(Integer.parseInt(idField.getText()));
            client.setClientName(nameField.getText());
            client.setCompanyName(companyField.getText());
            client.setEmail(emailField.getText());
            client.setPhone(phoneField.getText());
            client.setProjectName(projectField.getText());
            client.setProjectStatus(statusBox.getSelectedItem().toString());
            client.setUpdateRequest(updateField.getText());

            tableModel.setValueAt(client.getClientId(),row,0);
            tableModel.setValueAt(client.getClientName(),row,1);
            tableModel.setValueAt(client.getCompanyName(),row,2);
            tableModel.setValueAt(client.getEmail(),row,3);
            tableModel.setValueAt(client.getPhone(),row,4);
            tableModel.setValueAt(client.getProjectName(),row,5);
            tableModel.setValueAt(client.getProjectStatus(),row,6);
            tableModel.setValueAt(client.getUpdateRequest(),row,7);

            clearFields(idField,nameField,companyField,emailField,
                    phoneField,projectField,updateField,statusBox);

            JOptionPane.showMessageDialog(this,
                    "Client Updated Successfully");

        });

        // ================= DELETE =================

        deleteButton.addActionListener(e -> {

            int row = table.getSelectedRow();

            if(row==-1){

                JOptionPane.showMessageDialog(this,
                        "Please select a client.");

                return;

            }

            clientList.remove(row);

            tableModel.removeRow(row);

            clearFields(idField,nameField,companyField,emailField,
                    phoneField,projectField,updateField,statusBox);

            JOptionPane.showMessageDialog(this,
                    "Client Deleted Successfully");

        });

    }

    // ================= CLEAR =================

    private void clearFields(

            JTextField id,
            JTextField name,
            JTextField company,
            JTextField email,
            JTextField phone,
            JTextField project,
            JTextField update,
            JComboBox<String> status

    ){

        id.setText("");
        name.setText("");
        company.setText("");
        email.setText("");
        phone.setText("");
        project.setText("");
        update.setText("");
        status.setSelectedIndex(0);

    }

}

