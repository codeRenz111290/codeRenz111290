package Chap3;

public class switch_statement {
    public static void main(String[] args) {
        char grade = 'A' ;

        switch(grade){
            case 'A' :
                 System.out.println("Excellent");
                 break;

            case 'B' :
            case 'C' :
        System.out.println(" Well Done ");

        break;

        case 'D':
            System.out.println("You passed");

        case 'F':
            System.out.println("Better try again");

            break;

            default:
                System.out.println("Invalid Grade");
        
        }
    }
    
}
