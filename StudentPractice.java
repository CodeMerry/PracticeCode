public class StudentPractice {

    // 1. Variables and Data Types
    void helloWorld(){
        System.out.println("Hello, Java!");
    }
    // 2
    void showVariables() {
        int age = 18;
        double gpa = 3.5;
        boolean isPassed = true;
        char section = 'A';
        String name = "Alice";

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("GPA: " + gpa);
        System.out.println("Passed: " + isPassed);
        System.out.println("Section: " + section);
    }

    // 3. Conditional Statement (if-else)
    void checkGPA(double gpa) {
        if (gpa >= 3.0) {
            System.out.println("Good student!");
        } else {
            System.out.println("Needs improvement.");
        }
    }

    // 4. Switch Statement
    void printDay(int day) {
        switch(day) {
            case 1: System.out.println("Monday"); break;
            case 2: System.out.println("Tuesday"); break;
            case 3: System.out.println("Wednesday"); break;
            default: System.out.println("Other day");
        }
    }

    // 5. For Loop
    void countUsingFor() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("For loop count: " + i);
        }
    }

    // 6. While Loop
    void countUsingWhile() {
        int i = 1;
        while (i <= 5) {
            System.out.println("While loop count: " + i);
            i++;
        }
    }

    // 7. Array Example
    void printScores() {
        int[] scores = {85, 90, 75, 88};
        for (int i = 0; i < scores.length; i++) {
            System.out.println("Score " + i + ": " + scores[i]);
        }
    }

    // 8. Array of Objects
    class Student {
        String name;
        int grade;

        Student(String name, int grade) {
            this.name = name;
            this.grade = grade;
        }

        void displayInfo() {
            System.out.println(name + " - Grade: " + grade);
        }
    }

    void showStudentArray() {
        Student[] students = new Student[3];
        students[0] = new Student("Alice", 90);
        students[1] = new Student("Bob", 85);
        students[2] = new Student("Charlie", 88);

        for (Student s : students) {
            s.displayInfo();
        }
    }

    // 9. Simple Method Example
    int add(int a, int b) {
        return a + b;
    }

    // 10. Main Method
    public static void main(String[] args) {
        StudentPractice sp = new StudentPractice();

        System.out.println("\n--- Variables ---");
        sp.showVariables();

        System.out.println("\n--- If/Else GPA Check ---");
        sp.checkGPA(3.5);

        System.out.println("\n--- Switch Example ---");
        sp.printDay(2);

        System.out.println("\n--- For Loop ---");
        sp.countUsingFor();

        System.out.println("\n--- While Loop ---");
        sp.countUsingWhile();

        System.out.println("\n--- Array Example ---");
        sp.printScores();

        System.out.println("\n--- Array of Objects ---");
        sp.showStudentArray();

        System.out.println("\n--- Method: Add ---");
        int result = sp.add(10, 15);
        System.out.println("Sum: " + result);
    }
}
