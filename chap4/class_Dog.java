package chap4;

public class class_Dog {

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
public void  printDetails(){
    System.out.println(" Dog details ");
    System.out.println(this.Breed);
    System.out.println(this.age);
    System.out.println(this.color);
}

}
