package university;

import java.util.ArrayList;
import java.util.List;

public class Institute {
    private String name;
    private String address;
    private final List<ResearchAssociate> researchers = new ArrayList<>();

    Institute(String name, String address) {
        this.name = name;
        this.address = address;
    }

    public String getName() { return name; }
    public String getAddress() { return address; }
    public List<ResearchAssociate> getResearchers() { return researchers; }

    public void addResearcher(ResearchAssociate r) {
        if (!researchers.contains(r)) {
            researchers.add(r);
            r.attachTo(this);
        }
    }

    @Override
    public String toString() { return name + ", " + address; }
}
