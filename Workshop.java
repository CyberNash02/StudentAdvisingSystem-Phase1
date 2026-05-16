
public class Workshop extends Event implements IWorkshop {

    private MyLinkedList<IStudent> participants;

    public Workshop(String title, IDateTime startDateTime,
                    IDateTime endDateTime, String location) {
        super(title, startDateTime, endDateTime, location);
        this.participants = new MyLinkedList<>();
    }

    @Override
    public MyLinkedList<IStudent> getParticipants() {
        return participants;
    }

    // Add a student to the workshop
    @Override
    public boolean addParticipant(IStudent student) {
        // Check if already added
        Node<IStudent> current = participants.getHead();
        while (current != null) {
            if (current.data.getStudentId() == student.getStudentId()) return false;
            current = current.next;
        }
        participants.add(student);
        return true;
    }

    // Remove a student from the workshop by ID
    @Override
    public boolean removeParticipantById(int studentId) {
        Node<IStudent> current = participants.getHead();
        int index = 0;
        while (current != null) {
            if (current.data.getStudentId() == studentId) {
                participants.remove(index);
                return true;
            }
            current = current.next;
            index++;
        }
        return false;
    }

    @Override
    public boolean isEmpty() {
        return participants.isEmpty();
    }

    // Check if a student participates in this workshop
    @Override
    public boolean hasStudent(int studentId) {
        Node<IStudent> current = participants.getHead();
        while (current != null) {
            if (current.data.getStudentId() == studentId) return true;
            current = current.next;
        }
        return false;
    }

    @Override
    public String toString() {
        return "Workshop{ID="  + getEventId()  +
               ", Title='"     + getTitle()    + "'" +
               ", Start="      + getStartDateTime().format() +
               ", End="        + getEndDateTime().format()   +
               ", Location='"  + getLocation() + "'" +
               ", Participants=" + participants.size() + "}";
    }
}