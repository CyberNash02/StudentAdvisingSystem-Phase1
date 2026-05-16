public class Student implements IStudent {

    private String name;
    private final int studentId; // final = cannot be changed after creation
    private String email;
    private String major;
    private int yearLevel;
    private String notes;
    private MyLinkedList<IEvent> schedule;
    // Constructor - studentId is required and can never change
    public Student(int studentId, String name, String email,
                   String major, int yearLevel) {
        this.studentId = studentId;
        this.name      = name;
        this.email     = email;
        this.major     = major;
        this.yearLevel = yearLevel;
        this.notes     = "";
        this.schedule = new MyLinkedList<>();
    }

    @Override public String getName()            { return name; }
    @Override public void setName(String name)   { this.name = name; }
    @Override public int getStudentId()          { return studentId; }
    @Override public String getEmail()           { return email; }
    @Override public void setEmail(String email) { this.email = email; }
    @Override public String getMajor()           { return major; }
    @Override public void setMajor(String major) { this.major = major; }
    @Override public int getYearLevel()          { return yearLevel; }
    @Override public void setYearLevel(int yearLevel) { this.yearLevel = yearLevel; }
    @Override public String getNotes()           { return notes; }
    @Override public void setNotes(String notes) { this.notes = notes; }

    // Returns everything before the first space in the name
    @Override
    public String getFirstName() {
        int spaceIndex = name.indexOf(' ');
        if (spaceIndex == -1) return name; // no space = whole name is first name
        return name.substring(0, spaceIndex);
    }

    @Override
    public MyLinkedList<IEvent> getSchedule() {
        return schedule;
    }

    // Compares students by studentId (for sorted insertion)
    @Override
    public int compareTo(IStudent other) {
        return this.studentId - other.getStudentId();
    }

    @Override
    public String toString() {
        return "Student{ID=" + studentId +
               ", Name='"    + name      + "'" +
               ", Email='"   + email     + "'" +
               ", Major='"   + major     + "'" +
               ", Year="     + yearLevel + "}";
    }
}