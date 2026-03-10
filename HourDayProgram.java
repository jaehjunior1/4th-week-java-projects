

     public interface InnerHoursDayCalculator {
    
        int getHoursInDay();
        int getMinutesInDay();
    }
    
     class DayTime implements InnerHoursDayCalculator {

        @Override
        public int getHoursInDay() {
            return 24;
        }

        @Override
        public int getMinutesInDay() {
            return 24 * 60;
        }
    }
    public class HourDayProgram {
   
    public static void main(String[] args) {
        
        InnerHoursDayCalculator calculator = new DayTime();

        System.out.println(" This are the Hours in a day: " + calculator.getHoursInDay());
        System.out.println("Minutes in a day: " + calculator.getMinutesInDay());
    }
    }