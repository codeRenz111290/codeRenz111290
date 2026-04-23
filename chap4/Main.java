// java object


package chap4;

class class_Dog {

String Breed;
int age;
String color;

public void setBreed(String Breed){
    this.Breed = Breed;

}
public void setAge(int age){
    this.age = age;
}

public void setColor(String color){
    this.color = color;
}

public void  printDetails() {
    
    System.out.println(" class_Dog details ");
    System.out.println(this.Breed);
    System.out.println(this.age);
    System.out.println(this.color);

    
}
}

public class Main{
    public static void main(String[] args) {
        class_Dog obj = new class_Dog();

        obj.setBreed("Golden Dog");
        obj.setAge(10);
        obj.setColor("Golden");



        obj.printDetails();


    }
}

