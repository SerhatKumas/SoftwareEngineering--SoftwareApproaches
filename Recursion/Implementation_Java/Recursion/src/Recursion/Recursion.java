package Recursion;

public class Recursion {

    //Factorial method with recursion
    public int factorial(int number){
        if(number > 0)
            return number * factorial(number-1);
        return 1;
    }

    //Print 1 to n without loop
    public void oneToNumber(int count, int number){
        if(count > number)
            return;
        System.out.print(count + " ");
        oneToNumber(count+1, number);
    }

    //Print n to 1 without loop
    public void numberToOne(int number){
        if(number > 0) {
            System.out.print(number + " ");
            numberToOne(number - 1);
        }
    }

    //Palindrome Check Using Recursion
    public boolean isPalindrome(String word){
        word = word.strip().toLowerCase();
        if (word.length() <= 1)
            return true;
        if (word.charAt(0) == word.charAt(word.length()-1))
            return isPalindrome(word.substring(1,Math.max(0, word.length()-1)));
        return false;
    }

    //The variety of samples can be increased
}
