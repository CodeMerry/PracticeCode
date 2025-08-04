public class Practice {
    void HelloWorld() {
        System.out.println("Hello, Java!");
    }
    void showVariables() {
        int age = 18;
        double gpa = 1.5;
        boolean isPassed = true;
        char section = 'A';
        String name = "Alice";

        System.out.println("Name:" + name);
        System.out.println("Age:" + age);
        System.out.println("Section:" + section);
        System.out.println("GPA:" + gpa);
        System.out.println("Passed:" + isPassed);
    }
    void checkGPA(double gpa) {
        if (gpa >= 3.0) {
            System.out.println("Good Student");
        } else {
            System.out.println("Need Improvement");
        }
    }
    void printDay(int day) {
        switch(day) {
            case 1: System.out.println("Monday"); break;
            case 2: System.out.println("Tuesday"); break;
            case 3: System.out.println("Wednesday"); break;
            default: System.out.println("Other day");
        }
    }
    public static void main(String[] args) {
        Practice sp = new Practice();
        System.out.println("Lesson 1");
        sp.HelloWorld();

        System.out.println("Lesson 2");
        sp.showVariables();

        System.out.println("Lesson 3");
        sp.checkGPA(3.0);

        System.out.println("\n--- Switch Example ---");
        sp.printDay(2);
    }
}