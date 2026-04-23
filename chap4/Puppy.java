package chap4;

public class Puppy {
    int puppyAge;


    public Puppy(String name){
        System.out.println("Name is Chosen is: " + name );

    }

    public void setAge(int age){
        puppyAge = age;
    }
    public int getAge(){
        System.out.println("Puppy's age is: " +puppyAge);
        return puppyAge;
    }
    public static void main(String[] args) {
        Puppy myPuppy = new Puppy("Pampoo");


        myPuppy.setAge(2);

        myPuppy.getAge();

        System.out.println("Variables valiue: " + myPuppy.puppyAge);
    }
}
