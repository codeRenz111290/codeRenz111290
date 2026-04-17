package chap4;

public class encapsulation {
    private String name;
    private int rollNo;
    private String section;

    encapsulation(String name, int rollNo, String section){
        this.name = name;
        this.rollNo = rollNo;
        this.section = section;
    }
        
public void printDetails(){
    System.out.println("student details");
    System.out.println(this.name +","+this.rollNo +"," +section);


}
public static void main(String[] args) {
     encapsulation encapsulation1 = new encapsulation("Lawrence", 12, "IX Blue");
    encapsulation encapsulation2 = new encapsulation("Jayson", 23, "IX Red");
    encapsulation encapsulation3 = new encapsulation("Rex", 20, "IX Violet"); 



    encapsulation1.printDetails();
    encapsulation2.printDetails();
    encapsulation3.printDetails();
}  

}

