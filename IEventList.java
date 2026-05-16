
public interface IEventList {
    boolean addEvent(IEvent event);
    boolean removeEventById(int eventId);
    MyLinkedList<IEvent> getAllAlphabetically();
    MyLinkedList<IEvent> findByTitle(String title);
    MyLinkedList<IEvent> findByStudentName(String studentFullName);
    int size();
}