import java.util.Scanner;
public class Variable{
    // boolean result = true;
    // char capitalC = 'C';
    // short s = 10000;
    // byte b = 100;
    // int i = 100000;
    
    public void main(String[] args) {
        // System.out.println("Result:" + result);
        // System.out.println("Character:" + capitalC);
        // System.out.println("Short:" + s);
        // System.out.println("Byte:" + b);
        // System.out.println("Integer:" + i);

        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();

        if(a == b) {
            System.out.println("Equal");
        }else if (a > b) {
            System.out.println("a is greater");
        }else {
            System.out.println("a is lesser");
        }

    }
}
