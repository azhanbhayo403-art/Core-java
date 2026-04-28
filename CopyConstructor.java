class Student {
    String name;
    int age;

    // Parameterized constructor
    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Copy constructor
    Student(Student s1) {
        this.name = s1.name;
        this.age = s1.age;
    }

    void print() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}

public class CopyConstructor {
    public static void main(String[] args) {
        Student s1 = new Student("Azhan", 21); // original object
        Student s2 = new Student(s1);          // copy constructor used

        s1.print();  // Output: Name: Azhan, Age: 21
        s2.print();  // Output: Name: Azhan, Age: 21
    }
}
