import java.util.Scanner;

public class PalindromeNumber {
    public static void main (String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Any Number: ");
        int num = input.nextInt();
        int original = num;
        int reversed = 0;
        
        if (num/10 == 0){
            System.out.print("It's a Palindrome!");
        } else {   
            for (; num != 0; ) {
                int digit = num % 10;
                reversed = reversed * 10 + digit;
                num /= 10;
            }
            if (original == reversed){
                System.out.print("It's a Palindrome!");
            } else {
                System.out.print("It's not a Palindrome!");
            }
        }
        
        input.close();
    }
}