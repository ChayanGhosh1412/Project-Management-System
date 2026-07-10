package ui;

import model.Billing;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class BillingFrame extends JPanel {

    private ArrayList<Billing> billList = new ArrayList<>();

    private DefaultTableModel tableModel;

    private JTable table;

    public BillingFrame() {

        setLayout(new BorderLayout(15,15));
        setBackground(new Color(245,247,250));

        // ================= TITLE =================

        JLabel title = new JLabel("Billing Management", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD,24));

        add(title, BorderLayout.NORTH);

        // ================= FORM =================

        JPanel form = new JPanel(new GridLayout(5,2,10,10));
        form.setBorder(BorderFactory.createTitledBorder("Billing Details"));

        JTextField invoiceField = new JTextField();
        JTextField clientField = new JTextField();
        JTextField amountField = new JTextField();

        JComboBox<String> statusBox =
                new JComboBox<>(new String[]{"Pending","Paid"});

        JButton addButton = new JButton("Generate Bill");
        JButton updateButton = new JButton("Update");
        JButton deleteButton = new JButton("Delete");

        addButton.setBackground(new Color(41,128,185));
        addButton.setForeground(Color.WHITE);

        updateButton.setBackground(new Color(243,156,18));
        updateButton.setForeground(Color.WHITE);

        deleteButton.setBackground(new Color(192,57,43));
        deleteButton.setForeground(Color.WHITE);

        form.add(new JLabel("Invoice No"));
        form.add(invoiceField);

        form.add(new JLabel("Client Name"));
        form.add(clientField);

        form.add(new JLabel("Amount"));
        form.add(amountField);

        form.add(new JLabel("Payment Status"));
        form.add(statusBox);

        JPanel buttonPanel = new JPanel();

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);

        JPanel topPanel = new JPanel(new BorderLayout());

        topPanel.add(form, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(topPanel, BorderLayout.NORTH);

        // ================= TABLE =================

        String[] columns = {

                "Invoice No",
                "Client Name",
                "Amount",
                "Payment Status"

        };

        tableModel = new DefaultTableModel(columns,0);

        table = new JTable(tableModel);

        table.setRowHeight(25);

        add(new JScrollPane(table), BorderLayout.CENTER);

        // ================= ADD BILL =================

        addButton.addActionListener(e -> {

            try{

                Billing bill = new Billing();

                bill.setInvoiceNo(
                        Integer.parseInt(invoiceField.getText()));

                bill.setClientName(
                        clientField.getText());

                bill.setAmount(
                        Double.parseDouble(amountField.getText()));

                bill.setPaymentStatus(
                        statusBox.getSelectedItem().toString());

                billList.add(bill);

                tableModel.addRow(new Object[]{

                        bill.getInvoiceNo(),
                        bill.getClientName(),
                        bill.getAmount(),
                        bill.getPaymentStatus()

                });

                clearFields(invoiceField,clientField,amountField,statusBox);

                JOptionPane.showMessageDialog(
                        this,
                        "Bill Generated Successfully");

            }

            catch(Exception ex){

                JOptionPane.showMessageDialog(
                        this,
                        "Invalid Input",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);

            }

        });

        // ================= SELECT ROW =================

        table.getSelectionModel().addListSelectionListener(e -> {

            if(!e.getValueIsAdjusting()){

                int row = table.getSelectedRow();

                if(row!=-1){

                    invoiceField.setText(
                            tableModel.getValueAt(row,0).toString());

                    clientField.setText(
                            tableModel.getValueAt(row,1).toString());

                    amountField.setText(
                            tableModel.getValueAt(row,2).toString());

                    statusBox.setSelectedItem(
                            tableModel.getValueAt(row,3).toString());

                }

            }

        });

        // ================= UPDATE BILL =================

        updateButton.addActionListener(e -> {

            int row = table.getSelectedRow();

            if(row==-1){

                JOptionPane.showMessageDialog(
                        this,
                        "Please select a bill first.");

                return;

            }

            try{

                tableModel.setValueAt(invoiceField.getText(),row,0);
                tableModel.setValueAt(clientField.getText(),row,1);
                tableModel.setValueAt(amountField.getText(),row,2);
                tableModel.setValueAt(statusBox.getSelectedItem(),row,3);

                Billing bill = billList.get(row);

                bill.setInvoiceNo(
                        Integer.parseInt(invoiceField.getText()));

                bill.setClientName(
                        clientField.getText());

                bill.setAmount(
                        Double.parseDouble(amountField.getText()));

                bill.setPaymentStatus(
                        statusBox.getSelectedItem().toString());

                clearFields(invoiceField,clientField,amountField,statusBox);

                JOptionPane.showMessageDialog(
                        this,
                        "Bill Updated Successfully");

            }

            catch(Exception ex){

                JOptionPane.showMessageDialog(
                        this,
                        "Invalid Input");

            }

        });

        // ================= DELETE BILL =================

        deleteButton.addActionListener(e -> {

            int row = table.getSelectedRow();

            if(row==-1){

                JOptionPane.showMessageDialog(
                        this,
                        "Please select a bill first.");

                return;

            }

            billList.remove(row);

            tableModel.removeRow(row);

            clearFields(invoiceField,clientField,amountField,statusBox);

            JOptionPane.showMessageDialog(
                    this,
                    "Bill Deleted Successfully");

        });

    }

    // ================= CLEAR FIELDS =================

    private void clearFields(JTextField invoice,
                             JTextField client,
                             JTextField amount,
                             JComboBox<String> status){

        invoice.setText("");
        client.setText("");
        amount.setText("");
        status.setSelectedIndex(0);

    }

}