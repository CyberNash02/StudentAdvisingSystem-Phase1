
public class Meeting extends Event implements IMeeting {

    private IStudent student;

    public Meeting(String title, IDateTime startDateTime,
                   IDateTime endDateTime, String location, IStudent student) {
        super(title, startDateTime, endDateTime, location);
        this.student = student;
    }

    @Override public IStudent getStudent()              { return student; }
    @Override public void setStudent(IStudent student)  { this.student = student; }

    // Check if a student is in this meeting
    @Override
    public boolean hasStudent(int studentId) {
        return student != null && student.getStudentId() == studentId;
    }

    @Override
    public String toString() {
        return "Meeting{ID="   + getEventId()            +
               ", Title='"     + getTitle()              + "'" +
               ", Start="      + getStartDateTime().format() +
               ", End="        + getEndDateTime().format()   +
               ", Location='"  + getLocation()           + "'" +
               ", Student='"   + student.getName()       + "'}";
    }
}