
public interface IWorkshop extends IEvent {
    MyLinkedList<IStudent> getParticipants();
    boolean addParticipant(IStudent student);
    boolean removeParticipantById(int studentId);
    boolean isEmpty();
}