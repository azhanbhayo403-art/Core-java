class car {
    String color;
    int model;
    int speed;

    public void move(){
        System.out.println("Car starts ....");
    }
    public void car_color(){
        System.out.println(this.color);
    }
}
public class classes_objects {
    public static void main(String[] args) {
        car car1 = new car();
        car1.color = "black";
        car1.model = 2025;
        car1.speed = 220;
        

        car car2 = new car();
        car2.color = "red";
        

        car1.car_color();
        car2.car_color();

    }
    
}
