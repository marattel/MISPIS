package university;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Project {
    private String name;
    private final LocalDate start;
    private final LocalDate end;
    private final List<Participation> participations = new ArrayList<>();

    public Project(String name, LocalDate start, LocalDate end) {
        this.name = name;
        this.start = start;
        this.end = end;
    }

    public String getName() { return name; }
    public LocalDate getStart() { return start; }
    public LocalDate getEnd() { return end; }
    public List<Participation> getParticipations() { return participations; }

    public void addParticipation(Participation p) { participations.add(p); }

    public int getTotalHours() {
        int sum = 0;
        for (Participation p : participations) sum += p.getHours();
        return sum;
    }

    public ProjectStatus getStatus(LocalDate today) {
        if (today.isBefore(start)) return ProjectStatus.PLANNED;
        if (today.isAfter(end)) return ProjectStatus.FINISHED;
        return ProjectStatus.ACTIVE;
    }

    @Override
    public String toString() { return name + " [" + start + " .. " + end + "]"; }
}
