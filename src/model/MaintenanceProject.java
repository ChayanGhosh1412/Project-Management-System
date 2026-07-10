package model;

public class MaintenanceProject extends Project {

    private int supportMonths;
    private String serviceLevel;

    public int getSupportMonths() {
        return supportMonths;
    }

    public void setSupportMonths(int supportMonths) {
        this.supportMonths = supportMonths;
    }

    public String getServiceLevel() {
        return serviceLevel;
    }

    public void setServiceLevel(String serviceLevel) {
        this.serviceLevel = serviceLevel;
    }

    @Override
    public String toString() {

        return "Maintenance Project : " +
                getProjectName() +
                " | SLA : " + serviceLevel;

    }

}