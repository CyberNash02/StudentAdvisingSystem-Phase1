
public class StudentList implements IStudentList {

    private Node<IStudent> head;
    private int size;

    public StudentList() {
        head = null;
        size = 0;
    }

    // Insert in sorted order by studentId
    @Override
    public boolean add(IStudent student) {
        // Check for duplicate ID
        if (findById(student.getStudentId()) != null) return false;

        Node<IStudent> newNode = new Node<>(student);

        // Insert at head if list empty or new student has smaller ID
        if (head == null || student.compareTo(head.data) < 0) {
            newNode.next = head;
            head = newNode;
            size++;
            return true;
        }

        // Find correct position
        Node<IStudent> current = head;
        while (current.next != null && student.compareTo(current.next.data) > 0) {
            current = current.next;
        }
        newNode.next = current.next;
        current.next = newNode;
        size++;
        return true;
    }

    // Find student by ID
    @Override
    public IStudent findById(int studentId) {
        Node<IStudent> current = head;
        while (current != null) {
            if (current.data.getStudentId() == studentId) return current.data;
            current = current.next;
        }
        return null;
    }

    // Find students by exact full name
    @Override
    public MyLinkedList<IStudent> findByName(String fullName) {
        MyLinkedList<IStudent> result = new MyLinkedList<>();
        Node<IStudent> current = head;
        while (current != null) {
            if (current.data.getName().equals(fullName)) result.add(current.data);
            current = current.next;
        }
        return result;
    }

    // Find students whose name contains the partial string (case-insensitive)
    @Override
    public MyLinkedList<IStudent> findByNameContains(String partialName) {
        MyLinkedList<IStudent> result = new MyLinkedList<>();
        Node<IStudent> current = head;
        while (current != null) {
            if (current.data.getName().toLowerCase()
                    .contains(partialName.toLowerCase())) {
                result.add(current.data);
            }
            current = current.next;
        }
        return result;
    }

    // Find student by email
    @Override
    public IStudent findByEmail(String email) {
        Node<IStudent> current = head;
        while (current != null) {
            if (current.data.getEmail().equals(email)) return current.data;
            current = current.next;
        }
        return null;
    }

    // Find all students with a given major
    @Override
    public MyLinkedList<IStudent> findByMajor(String major) {
        MyLinkedList<IStudent> result = new MyLinkedList<>();
        Node<IStudent> current = head;
        while (current != null) {
            if (current.data.getMajor().equals(major)) result.add(current.data);
            current = current.next;
        }
        return result;
    }

    // Find all students at a given year level
    @Override
    public MyLinkedList<IStudent> findByYearLevel(int yearLevel) {
        MyLinkedList<IStudent> result = new MyLinkedList<>();
        Node<IStudent> current = head;
        while (current != null) {
            if (current.data.getYearLevel() == yearLevel) result.add(current.data);
            current = current.next;
        }
        return result;
    }

    // Return all students
    @Override
    public MyLinkedList<IStudent> getAll() {
        MyLinkedList<IStudent> result = new MyLinkedList<>();
        Node<IStudent> current = head;
        while (current != null) {
            result.add(current.data);
            current = current.next;
        }
        return result;
    }

    // Delete student by ID
    @Override
    public boolean deleteById(int studentId) {
        if (head == null) return false;

        // If head is the student to delete
        if (head.data.getStudentId() == studentId) {
            head = head.next;
            size--;
            return true;
        }

        // Search for the student
        Node<IStudent> current = head;
        while (current.next != null) {
            if (current.next.data.getStudentId() == studentId) {
                current.next = current.next.next;
                size--;
                return true;
            }
            current = current.next;
        }
        return false;
    }

    @Override
    public int size() { return size; }
}
