package university;

import java.util.ArrayList;
import java.util.List;

public class University {
    private String name;
    private final List<Faculty> faculties = new ArrayList<>();

    public University(String name) { this.name = name; }

    public String getName() { return name; }
    public List<Faculty> getFaculties() { return faculties; }

    public Faculty addFaculty(String name) {
        Faculty f = new Faculty(name);
        faculties.add(f);
        return f;
    }

    public void printStructure() {
        System.out.println("Университет: " + name + " (сотрудников: " + Employee.getCounter() + ")");
        for (Faculty f : faculties) {
            System.out.println(" Факультет: " + f.getName()
                    + (f.getDean() != null ? ", декан: " + f.getDean().getName() : ", декан не назначен"));
            for (Institute i : f.getInstitutes()) {
                System.out.println("  Кафедра: " + i);
                for (ResearchAssociate r : i.getResearchers()) {
                    System.out.println("   - " + r + ", область: " + r.getFieldOfStudy()
                            + (r instanceof Lecturer ? " [преподаватель]" : ""));
                    for (Participation p : r.getParticipations())
                        System.out.println("       проект " + p.getProject() + ", " + p.getHours() + " ч");
                    if (r instanceof Lecturer l)
                        for (Course c : l.getCourses()) System.out.println("       курс " + c);
                }
            }
        }
    }
}
