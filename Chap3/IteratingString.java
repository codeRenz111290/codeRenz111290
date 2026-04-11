package Chap3;


    import java.util.Arrays;
import java.util.List;

public class IteratingString {

    public static void main(String[] args) {
        List<String> names = Arrays.asList("James", "Jerry", "Tom", "Lucy");

        for( String name : names){
            System.out.print(name);
            System.out.print(",");
        }


    }
    
}


