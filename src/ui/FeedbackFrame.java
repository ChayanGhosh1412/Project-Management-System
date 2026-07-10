package ui;

import model.Feedback;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class FeedbackFrame extends JPanel {

    private ArrayList<Feedback> feedbackList = new ArrayList<>();

    private DefaultTableModel tableModel;

    private JTable table;

    public FeedbackFrame() {

        setLayout(new BorderLayout(15,15));
        setBackground(new Color(245,247,250));

        JLabel title = new JLabel("Client Feedback Management",
                SwingConstants.CENTER);

        title.setFont(new Font("Segoe UI",Font.BOLD,24));

        add(title,BorderLayout.NORTH);

        JPanel form = new JPanel(new GridLayout(8,2,10,10));

        form.setBorder(
                BorderFactory.createTitledBorder("Feedback Details"));

        JTextField idField = new JTextField();

        JTextField clientField = new JTextField();

        JTextField projectField = new JTextField();

        JComboBox<String> stageBox =
                new JComboBox<>(new String[]{

                        "Requirement",
                        "Feasibility",
                        "Development",
                        "Testing",
                        "Deployment",
                        "Maintenance"

                });

        JTextField dateField = new JTextField("08/07/2026");

        JComboBox<Integer> ratingBox =
                new JComboBox<>(new Integer[]{1,2,3,4,5});

        JTextArea commentsArea = new JTextArea(3,20);

        JScrollPane commentScroll =
                new JScrollPane(commentsArea);

        JComboBox<String> statusBox =
                new JComboBox<>(new String[]{

                        "Pending",
                        "Reviewed",
                        "Resolved"

                });

        form.add(new JLabel("Feedback ID"));
        form.add(idField);

        form.add(new JLabel("Client Name"));
        form.add(clientField);

        form.add(new JLabel("Project Name"));
        form.add(projectField);

        form.add(new JLabel("Project Stage"));
        form.add(stageBox);

        form.add(new JLabel("Feedback Date"));
        form.add(dateField);

        form.add(new JLabel("Rating"));
        form.add(ratingBox);

        form.add(new JLabel("Comments"));
        form.add(commentScroll);

        form.add(new JLabel("Status"));
        form.add(statusBox);

        JButton addButton = new JButton("Add");

        JButton updateButton = new JButton("Update");

        JButton deleteButton = new JButton("Delete");

        JButton clearButton = new JButton("Clear");

        addButton.setBackground(new Color(39,174,96));
        addButton.setForeground(Color.WHITE);

        updateButton.setBackground(new Color(52,152,219));
        updateButton.setForeground(Color.WHITE);

        deleteButton.setBackground(new Color(231,76,60));
        deleteButton.setForeground(Color.WHITE);

        clearButton.setBackground(Color.GRAY);
        clearButton.setForeground(Color.WHITE);

        JPanel buttonPanel = new JPanel();

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);

        JPanel top = new JPanel(new BorderLayout());

        top.add(form,BorderLayout.CENTER);

        top.add(buttonPanel,BorderLayout.SOUTH);

        add(top,BorderLayout.NORTH);

        String columns[] = {

                "ID",
                "Client",
                "Project",
                "Stage",
                "Date",
                "Rating",
                "Comments",
                "Status"

        };

        tableModel = new DefaultTableModel(columns,0);

        table = new JTable(tableModel);

        table.setRowHeight(28);

        DefaultTableCellRenderer center =
                new DefaultTableCellRenderer();

        center.setHorizontalAlignment(JLabel.CENTER);

        for(int i=0;i<table.getColumnCount();i++)
            table.getColumnModel().getColumn(i)
                    .setCellRenderer(center);

        JPanel tablePanel =
                new JPanel(new BorderLayout());

        tablePanel.setBorder(
                BorderFactory.createTitledBorder("Feedback Records"));

        tablePanel.add(new JScrollPane(table));

        add(tablePanel,BorderLayout.CENTER);

        addButton.addActionListener(e->{

            try{

                Feedback f = new Feedback();

                f.setFeedbackId(Integer.parseInt(idField.getText()));

                f.setClientName(clientField.getText());

                f.setProjectName(projectField.getText());

                f.setProjectStage(stageBox.getSelectedItem().toString());

                f.setFeedbackDate(dateField.getText());

                f.setRating((Integer) ratingBox.getSelectedItem());

                f.setComments(commentsArea.getText());

                f.setStatus(statusBox.getSelectedItem().toString());

                feedbackList.add(f);

                tableModel.addRow(new Object[]{

                        f.getFeedbackId(),

                        f.getClientName(),

                        f.getProjectName(),

                        f.getProjectStage(),

                        f.getFeedbackDate(),

                        f.getRating(),

                        f.getComments(),

                        f.getStatus()

                });

                clear(idField,clientField,projectField,dateField,
                        commentsArea,stageBox,ratingBox,statusBox);

                JOptionPane.showMessageDialog(this,
                        "Feedback Added Successfully");

            }

            catch(Exception ex){

                JOptionPane.showMessageDialog(this,
                        "Invalid Input");

            }

        });

        table.getSelectionModel().addListSelectionListener(e->{

            if(!e.getValueIsAdjusting()){

                int row = table.getSelectedRow();

                if(row!=-1){

                    idField.setText(tableModel.getValueAt(row,0).toString());

                    clientField.setText(tableModel.getValueAt(row,1).toString());

                    projectField.setText(tableModel.getValueAt(row,2).toString());

                    stageBox.setSelectedItem(tableModel.getValueAt(row,3));

                    dateField.setText(tableModel.getValueAt(row,4).toString());

                    ratingBox.setSelectedItem(
                            Integer.parseInt(tableModel.getValueAt(row,5).toString()));

                    commentsArea.setText(tableModel.getValueAt(row,6).toString());

                    statusBox.setSelectedItem(tableModel.getValueAt(row,7));

                }

            }

        });

        updateButton.addActionListener(e->{

            int row = table.getSelectedRow();

            if(row==-1){

                JOptionPane.showMessageDialog(this,
                        "Select a feedback record");

                return;

            }

            tableModel.setValueAt(idField.getText(),row,0);
            tableModel.setValueAt(clientField.getText(),row,1);
            tableModel.setValueAt(projectField.getText(),row,2);
            tableModel.setValueAt(stageBox.getSelectedItem(),row,3);
            tableModel.setValueAt(dateField.getText(),row,4);
            tableModel.setValueAt(ratingBox.getSelectedItem(),row,5);
            tableModel.setValueAt(commentsArea.getText(),row,6);
            tableModel.setValueAt(statusBox.getSelectedItem(),row,7);

            JOptionPane.showMessageDialog(this,
                    "Feedback Updated");

        });

        deleteButton.addActionListener(e->{

            int row = table.getSelectedRow();

            if(row==-1){

                JOptionPane.showMessageDialog(this,
                        "Select a feedback");

                return;

            }

            feedbackList.remove(row);

            tableModel.removeRow(row);

            JOptionPane.showMessageDialog(this,
                    "Feedback Deleted");

        });

        clearButton.addActionListener(e->

                clear(idField,clientField,projectField,dateField,
                        commentsArea,stageBox,ratingBox,statusBox));

    }

    private void clear(

            JTextField id,

            JTextField client,

            JTextField project,

            JTextField date,

            JTextArea comments,

            JComboBox<String> stage,

            JComboBox<Integer> rating,

            JComboBox<String> status){

        id.setText("");

        client.setText("");

        project.setText("");

        date.setText("08/07/2026");

        comments.setText("");

        stage.setSelectedIndex(0);

        rating.setSelectedIndex(0);

        status.setSelectedIndex(0);

    }

}