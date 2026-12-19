package university;

import java.util.ArrayList;
import java.util.List;

public class ResearchAssociate extends Employee {
    private String fieldOfStudy;
    private final List<Institute> institutes = new ArrayList<>();
    private final List<Participation> participations = new ArrayList<>();

    public ResearchAssociate(int ssNo, String name, String email, String fieldOfStudy) {
        super(ssNo, name, email);
        this.fieldOfStudy = fieldOfStudy;
    }

    public String getFieldOfStudy() { return fieldOfStudy; }
    public void setFieldOfStudy(String fieldOfStudy) { this.fieldOfStudy = fieldOfStudy; }
    public List<Institute> getInstitutes() { return institutes; }
    public List<Participation> getParticipations() { return participations; }

    public void attachTo(Institute institute) {
        if (!institutes.contains(institute)) {
            institutes.add(institute);
            institute.addResearcher(this);
        }
    }

    public Participation joinProject(Project project, int hours) {
        Participation p = new Participation(this, project, hours);
        participations.add(p);
        project.addParticipation(p);
        return p;
    }
}
