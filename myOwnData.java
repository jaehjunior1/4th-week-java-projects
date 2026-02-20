import java.util.Scanner;

public class myOwnData {
    String name;
    String age;
    String schoolName;
    String programme;
    String faculty;
    String department;
    String level;
    String fieldOfStudy;

    public void myData(String name, String age, String schoolName, String programme, String faculty, String department, String level, String fieldOfStudy) {
        this.name = name;
        this.age = age;
        this.schoolName = schoolName;
        this.programme = programme;
        this.faculty = faculty;
        this.department = department;
        this.level = level;
        this.fieldOfStudy = fieldOfStudy;
    }

    public String getName() {
        return name;
    }
    public String getAge() {
        return age;
    }
    public String getSchoolName() {
        return schoolName;
    }
    public String getProgramme() {
        return programme;
    }
    public String getFaculty() {
        return faculty;
    }
    public String getDepartment() {
        return department;
    }
        public String getLevel() {
        return level;
    }
    public String getFieldOfStudy() {
        return fieldOfStudy;
    }
    
    
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Enter your name: ");
        String name = scanner.nextLine();
        

   
        System.out.println("Enter your Age: ");
        String age = scanner.nextLine();
        // scanner.nextLine();

        System.out.println("Enter your school name: ");
        String schoolName = scanner.nextLine();

        System.out.println("Enter your programme: ");
        String programme = scanner.nextLine();

        System.out.println("Enter your foculty: ");
        String foculty = scanner.nextLine();

        System.out.println("Enter your Department: ");
        String department = scanner.nextLine();

        System.out.println("Enter your level: ");
        String level = scanner.nextLine();
        // scanner.nextLine();

        System.out.println("Enter your Field of study: ");
        String fieldOfStudy = scanner.nextLine();
        
        String[] fieldNames = {"name", "age", "schoolName", "programme", "foculty", "department", "level", "fieldOfStudy"};

        String[] studentDetails = {name, age, schoolName, programme, foculty, department, level, fieldOfStudy};

        for (int i = 0; i < studentDetails.length; i++) {
            if (studentDetails[i] == null || studentDetails[i].trim().isEmpty()) {
                System.out.println("ALERT: " + "make sure you fill all the fields before submitting!");
                break;
            }else {
                System.out.println("thank you for submitting your data");
                break;
            }
        }
        
































































































































        // int choice;

    //     do{
    //         System.out.println("\n---Menu---");
    //         System.out.println("1. update data");
    //         System.out.println("2. Exit");
    //         System.out.println("3. choose your option: ");
    //         System.out.println("4. Printz")

    //         choice = scanner.nextInt();

    //         if (choice == 1) {
    //             System.out.println("updated");
    //         } else if (choice == 2) {
    //             System.out.println("Exit");
    //         }
    //     }
    //         while (choice != 4);
        

     
     }
}