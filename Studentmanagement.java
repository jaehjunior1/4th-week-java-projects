import java.util.Scanner;

public class Studentmanagement {
    String name;
    int id;
    int age;
    String course;
    String password;
 
    public Studentmanagement(String name, int id, int age, String course, String password) {
        this.name = name;
        this.id = id;
        this.age = age;
        this.course = course;
        this.password = password;
    }
    public String getName() {
        return name;
    }
    public int getId() {
        return id;
    }
    public int getAge() {
        return age;
    }
    public String getCourse() {
        return course;
    }
    public String getPassword() {
        return password;
    }
  
    public void updateName(String newName) {
        if (newName == null || newName.isEmpty()) {
            System.out.println("Name updated failed: Cannot be empty.");
            return;
        }
        System.out.println("Name updated from" + this.name + " -> " + newName);
        this.name = newName;
    }

    public void updateAge(int newAge) {
        if (newAge < 18) {
            System.out.println("Age updated failed: Cannot be empty.");
            return;

        } 
        System.out.println("Age updgraded from" + this.age + " -> " + newAge);
        this.age = newAge;
    }


    public void updateCourse(String newCourse) {
        if (newCourse == null || newCourse.isEmpty()) {
            System.out.println("Course upgrade failed: Cannot be empty.");
            return;
        }
        System.out.println("Course upgraded from" + this.course + " -> " + newCourse);
        this.course = newCourse;
    }

//     boolean isAdult = age >= 18;
// public void checkAdult() {
//     if (isAdult) {
//         System.out.println("is an adult");
//     } else {
//         System.out.println("is not an");
//     }

// }
   

    




    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
       Studentmanagement[] students = {
    new Studentmanagement("Abdullahi Ibrahim",  1, 32, "Mathematics", "Intelligence"),
    new Studentmanagement("Abubakar Sadeeq", 2, 31, "English", "Success"),
    new Studentmanagement("Amar Mahmood", 3, 43, "Software Engineering", "Favour")};

    System.out.println("Enter your id number");
    // System.out.println(students[1]);
    int userId = scanner.nextInt();
    scanner.nextLine();
    Studentmanagement currentStudent = null;

    for (int i = 0; i < students.length; i++) {
        if (students[i].getId() == userId) {
            System.out.println("Enter your password before accessing to change the name: ");
            String accessPassword = scanner.nextLine();
             for (int p = 0; i < students.length; p++) {
            if (students[p].getPassword().equals(accessPassword)){
            currentStudent = students[i];
            System.out.println("Name: " + currentStudent.getName());
            System.out.println("Age: " + currentStudent.getAge());
            System.out.println("Course: " + currentStudent.getCourse());

            break;
            }else if (!students[p].getPassword().equals(accessPassword)) {
               System.out.println("Incorrect password!");
            }
            break;
        }
        }
    
    }
    if (currentStudent == null) {
        System.out.println("Student not found");    
        scanner.close();
        return;
    }

    int choice;

    do{
        System.out.println("--Update Menu--");
        System.out.println("1. update name");
        System.out.println("2. update age");
        System.out.println("3. update course");
        System.out.println("Choose option: ");

        choice = scanner.nextInt();

        scanner.nextLine();

        if (choice == 1) {
            
    
           
                 System.out.println("Type the new name: ");
                String newName = scanner.nextLine();
                currentStudent.updateName(newName);

            
            

        }else if (choice == 2) {
            System.out.println("Enter the new age: ");
            int newAge = scanner.nextInt();
            // Scanner.nextLine();
            currentStudent.updateAge(newAge);

        } else if (choice == 3) {
            System.out.println("Enter the new course: ");
            String newCourse = scanner.nextLine();
            currentStudent.updateCourse(newCourse);
        }


    } while (choice != 5);
    scanner.close();


}
}