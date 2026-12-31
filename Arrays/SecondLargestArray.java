import java.util.Scanner;

public class SecondLargestArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number of elements in array: ");
        int n = input.nextInt();

        if (n < 2){
            System.out.print("Array needs at least 2 elements. ");
        }
        int[] arr = new int[n];
        System.out.print("Enter the elements of the array: ");
        for(int i = 0; i < n; i++) {
            arr[i] = input.nextInt();
        }
        for (int i = 0; i<n-1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }        
            }
            
        }

        int secondLargest = -1;
        boolean found = false;
        for (int i = n-2; i >=0; i--) {
            if (arr[i] != arr[n-1]) {
                secondLargest = arr[i];
                found = true;
                break;
            }
        }
        if (found) {
            System.out.print("Second Largest Element is : " + secondLargest);
        } else {
            System.out.print("There is no Second Largest Element.");
        }
        
        input.close();
    }
}
