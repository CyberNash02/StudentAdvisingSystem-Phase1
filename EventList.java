
public class EventList implements IEventList {

    private Node<IEvent> head;
    private int size;

    public EventList() {
        head = null;
        size = 0;
    }

    // Add event in alphabetical order by title
    @Override
    public boolean addEvent(IEvent event) {
        Node<IEvent> newNode = new Node<>(event);

        if (head == null || event.compareTo(head.data) < 0) {
            newNode.next = head;
            head = newNode;
            size++;
            return true;
        }

        Node<IEvent> current = head;
        while (current.next != null && event.compareTo(current.next.data) > 0) {
            current = current.next;
        }
        newNode.next = current.next;
        current.next = newNode;
        size++;
        return true;
    }

    // Remove event by its unique ID
    @Override
    public boolean removeEventById(int eventId) {
        if (head == null) return false;

        if (head.data.getEventId() == eventId) {
            head = head.next;
            size--;
            return true;
        }

        Node<IEvent> current = head;
        while (current.next != null) {
            if (current.next.data.getEventId() == eventId) {
                current.next = current.next.next;
                size--;
                return true;
            }
            current = current.next;
        }
        return false;
    }

    // Return all events (already in alphabetical order)
    @Override
    public MyLinkedList<IEvent> getAllAlphabetically() {
        MyLinkedList<IEvent> result = new MyLinkedList<>();
        Node<IEvent> current = head;
        while (current != null) {
            result.add(current.data);
            current = current.next;
        }
        return result;
    }

    // Find events by exact title
    @Override
    public MyLinkedList<IEvent> findByTitle(String title) {
        MyLinkedList<IEvent> result = new MyLinkedList<>();
        Node<IEvent> current = head;
        while (current != null) {
            if (current.data.getTitle().equals(title)) result.add(current.data);
            current = current.next;
        }
        return result;
    }

    // Find events that involve a student with the given full name
    @Override
    public MyLinkedList<IEvent> findByStudentName(String studentFullName) {
        MyLinkedList<IEvent> result = new MyLinkedList<>();
        Node<IEvent> current = head;
        while (current != null) {
            IEvent event = current.data;

            if (event instanceof Meeting) {
                Meeting m = (Meeting) event;
                if (m.getStudent().getName().equals(studentFullName))
                    result.add(event);

            } else if (event instanceof Workshop) {
                Workshop w = (Workshop) event;
                Node<IStudent> p = w.getParticipants().getHead();
                while (p != null) {
                    if (p.data.getName().equals(studentFullName)) {
                        result.add(event);
                        break;
                    }
                    p = p.next;
                }
            }
            current = current.next;
        }
        return result;
    }

    @Override
    public int size() { return size; }
}