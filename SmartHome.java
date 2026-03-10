import java.security.PublicKey;

public class SmartHome {
    private String owner;

    //Constructor
    public SmartHome(String owner) {
        this.owner = owner;
    }

    //public method
    public void showOwner() {
        System.out.println("Home owner: " + owner);
    }

    //------ NON STATIC NESTED CLASS -------
    class Light {
        public void turnOn() {
            System.out.println("Light is ON");
        }
        public void turnOff() {
            System.out.println("Light is OFF");
        }
    }

    // ------- STATIC NESTED CLASS -------
    static class SecuritySystem {
    
        public void activated() {
            System.out.println("Security system activated");
        }

        public void Deactivated() {
            System.out.println("Security System Deactivated!");
        }
    }
    
    public interface Alert {
    
        public void sendAlert();
    }
 
    

}