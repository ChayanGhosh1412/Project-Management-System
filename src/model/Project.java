package model;

public class Project {

    private int projectId;
    private String projectName;
    private String projectType;
    private String clientName;
    private String projectManager;
    private String priority;
    private String status;
    private String startDate;
    private String targetDate;
    private double budget;
    private int completion;

    public Project() {
    }

    public int getProjectId() {
        return projectId;
    }

    public void setProjectId(int projectId) {
        this.projectId = projectId;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public String getProjectType() {
        return projectType;
    }

    public void setProjectType(String projectType) {
        this.projectType = projectType;
    }

    public String getClientName() {
        return clientName;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
    }

    public String getProjectManager() {
        return projectManager;
    }

    public void setProjectManager(String projectManager) {
        this.projectManager = projectManager;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStartDate() {
        return startDate;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public String getTargetDate() {
        return targetDate;
    }

    public void setTargetDate(String targetDate) {
        this.targetDate = targetDate;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public int getCompletion() {
        return completion;
    }

    public void setCompletion(int completion) {
        this.completion = completion;
    }

    public void display() {

        System.out.println("Project ID : " + projectId);
        System.out.println("Project Name : " + projectName);
        System.out.println("Project Type : " + projectType);
        System.out.println("Client : " + clientName);
        System.out.println("Manager : " + projectManager);
        System.out.println("Priority : " + priority);
        System.out.println("Status : " + status);
        System.out.println("Start Date : " + startDate);
        System.out.println("Target Date : " + targetDate);
        System.out.println("Budget : " + budget);
        System.out.println("Completion : " + completion + "%");
    }

    @Override
    public String toString() {
        return projectName + " (" + projectType + ")";
    }
}