import java.util.*;

class Input {
    public static void main(String args[]){
        int num;

        Scanner s = new Scanner(System.in); // creating an Scanner object

        System.out.print("\nEnter any Integer Number : ");
        num = s.nextInt();
        System.out.print("\nThe Entered Integer Value is : " + num + "\n\n");

        s.close();
    }
}
