public class Student {
    String name;
    int score;
    public void checkGrade() {
        if (score >= 70) {
            System.out.println("A");
        }else if (score >= 60) {
            System.out.println("B");
        }else if (score >= 50) {
            System.out.println("C");
        }else if (score >= 45) {
            System.out.println("D");
        }else if (score >= 40) {
            System.out.println("E");
        }else if (score <= 39) {
            System.out.println("F9");
        }
    }
    // constructor
    public Student(String name, int score) {
        this.name = name;
        this.score = score;
    }

    public static void main(String[] args) {
        Student[] students = new Student[3];

        //Student 1
        students[0] = new Student("Hussain Jaeh", 44);
        // students[0].name = "Hussain Jaeh";
        // students[0].score = 44;

        //Student 2
        students[1] = new Student("Hassan Jaeh", 39);
        // students[1].name = "Hassan Jaeh";
        // students[1].score = 39;

        //Student 3
        students[2] = new Student("Ahmad Salim", 68);
        // students[2].name = "Ahmad Salim";
        // students[2].score = 67;

        for (int i =0; i < students.length; i++) {
        System.out.println("Student Name: " + students[i].name);
        System.out.println();
        students[i].checkGrade();
        }

    }
}