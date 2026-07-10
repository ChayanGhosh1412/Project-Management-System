package ui;

import model.DevelopmentProject;
import model.MaintenanceProject;
import model.Project;
import model.ResearchProject;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class ProjectFrame extends JPanel {

    private ArrayList<Project> projectList = new ArrayList<>();

    private DefaultTableModel tableModel;

    private JTable table;

    public ProjectFrame() {

        setLayout(new BorderLayout(15,15));
        setBackground(new Color(245,247,250));

        JLabel title = new JLabel("Project Dashboard",SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI",Font.BOLD,24));

        add(title,BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createTitledBorder("Project Information"));
        form.setBackground(Color.WHITE);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8,8,8,8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;


        JTextField idField=new JTextField();
        JTextField projectField=new JTextField();
        JTextField clientField=new JTextField();
        JTextField managerField=new JTextField();

        JComboBox<String> typeBox = new JComboBox<>(new String[]{
                "Development",
                "Research",
                "Maintenance"
        });

        JComboBox<String> priorityBox=new JComboBox<>(
                new String[]{"High","Medium","Low"});

        JComboBox<String> statusBox=new JComboBox<>(
                new String[]{
                        "Requirement",
                        "Feasibility",
                        "Development",
                        "Testing",
                        "Deployment",
                        "Maintenance",
                        "Completed"
                });

        JTextField startField=new JTextField("08/07/2026");
        JTextField targetField=new JTextField();

        JTextField budgetField=new JTextField();

        JSlider progressSlider=new JSlider(0,100);

        progressSlider.setMajorTickSpacing(20);
        progressSlider.setPaintTicks(true);
        progressSlider.setPaintLabels(true);

        JLabel progressLabel = new JLabel("50%");
        progressSlider.addChangeListener(e ->
            progressLabel.setText(progressSlider.getValue()+"%"));

        gbc.gridx=0;
        gbc.gridy=0;
        form.add(new JLabel("Project ID"),gbc);

        gbc.gridx=1;
        form.add(idField,gbc);

        gbc.gridx=2;
        form.add(new JLabel("Project Name"),gbc);

        gbc.gridx=3;
        form.add(projectField,gbc);



        gbc.gridx=0;
        gbc.gridy=1;
        form.add(new JLabel("Client Name"),gbc);

        gbc.gridx=1;
        form.add(clientField,gbc);

        gbc.gridx=2;
        form.add(new JLabel("Project Manager"),gbc);

        gbc.gridx=3;
        form.add(managerField,gbc);


        gbc.gridx=0;
        gbc.gridy=2;
        form.add(new JLabel("Project Type"), gbc);

        gbc.gridx=1;
        form.add(typeBox, gbc);

        gbc.gridx=2;
        form.add(new JLabel("Priority"), gbc);

        gbc.gridx=3;
        form.add(priorityBox, gbc);

        gbc.gridx=0;
        gbc.gridy=3;
        form.add(new JLabel("Status"), gbc);

        gbc.gridx=1;
        form.add(statusBox, gbc);

        gbc.gridx=2;
        form.add(new JLabel("Start Date"), gbc);

        gbc.gridx=3;
        form.add(startField, gbc); 
        

        gbc.gridx=0;
        gbc.gridy=4;
        form.add(new JLabel("Budget"),gbc);

        gbc.gridx=1;
        form.add(budgetField,gbc);

        JPanel sliderPanel = new JPanel(new BorderLayout());
        sliderPanel.setBackground(Color.WHITE);
        sliderPanel.add(progressSlider,BorderLayout.CENTER);
        sliderPanel.add(progressLabel,BorderLayout.EAST);

        gbc.gridx=3;
        form.add(sliderPanel,gbc);

        JButton addButton=new JButton("Add");
        JButton updateButton=new JButton("Update");
        JButton deleteButton=new JButton("Delete");

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER,20,10));

        addButton.setBackground(new Color(39,174,96));
        addButton.setForeground(Color.WHITE);

        updateButton.setBackground(new Color(52,152,219));
        updateButton.setForeground(Color.WHITE);

        deleteButton.setBackground(new Color(231,76,60));
        deleteButton.setForeground(Color.WHITE);

        buttons.add(addButton);
        buttons.add(updateButton);
        buttons.add(deleteButton);


        JPanel top=new JPanel(new BorderLayout());

        top.add(form,BorderLayout.CENTER);
        top.add(buttons,BorderLayout.SOUTH);

        add(top,BorderLayout.NORTH);

        String cols[]={
                "ID",
                "Project",
                "Type",
                "Client",
                "Manager",
                "Priority",
                "Status",
                "Progress"
        };

        tableModel=new DefaultTableModel(cols,0);

        table=new JTable(tableModel);

        table.setRowHeight(30);

        table.getTableHeader().setFont(
                new Font("Segoe UI",Font.BOLD,14));

        table.getTableHeader().setBackground(new Color(52,73,94));
        table.getTableHeader().setForeground(Color.BLACK);

        DefaultTableCellRenderer center =
                new DefaultTableCellRenderer();

        center.setHorizontalAlignment(JLabel.CENTER);

        for(int i=0;i<table.getColumnCount();i++)
            table.getColumnModel().getColumn(i)
                    .setCellRenderer(center);

        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBorder(
                BorderFactory.createTitledBorder("Active Projects"));

        tablePanel.add(new JScrollPane(table));

        add(tablePanel,BorderLayout.CENTER);
        
        addButton.addActionListener(e->{

            try{

                Project p;

                String type = typeBox.getSelectedItem().toString();

                switch(type){

                case "Development":
                        p = new DevelopmentProject();
                        break;

                case "Research":
                        p = new ResearchProject();
                        break;

                default:
                        p = new MaintenanceProject();

                }

                p.setProjectType(type);

                p.setProjectId(Integer.parseInt(idField.getText()));
                p.setProjectName(projectField.getText());
                p.setClientName(clientField.getText());
                p.setProjectManager(managerField.getText());
                p.setPriority(priorityBox.getSelectedItem().toString());
                p.setStatus(statusBox.getSelectedItem().toString());
                p.setStartDate(startField.getText());
                p.setTargetDate(targetField.getText());
                p.setBudget(Double.parseDouble(budgetField.getText()));
                p.setCompletion(progressSlider.getValue());

                projectList.add(p);

                tableModel.addRow(new Object[]{
                        p.getProjectId(),
                        p.getProjectName(),
                        p.getProjectType(),
                        p.getClientName(),
                        p.getProjectManager(),
                        p.getPriority(),
                        p.getStatus(),
                        p.getCompletion()+"%"
                });

                JOptionPane.showMessageDialog(this,
                        "Project Added Successfully");

            }

            catch(Exception ex){

                JOptionPane.showMessageDialog(this,
                        "Invalid Input");

            }

            idField.setText("");
            projectField.setText("");
            clientField.setText("");
            managerField.setText("");
            budgetField.setText("");
            targetField.setText("");

            priorityBox.setSelectedIndex(0);
            statusBox.setSelectedIndex(0);

            progressSlider.setValue(0);

        });

        table.getSelectionModel().addListSelectionListener(e->{

            if(!e.getValueIsAdjusting()){

                int row=table.getSelectedRow();

                if(row!=-1){

                    idField.setText(tableModel.getValueAt(row,0).toString());
                    projectField.setText(tableModel.getValueAt(row,1).toString());
                    
                    typeBox.setSelectedItem(tableModel.getValueAt(row,2));

                        clientField.setText(tableModel.getValueAt(row,3).toString());

                        managerField.setText(tableModel.getValueAt(row,4).toString());

                        priorityBox.setSelectedItem(tableModel.getValueAt(row,5));

                        statusBox.setSelectedItem(tableModel.getValueAt(row,6));

                        progressSlider.setValue(
                                Integer.parseInt(
                                        tableModel.getValueAt(row,7)
                                                .toString()
                                                .replace("%","")
                                )
                        );
                        typeBox.setSelectedIndex(0);
                    

                }

            }

        });

        updateButton.addActionListener(e->{

            int row=table.getSelectedRow();

            if(row==-1){

                JOptionPane.showMessageDialog(this,
                        "Select a project");

                return;

            }

                tableModel.setValueAt(typeBox.getSelectedItem(),row,2);

                tableModel.setValueAt(clientField.getText(),row,3);

                tableModel.setValueAt(managerField.getText(),row,4);

                tableModel.setValueAt(priorityBox.getSelectedItem(),row,5);

                tableModel.setValueAt(statusBox.getSelectedItem(),row,6);

                tableModel.setValueAt(progressSlider.getValue()+"%",row,7);

            JOptionPane.showMessageDialog(this,
                    "Project Updated");

        });

        deleteButton.addActionListener(e->{

            int row=table.getSelectedRow();

            if(row==-1){

                JOptionPane.showMessageDialog(this,
                        "Select a project");

                return;

            }

            projectList.remove(row);
            tableModel.removeRow(row);

            JOptionPane.showMessageDialog(this,
                    "Project Deleted");

        });

    }

}