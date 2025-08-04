public class Newp {
    void HelloWorld(){
        System.out.println("Hello, Java!");
    }
    void showVariables(){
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
            System.out.println("Good student!");
        } else {
            System.out.println("Needs improvement.");
        }
    }
    public static void main(String[] args) {
        Practice sp = new Practice();
        System.out.println("Lesson 1");
        sp.HelloWorld();

        System.out.println("lesson 2");
        sp.showVariables();

        System.out.println("Lesson 3");
        sp.checkGPA(3.5);
    }
}