class Students{
    String name;
    int age;

Students(String name , int age){
    this.name = name;
    this.age = age;
}

public void print(String name){
    System.out.println(this.name);
}
public void print(int age){
    System.out.println(this.age);
}
public void print(String name , int age){
    System.out.println(this.name + " " + this.age);
}
}

public class polymorphism {
    public static void main(String[] args) {
        Students s1 = new Students("Azhan", 21);
        s1.print("Azhan");



    }
}
