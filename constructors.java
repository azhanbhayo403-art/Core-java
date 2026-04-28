import java.util.*;

class Student {
    String name;
    int age;
    int id;
    String feedback;

    // Parameterized constructor
    Student(String name, int age, int id, String feedback) {
        this.name = name;
        this.age = age;
        this.id = id;
        this.feedback = feedback;
    }

    // Input method to update values
    public void input() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter name: ");
        this.name = sc.nextLine();

        System.out.print("Enter age: ");
        this.age = sc.nextInt();

        System.out.print("Enter id: ");
        this.id = sc.nextInt();
        sc.nextLine(); // Consume newline

        System.out.print("Enter feedback: ");
        this.feedback = sc.nextLine();
    }

    // Print method
    public void print() {
        System.out.println("Name: " + this.name);
        System.out.println("Age: " + this.age);
        System.out.println("ID: " + this.id);
        System.out.println("Feedback: " + this.feedback);
    }
}

public class constructors {
    public static void main(String[] args) {
        Student s1 = new Student("Azhan", 21, 1234, "there is no value");

        s1.print(); // prints initial values

        System.out.println("------ Update Values via Input ------");
        s1.input(); // user inputs new values
        System.out.println();
        s1.print(); // prints updated values
    }
}
