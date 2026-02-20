//superclass
public class WeekDays{
    
    public enum Day {
        SUNDAY,
        MONDAY,
        TUESDAY,
        WEDNESDAY,
        THURSDAY,
        FRIDAY
    }
    
    public void displayDays() {
        System.out.println("Days of the week: ");

        for (Day day : Day.values()) {
            System.out.println(day);
        }
    }
    //subclass
    public static class WorkWeek extends WeekDays {

    }

    public static void main(String[] args) {

        WorkWeek workWeek = new WorkWeek();
        

        workWeek.displayDays();
    }
}