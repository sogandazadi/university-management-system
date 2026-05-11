package Model;

public class Section {
    private Days days;
    private String time;

    public Section(Days days, String time) {
        this.days = days;
        this.time = time;
    }
    public Section(){

    }

    public Days getDays() {
        return days;
    }

    public void setDays(Days days) {
        this.days = days;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }
    @Override
    public String toString() {
        return "Section{" +
                "days=" + days +
                ", hour='" + time + '\'' +
                '}';
    }
}
