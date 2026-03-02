import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ShoppingList {
    public static void main(String[] args) {
        List<String> items = new ArrayList<>();
        
        Scanner scanner = new Scanner(System.in);
        String choice;

        do {
            System.out.println("Enter the of item: ");
            String item = scanner.nextLine();
            items.add(item);
             
            System.out.println("Do you want to add another item: (yes/no): ");
            choice = scanner.nextLine();
        } while (choice.equalsIgnoreCase("yes"));

        System.out.println("Your Shoppping List: ");
        for (String i : items) {
            System.out.println("- " + i);
        }

        scanner.close();

        

    }


}