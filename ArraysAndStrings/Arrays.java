// Simple 1-D Arrays using new keyword :---->

// public class Arrays {
//         public static void main(String[] args) {
//     int arr[] = {1,3,4};
//     System.out.println(arr[1]);
// }
// }

// input of arrays and printing it with loop :--->

import java.util.Scanner;
public class Arrays{
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter the number of elements");
            int n = sc.nextInt();
            int arr[] = new int[n];
            for(int i =0; i<n ; i++){
                System.out.println("Enter the "+ i + "th element");
                arr[i]= sc.nextInt();
            }
            // to display the elements one by one
            for(int i=0; i<n ;i++){
                System.out.print(arr[i]+ " ");
            }
        }
        
    }
}


