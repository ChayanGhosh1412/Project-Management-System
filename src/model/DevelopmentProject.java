package model;

public class DevelopmentProject extends Project {

    private String technologyStack;
    private String developmentMethodology;

    public String getTechnologyStack() {
        return technologyStack;
    }

    public void setTechnologyStack(String technologyStack) {
        this.technologyStack = technologyStack;
    }

    public String getDevelopmentMethodology() {
        return developmentMethodology;
    }

    public void setDevelopmentMethodology(String developmentMethodology) {
        this.developmentMethodology = developmentMethodology;
    }

    @Override
    public String toString() {

        return "Development Project : " +
                getProjectName() +
                " | Tech : " + technologyStack +
                " | Method : " + developmentMethodology;
    }

}