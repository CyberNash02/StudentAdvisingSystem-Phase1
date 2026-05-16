import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class AdvisingSystem implements IAdvisingSystem {

    private StudentList students;
    private EventList events;

    public AdvisingSystem() {
        students = new StudentList();
        events   = new EventList();
    }

    // ─── CSV LOADING ────────────────────────────────────────────

    @Override
    public boolean loadStudentsFromCSV(String filePath) {
        try {
            BufferedReader br = new BufferedReader(new FileReader(filePath));
            String line = br.readLine(); // skip header
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length < 5) continue;
                int    id        = Integer.parseInt(parts[0].trim());
                String name      = parts[1].trim();
                String email     = parts[2].trim();
                String major     = parts[3].trim();
                int    yearLevel = Integer.parseInt(parts[4].trim());
                Student s = new Student(id, name, email, major, yearLevel);
                students.add(s);
            }
            br.close();
            return true;
        } catch (IOException e) {
            System.out.println("Error loading students: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean loadEventsFromCSV(String filePath) {
        try {
            BufferedReader br = new BufferedReader(new FileReader(filePath));
            String line = br.readLine(); // skip header

            int currentEventId     = -1;
            Workshop currentWorkshop = null;

            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length < 7) continue;

                int    eventId   = Integer.parseInt(parts[0].trim());
                String title     = parts[1].trim();
                String type      = parts[2].trim();
                int    studentId = Integer.parseInt(parts[3].trim());
                IDateTime start  = parseSingleDateTime(parts[4].trim());
                IDateTime end    = parseSingleDateTime(parts[5].trim());
                String location  = parts[6].trim();

                IStudent student = students.findById(studentId);
                if (student == null) continue;

                if (type.equalsIgnoreCase("Meeting")) {
                    if (!hasConflict(student, start, end)) {
                        Meeting m = new Meeting(title, start, end, location, student);
                        events.addEvent(m);
                        student.getSchedule().add(m);
                    }

                } else if (type.equalsIgnoreCase("Workshop")) {
                    // New event ID means a new workshop
                    if (eventId != currentEventId) {
                        // Save the previous workshop first
                        if (currentWorkshop != null && !currentWorkshop.isEmpty()) {
                            events.addEvent(currentWorkshop);
                        }
                        currentWorkshop = new Workshop(title, start, end, location);
                        currentEventId  = eventId;
                    }
                    // Add student to current workshop if no conflict
                    if (!hasConflict(student, start, end)) {
                        currentWorkshop.addParticipant(student);
                        student.getSchedule().add(currentWorkshop);
                    }
                }
            }

            // Save the very last workshop
            if (currentWorkshop != null && !currentWorkshop.isEmpty()) {
                events.addEvent(currentWorkshop);
            }

            br.close();
            return true;
        } catch (IOException e) {
            System.out.println("Error loading events: " + e.getMessage());
            return false;
        }
    }

    // Parses "M/D/YYYY H:MM" format from CSV
    private IDateTime parseSingleDateTime(String dateTime) {
        String[] parts = dateTime.split(" ");
        String[] d     = parts[0].split("/");
        String[] t     = parts[1].split(":");
        return new DateTime(
            Integer.parseInt(d[2].trim()),  // year
            Integer.parseInt(d[0].trim()),  // month
            Integer.parseInt(d[1].trim()),  // day
            Integer.parseInt(t[0].trim()),  // hour
            Integer.parseInt(t[1].trim())   // minute
        );
    }

    // ─── CONFLICT CHECK ─────────────────────────────────────────

    private boolean hasConflict(IStudent student, IDateTime start, IDateTime end) {
        Node<IEvent> current = student.getSchedule().getHead();
        while (current != null) {
            IEvent e = current.data;
            boolean overlaps = start.compareTo(e.getEndDateTime())  < 0 &&
                               end.compareTo(e.getStartDateTime())  > 0;
            if (overlaps) return true;
            current = current.next;
        }
        return false;
    }

    // ─── STUDENT OPERATIONS ─────────────────────────────────────

    @Override
    public boolean addStudent(IStudent student) {
        return students.add(student);
    }

    @Override
    public IStudent searchStudentById(int studentId) {
        return students.findById(studentId);
    }

    @Override
    public IStudent searchStudentByEmail(String email) {
        return students.findByEmail(email);
    }

    @Override
    public void printStudentsByMajor(String major) {
        MyLinkedList<IStudent> list = students.findByMajor(major);
        if (list.isEmpty()) { System.out.println("No students found."); return; }
        Node<IStudent> cur = list.getHead();
        while (cur != null) { System.out.println(cur.data); cur = cur.next; }
    }

    @Override
    public void printStudentsByYearLevel(int yearLevel) {
        MyLinkedList<IStudent> list = students.findByYearLevel(yearLevel);
        if (list.isEmpty()) { System.out.println("No students found."); return; }
        Node<IStudent> cur = list.getHead();
        while (cur != null) { System.out.println(cur.data); cur = cur.next; }
    }

    @Override
    public void printStudentsByName(String fullName) {
        MyLinkedList<IStudent> list = students.findByName(fullName);
        if (list.isEmpty()) { System.out.println("No students found."); return; }
        Node<IStudent> cur = list.getHead();
        while (cur != null) { System.out.println(cur.data); cur = cur.next; }
    }

    @Override
    public void printStudentsByPartialName(String partialName) {
        MyLinkedList<IStudent> list = students.findByNameContains(partialName);
        if (list.isEmpty()) { System.out.println("No students found."); return; }
        Node<IStudent> cur = list.getHead();
        while (cur != null) { System.out.println(cur.data); cur = cur.next; }
    }

    @Override
    public void printAllStudents() {
        MyLinkedList<IStudent> list = students.getAll();
        if (list.isEmpty()) { System.out.println("No students found."); return; }
        Node<IStudent> cur = list.getHead();
        while (cur != null) { System.out.println(cur.data); cur = cur.next; }
    }

    @Override
    public boolean deleteStudent(int studentId) {
        IStudent student = students.findById(studentId);
        if (student == null) return false;

        // Cascade delete all events involving this student
        MyLinkedList<IEvent> allEvents = events.getAllAlphabetically();
        Node<IEvent> cur = allEvents.getHead();
        while (cur != null) {
            IEvent e = cur.data;
            if (e instanceof Meeting) {
                if (((Meeting) e).getStudent().getStudentId() == studentId)
                    events.removeEventById(e.getEventId());
            } else if (e instanceof Workshop) {
                Workshop w = (Workshop) e;
                w.removeParticipantById(studentId);
                if (w.isEmpty()) events.removeEventById(w.getEventId());
            }
            cur = cur.next;
        }
        return students.deleteById(studentId);
    }

    // ─── SCHEDULING ─────────────────────────────────────────────

    @Override
    public boolean scheduleMeeting(String title, IDateTime start,
                                   IDateTime end, String location, int studentId) {
        IStudent student = students.findById(studentId);
        if (student == null) return false;
        if (hasConflict(student, start, end)) return false;

        Meeting m = new Meeting(title, start, end, location, student);
        events.addEvent(m);
        student.getSchedule().add(m);
        return true;
    }

    @Override
    public boolean scheduleWorkshop(String title, IDateTime start,
                                    IDateTime end, String location, int[] studentIds) {
        MyLinkedList<IStudent> toAdd = new MyLinkedList<>();

        for (int id : studentIds) {
            IStudent st = students.findById(id);
            if (st == null || hasConflict(st, start, end)) return false;
            toAdd.add(st);
        }

        Workshop w = new Workshop(title, start, end, location);
        Node<IStudent> cur = toAdd.getHead();
        while (cur != null) {
            w.addParticipant(cur.data);
            cur.data.getSchedule().add(w);
            cur = cur.next;
        }
        events.addEvent(w);
        return true;
    }

    // ─── EVENT PRINTING ─────────────────────────────────────────

    @Override
    public void printEventDetailsByTitle(String title) {
        MyLinkedList<IEvent> list = events.findByTitle(title);
        if (list.isEmpty()) { System.out.println("No events found."); return; }
        Node<IEvent> cur = list.getHead();
        while (cur != null) { System.out.println(cur.data); cur = cur.next; }
    }

    @Override
    public void printEventDetailsByStudentName(String studentName) {
        MyLinkedList<IEvent> list = events.findByStudentName(studentName);
        if (list.isEmpty()) { System.out.println("No events found."); return; }
        Node<IEvent> cur = list.getHead();
        while (cur != null) { System.out.println(cur.data); cur = cur.next; }
    }

    @Override
    public void printWorkshopStudents(String workshopTitle) {
        MyLinkedList<IEvent> list = events.findByTitle(workshopTitle);
        if (list.isEmpty()) { System.out.println("No events found."); return; }
        Node<IEvent> cur = list.getHead();
        while (cur != null) {
            if (cur.data instanceof Workshop) {
                Workshop w = (Workshop) cur.data;
                System.out.println("Workshop: " + w.getTitle());
                Node<IStudent> p = w.getParticipants().getHead();
                while (p != null) {
                    System.out.println("  " + p.data);
                    p = p.next;
                }
            }
            cur = cur.next;
        }
    }

    @Override
    public void printAllEventsAlphabetically() {
        MyLinkedList<IEvent> list = events.getAllAlphabetically();
        if (list.isEmpty()) { System.out.println("No events found."); return; }
        Node<IEvent> cur = list.getHead();
        while (cur != null) { System.out.println(cur.data); cur = cur.next; }
    }
}