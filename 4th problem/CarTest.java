import java.util.Scanner;  
  
abstract class Car {  
    abstract String getMileage();  
    abstract boolean isSedan();  
    abstract int getSeats();  
}  
  
class WagonR extends Car {  
    int mileage;  
    WagonR(int m) { mileage = m; }  
    String getMileage() { return mileage + " kmpl"; }  
    boolean isSedan() { return false; }  
    int getSeats() { return 4; }  
}  
  
class HondaCity extends Car {  
    int mileage;  
    HondaCity(int m) { mileage = m; }  
    String getMileage() { return mileage + " kmpl"; }  
    boolean isSedan() { return true; }  
    int getSeats() { return 4; }  
}  
  
class InnovaCrysta extends Car {  
    int mileage;  
    InnovaCrysta(int m) { mileage = m; }  
    String getMileage() { return mileage + " kmpl"; }  
    boolean isSedan() { return false; }  
    int getSeats() { return 6; }  
}  
  
public class CarTest {  
    public static void main(String[] args) {  
        Scanner sc = new Scanner(System.in);  
  
        System.out.print("Car type (0-WagonR,1-HondaCity,2-Innova): ");  
        int type = sc.nextInt();  
        System.out.print("Mileage: ");  
        int mileage = sc.nextInt();  
  
        Car car = (type == 0) ? new WagonR(mileage) :  
                  (type == 1) ? new HondaCity(mileage) :  
                                new InnovaCrysta(mileage);  
  
        System.out.println("Is Sedan? " + car.isSedan());  
        System.out.println("Seats: " + car.getSeats());  
        System.out.println("Mileage: " + car.getMileage());  

        sc.close(); // <-- Close the Scanner
    }  
}