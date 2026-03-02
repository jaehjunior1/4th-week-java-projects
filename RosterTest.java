public class RosterTest {
    public enum TrafficLight{
        RED(30),
        YELLOW(5),
        GREEN(25);

        int seconds;

        TrafficLight(int seconds) {
            this.seconds = seconds;
        }
    }


        public static void main(String[] args) {
            for (TrafficLight light : TrafficLight.values()) {
                System.out.println(light + "light stays for " + light.seconds + "seconds");
            }
        }
    
}