
public abstract class Event implements IEvent {

    private static int counter = 0; // auto-generates unique IDs
    private final int eventId;
    private String title;
    private final IDateTime startDateTime; // cannot change after creation
    private final IDateTime endDateTime;   // cannot change after creation
    private String location;

    // Constructor
    public Event(String title, IDateTime startDateTime,
                 IDateTime endDateTime, String location) {
        this.eventId       = ++counter;
        this.title         = title;
        this.startDateTime = startDateTime;
        this.endDateTime   = endDateTime;
        this.location      = location;
    }

    @Override public int getEventId()             { return eventId; }
    @Override public String getTitle()            { return title; }
    @Override public void setTitle(String title)  { this.title = title; }
    @Override public IDateTime getStartDateTime() { return startDateTime; }
    @Override public IDateTime getEndDateTime()   { return endDateTime; }
    @Override public String getLocation()         { return location; }
    @Override public void setLocation(String location) { this.location = location; }

    // Compare events alphabetically by title
    @Override
    public int compareTo(IEvent other) {
        return this.title.compareTo(other.getTitle());
    }

    @Override
    public String toString() {
        return "Event{ID="    + eventId        +
               ", Title='"   + title           + "'" +
               ", Start="    + startDateTime.format() +
               ", End="      + endDateTime.format()   +
               ", Location='"+ location        + "'}";
    }
}