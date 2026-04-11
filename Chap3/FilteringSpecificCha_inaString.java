package Chap3;

public class FilteringSpecificCha_inaString {
    public static void main(String[] args) {
        String str = "Human being";
        for (char ch : str.toCharArray()){
            if ("aeiou".indexOf(ch) != - 1){
                continue;
            }
            System.out.println(ch);
        }
    }
}
