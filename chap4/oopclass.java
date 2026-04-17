package chap4;

public class oopclass {
   
    private String name;
    private int rollNo;
    private String section;

    public oopclass(String name, int rollNo, String section) {
        this.name = name;
        this.rollNo = rollNo;
        this.section = section;
    }

   
    public void printDetails() {
        System.out.println("OOPclass details: ");
        System.out.println(this.name + ", " + this.rollNo + ", " + this.section);
    }

  
    public static void main(String[] args) {
     
        oopclass student = new oopclass("John", 101, "A");
        student.printDetails();
    }
}