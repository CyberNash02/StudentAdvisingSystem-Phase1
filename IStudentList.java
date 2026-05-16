
public interface IStudentList {
    boolean add(IStudent student);
    IStudent findById(int studentId);
    MyLinkedList<IStudent> findByName(String fullName);
    MyLinkedList<IStudent> findByNameContains(String partialName);
    IStudent findByEmail(String email);
    MyLinkedList<IStudent> findByMajor(String major);
    MyLinkedList<IStudent> findByYearLevel(int yearLevel);
    MyLinkedList<IStudent> getAll();
    boolean deleteById(int studentId);
    int size();
}