
public class DateTime implements IDateTime {

    private int year, month, day, hour, minute;

    // Constructor
    public DateTime(int year, int month, int day, int hour, int minute) {
        this.year   = year;
        this.month  = month;
        this.day    = day;
        this.hour   = hour;
        this.minute = minute;
    }

    @Override public int getYear()   { return year; }
    @Override public int getMonth()  { return month; }
    @Override public int getDay()    { return day; }
    @Override public int getHour()   { return hour; }
    @Override public int getMinute() { return minute; }

    // Formats as MM/DD/YYYY HH:MM
    @Override
    public String format() {
        return String.format("%02d/%02d/%04d %02d:%02d",
                month, day, year, hour, minute);
    }

    // Compares two DateTimes chronologically (earlier = smaller)
    @Override
    public int compareTo(IDateTime other) {
        if (this.year   != other.getYear())   return this.year   - other.getYear();
        if (this.month  != other.getMonth())  return this.month  - other.getMonth();
        if (this.day    != other.getDay())    return this.day    - other.getDay();
        if (this.hour   != other.getHour())   return this.hour   - other.getHour();
        return this.minute - other.getMinute();
    }

    @Override
    public String toString() {
        return format();
    }
}
