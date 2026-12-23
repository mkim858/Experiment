package StudySession;
public class StudySession {

    private String name;
    private int minutes;

    public StudySession(String name, int minutes)
    {
        this.name = name;
        this.minutes = minutes;
    }

    public String getName()
    {
        return name;
    }
    public int getMinutes()
    {
        return minutes;
    }
}