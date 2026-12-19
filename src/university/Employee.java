package university;

public abstract class Employee {
    private static int counter = 0;

    private final int ssNo;
    private String name;
    private String email;

    protected Employee(int ssNo, String name, String email) {
        this.ssNo = ssNo;
        this.name = name;
        this.email = email;
        counter++;
    }

    public int getSsNo() { return ssNo; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public static int getCounter() { return counter; }

    @Override
    public String toString() {
        return name + " (ssNo=" + ssNo + ", " + email + ")";
    }
}
