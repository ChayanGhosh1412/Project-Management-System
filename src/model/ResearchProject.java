package model;

public class ResearchProject extends Project {

    private String researchArea;
    private int researchDuration;

    public String getResearchArea() {
        return researchArea;
    }

    public void setResearchArea(String researchArea) {
        this.researchArea = researchArea;
    }

    public int getResearchDuration() {
        return researchDuration;
    }

    public void setResearchDuration(int researchDuration) {
        this.researchDuration = researchDuration;
    }

    @Override
    public String toString() {

        return "Research Project : " +
                getProjectName() +
                " | Area : " + researchArea;

    }

}