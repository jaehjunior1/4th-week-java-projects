import java.util.Scanner;

public class Calculator {
    

    // public Calculator(String answer) {
    //     this.answer = answer;
    // }

    // public String getAnswer() {
    //     return answer;
    // }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int choice;
        // String answer;
        
        do{
            System.out.println("--operators--Menu--");
            System.out.println("1. + ");
            System.out.println("2. - ");
            System.out.println("3. * ");
            System.out.println("4. / ");

            System.out.println("Enter the first number: ");

            int firstnum = scanner.nextInt();

            System.out.println("Enter the second number: ");
            int secondnum = scanner.nextInt();


            System.out.println("Choose the operation option: ");

            choice = scanner.nextInt();

            scanner.nextLine();

            String answer = "";

            if (choice == 1) {
                System.out.println(firstnum + secondnum);
                System.out.println("Do you want to perform another operation? yes/no: ");
                 String answer = scanner.nextLine();
            }else if (choice == 2) {
                System.out.println(firstnum - secondnum);
                System.out.println("Do you want to perform another operation? yes/no: ");
                 String answer = scanner.nextLine();
            }else if (choice == 3) {
                System.out.println(firstnum * secondnum);
                System.out.println("Do you want to perform another operation? yes/no: ");
                 String answer = scanner.nextLine();
            }else if (choice == 4) {
                if (secondnum == 0) {
                    System.out.println("Error!");
                    System.out.println("Do you want to perform another operation? yes/no: ");
                     String answer = scanner.nextLine();
                }else{
                    System.out.println(firstnum / secondnum);
                    System.out.println("Do you want to perform another operation? yes/no: ");
                     String answer = scanner.nextLine();
                }
            }

            if (answer.equalsIgnoreCase("no")) {
                scanner.close();
            }else{

            }
        }while (choice != 5);
        scanner.close();
    }
}
