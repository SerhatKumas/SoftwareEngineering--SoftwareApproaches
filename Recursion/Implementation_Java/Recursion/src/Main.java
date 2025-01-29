import Recursion.Recursion;

public class Main {
    public static void main(String[] args) {
        //Driver code
        Recursion rec = new Recursion();

        //Test cases
        System.out.println(rec.factorial(5));
        rec.oneToNumber(1, 20);
        System.out.println();
        rec.numberToOne(20);
        System.out.println();
        System.out.println("Is palindrome : " + rec.isPalindrome("A man a plan a canal panama"));
    }
}