// Polymorphism
package chap4;


public class studentclass_oop {
    String name;
    int rollNo;
    String section;

    studentclass_oop(String name, int rollNo, String section){
        this.name= name;
        this.rollNo=rollNo;
        this.section= section;
    }
    public void printDetails(){
        System.out.print("Student Details");
        System.out.println(this.name +","+this.rollNo+ ","+section);
    }
    public static void main(String[] args) {
        studentclass_oop studentclass_oop1 = new studentclass_oop("Lawrence ", 1, "IX Red");
        studentclass_oop studentclass_oop2 = new studentclass_oop("Mark ", 2, "IX Blue");
        studentclass_oop studentclass_oop3 = new studentclass_oop("Saldy Co ", 3, "IX Red");
    
        studentclass_oop1.printDetails();
        studentclass_oop2.printDetails();
        studentclass_oop3.printDetails();

    }
}
