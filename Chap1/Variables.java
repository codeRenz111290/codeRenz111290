
public class Variables{

   public String name;

   private double salary;

   public Variables (String empName){
      name = empName;
   }

public void setSalary(double empSal){
   salary = empSal;
}
public void printEmp(){
   System.out.println("Name : " + name);
   System.out.println("Salary :" + salary);
}
public static void main(String[] args) {
   Variables empOne = new Variables("Mark");
   empOne.setSalary(1000);
   empOne.printEmp();
}
}