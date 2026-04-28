public class classes_objects2 {
    public static class Student {
        String name;
        int age;
        double percentage;
    }

    public static void print(Student x){
        System.out.println(x.name);
        System.out.println(x.age);
        System.out.println(x.percentage);
    }

    public static void main(String[] args) {
        //Daba banana Declaration
        Student s1 = new Student();
        s1.name = "Azhan";
        s1.age = 21;
        s1.percentage = 88.22;

        System.out.println(s1.name);
          System.out.println(s1.age);
            System.out.println(s1.percentage);

        Student s2 = new Student();
        s2.name = "Hasnain";
        s2.age = 21;

        System.out.println(s2.name);
        System.out.println(s2.age);
        System.out.println(s2.percentage);

        print(s1);
    }
    
}
