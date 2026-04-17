package chap4;

abstract class abstraction {
    public void startEngine(){
        System.out.println("Engine Started");
    }
}

public class  Car  extends abstraction{
    private String color;

    public Car(String color){
        this.color= color;
    }
    public void printDetails(){
        System.out.println("Car color:" + this.color);
    }
    public static void main(String[] args) {
        Car car = new Car("White");

        car.printDetails();
        car.startEngine();
    }
}
