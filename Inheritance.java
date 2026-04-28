import registration.num_plate;

class car{
    public void car_color(){
        System.out.println("The color of the car is black....");
    } 
}
class registration extends car{
    public void car_type(){
        System.out.println("this car is suv...");
    }}

class num_plate extends car{
    public void car_plate(){
        System.out.println("the number plate num is 1234 ");
    }
}



public class Inheritance {
public static void main(String[] args) {
registration c1 = new registration();
c1.car_color();
num_plate car = new num_plate();
car.car_plate();
car.car_color();
}

    
}
