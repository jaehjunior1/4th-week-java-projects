import java.security.Security;
import java.util.Scanner;



public class Main {

    public static void main(String[] args) {
        Scanner  input = new Scanner(System.in);
    

    SmartHome home = new SmartHome("Abdullahi");

    // Access public method
    home.showOwner();

    //creating object of non-static nested class
    SmartHome.Light light = home.new Light();

    // Creating object of static nested class
    SmartHome.SecuritySystem security = new SmartHome.SecuritySystem();

    // SmartHome.Alert alert;
    
    // Anonymous clas

    SmartHome.Alert alert = new SmartHome.Alert() {
        public void sendAlert() {
            System.out.println("ALERT! Intruder detected!");
        }
    };
    

    int choice;

    do {
        System.out.println("SMART HOME CONTROL");
        System.out.println("1. TurnON  Light");
        System.out.println("2. Turn OFF Light");
        System.out.println("3. Activate Security");
        System.out.println("4. Deactivate Security");
        System.out.println("5. Send Alert");
        System.out.println("6. Exit");

        System.out.println("Choose option: ");
        choice = input.nextInt();
        input.nextLine();

        switch (choice) {
            

            case 1:
                light.turnOn();
                break;
                
            case 2:
                light.turnOff();
                break;

            case 3:
                security.activated();
                break;

            case 4:
                security.Deactivated();
                break;

            case 5:
                alert.sendAlert();
                break;
            
            case 6:
                System.out.println("System shutting down...");


        
            default:
                System.out.println("Invalid option!");
                
        }
    } while (choice != 6);
    input.close();

}

}
