package university;

import java.util.ArrayList;
import java.util.List;

public class Faculty {
    private String name;
    private Employee dean;
    private final List<Institute> institutes = new ArrayList<>();

    Faculty(String name) {
        this.name = name;
    }

    public String getName() { return name; }
    public Employee getDean() { return dean; }
    public void setDean(Employee dean) { this.dean = dean; }
    public List<Institute> getInstitutes() { return institutes; }

    public Institute addInstitute(String name, String address) {
        Institute i = new Institute(name, address);
        institutes.add(i);
        return i;
    }
}
