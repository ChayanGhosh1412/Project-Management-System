package model;

public class Employee {

    private int employeeId;
    private String employeeName;
    private String designation;
    private String skill;
    private String department;
    private String email;
    private String phone;


    // Default Constructor
    public Employee() {

    }

    // Parameterized Constructor
    public Employee(int employeeId, String employeeName,
                    String designation, String skill) {

        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.designation = designation;
        this.skill = skill;
    }

    // Getters
    public int getEmployeeId() {
        return employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public String getDesignation() {
        return designation;
    }

    public String getSkill() {
        return skill;
    }

    public String getDepartment() {
        return department;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    // Setters
    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public void setSkill(String skill) {
        this.skill = skill;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }


    // Display Method
    public void display() {
        System.out.println("Employee ID : " + employeeId);
        System.out.println("Name        : " + employeeName);
        System.out.println("Designation : " + designation);
        System.out.println("Skill       : " + skill);
    }

    // Used when displaying in lists
    @Override
    public String toString() {
        return employeeId + " - " + employeeName + " (" + designation + ")";
    }
}