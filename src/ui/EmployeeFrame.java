package ui;

import model.Employee;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class EmployeeFrame extends JPanel {

    private ArrayList<Employee> employeeList = new ArrayList<>();

    private DefaultTableModel tableModel;

    private JTable table;

    public EmployeeFrame() {

        setLayout(new BorderLayout(15,15));
        setBackground(new Color(245,247,250));

        // ================= TITLE =================

        JLabel title = new JLabel("Employee Management",SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI",Font.BOLD,24));

        add(title,BorderLayout.NORTH);

        // ================= FORM =================

        JPanel form = new JPanel(new GridLayout(7,2,10,10));
        form.setBorder(BorderFactory.createTitledBorder("Employee Details"));

        JTextField idField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField designationField = new JTextField();
        JTextField departmentField = new JTextField();
        JTextField skillField = new JTextField();
        JTextField emailField = new JTextField();
        JTextField phoneField = new JTextField();

        JButton addButton = new JButton("Add");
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

        form.add(new JLabel("Designation"));
        form.add(designationField);

        form.add(new JLabel("Department"));
        form.add(departmentField);

        form.add(new JLabel("Skill"));
        form.add(skillField);

        form.add(new JLabel("Email"));
        form.add(emailField);

        form.add(new JLabel("Phone"));
        form.add(phoneField);

        JPanel buttonPanel = new JPanel();

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);

        JPanel topPanel = new JPanel(new BorderLayout());

        topPanel.add(form,BorderLayout.CENTER);
        topPanel.add(buttonPanel,BorderLayout.SOUTH);

        add(topPanel,BorderLayout.NORTH);

        // ================= TABLE =================

        String columns[]={
                "ID",
                "Name",
                "Designation",
                "Department",
                "Skill",
                "Email",
                "Phone"
        };

        tableModel = new DefaultTableModel(columns,0);

        table = new JTable(tableModel);

        table.setRowHeight(25);

        add(new JScrollPane(table),BorderLayout.CENTER);

        // ================= ADD =================

        addButton.addActionListener(e->{

            try{

                Employee emp = new Employee();

                emp.setEmployeeId(Integer.parseInt(idField.getText()));
                emp.setEmployeeName(nameField.getText());
                emp.setDesignation(designationField.getText());
                emp.setDepartment(departmentField.getText());
                emp.setSkill(skillField.getText());
                emp.setEmail(emailField.getText());
                emp.setPhone(phoneField.getText());

                employeeList.add(emp);

                tableModel.addRow(new Object[]{

                        emp.getEmployeeId(),
                        emp.getEmployeeName(),
                        emp.getDesignation(),
                        emp.getDepartment(),
                        emp.getSkill(),
                        emp.getEmail(),
                        emp.getPhone()

                });

                clearFields(idField,nameField,designationField,
                        departmentField,skillField,emailField,phoneField);

                JOptionPane.showMessageDialog(this,
                        "Employee Added Successfully");

            }

            catch(Exception ex){

                JOptionPane.showMessageDialog(this,
                        "Invalid Input");

            }

        });

        // ================= SELECT =================

        table.getSelectionModel().addListSelectionListener(e->{

            if(!e.getValueIsAdjusting()){

                int row=table.getSelectedRow();

                if(row!=-1){

                    idField.setText(tableModel.getValueAt(row,0).toString());
                    nameField.setText(tableModel.getValueAt(row,1).toString());
                    designationField.setText(tableModel.getValueAt(row,2).toString());
                    departmentField.setText(tableModel.getValueAt(row,3).toString());
                    skillField.setText(tableModel.getValueAt(row,4).toString());
                    emailField.setText(tableModel.getValueAt(row,5).toString());
                    phoneField.setText(tableModel.getValueAt(row,6).toString());

                }

            }

        });

        // ================= UPDATE =================

        updateButton.addActionListener(e->{

            int row=table.getSelectedRow();

            if(row==-1){

                JOptionPane.showMessageDialog(this,
                        "Please select an employee.");

                return;

            }

            Employee emp=employeeList.get(row);

            emp.setEmployeeId(Integer.parseInt(idField.getText()));
            emp.setEmployeeName(nameField.getText());
            emp.setDesignation(designationField.getText());
            emp.setDepartment(departmentField.getText());
            emp.setSkill(skillField.getText());
            emp.setEmail(emailField.getText());
            emp.setPhone(phoneField.getText());

            tableModel.setValueAt(emp.getEmployeeId(),row,0);
            tableModel.setValueAt(emp.getEmployeeName(),row,1);
            tableModel.setValueAt(emp.getDesignation(),row,2);
            tableModel.setValueAt(emp.getDepartment(),row,3);
            tableModel.setValueAt(emp.getSkill(),row,4);
            tableModel.setValueAt(emp.getEmail(),row,5);
            tableModel.setValueAt(emp.getPhone(),row,6);

            clearFields(idField,nameField,designationField,
                    departmentField,skillField,emailField,phoneField);

            JOptionPane.showMessageDialog(this,
                    "Employee Updated Successfully");

        });

        // ================= DELETE =================

        deleteButton.addActionListener(e->{

            int row=table.getSelectedRow();

            if(row==-1){

                JOptionPane.showMessageDialog(this,
                        "Please select an employee.");

                return;

            }

            employeeList.remove(row);

            tableModel.removeRow(row);

            clearFields(idField,nameField,designationField,
                    departmentField,skillField,emailField,phoneField);

            JOptionPane.showMessageDialog(this,
                    "Employee Deleted Successfully");

        });

    }

    private void clearFields(JTextField id,
                             JTextField name,
                             JTextField designation,
                             JTextField department,
                             JTextField skill,
                             JTextField email,
                             JTextField phone){

        id.setText("");
        name.setText("");
        designation.setText("");
        department.setText("");
        skill.setText("");
        email.setText("");
        phone.setText("");

    }

}