package Chap3;

public class InfiniteLoop {
    public static void main(String[] args) {
        int x = 1;

        for ( ;; ) {
            System.out.println(" value of x " + x);
            x++;
            System.out.println(" \n ");
        }
    }
}
