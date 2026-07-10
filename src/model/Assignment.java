package model;

public class Assignment {

    private int employeeId;
    private String employeeName;
    private String projectName;

    public Assignment() {
    }

    public Assignment(int employeeId, String employeeName, String projectName) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.projectName = projectName;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    @Override
    public String toString() {
        return employeeId + " | " + employeeName + " → " + projectName;
    }
}