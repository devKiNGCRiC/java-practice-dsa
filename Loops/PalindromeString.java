import java.util.Scanner;

public class PalindromeString {
    public static void main (String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter any word: ");
        String word = input.next();
        int head = 0;
        int tail = word.length() - 1;
        boolean isPalindrome = true;
        
        while (head < tail) {
                    if (word.charAt(head) != word.charAt(tail) ) {
                        isPalindrome = false;
                        break;
                    }
                    head++;
                    tail--;
        }
 
        if( isPalindrome ){
            System.out.print("It's a palindrome");
        } else {
            System.out.print("It's not a palindrome");
        }
        input.close();
    }
}