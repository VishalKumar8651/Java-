import java.util.*;
public class CompleteArrays {
    public static void main(String[] args) {
        // Input Size of 1st Matrix
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number of rows");
        int x = sc.nextInt();
        System.out.println("ENter the number of Columns");
        int y = sc.nextInt();
        int [][] arr= new int[x][y];
        System.out.println("Enter the elements of 1st Loop");
        //Loop for 1st input
        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr.length; j++){
                arr [i][j] = sc.nextInt();
            }
        }
            //2nd matrix input
        int [][] arr2= new int[x][y];
        System.out.println("Enter the elements of 2nd Loop");
        //Loop for 2nd input
        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr.length; j++){
                arr2 [i][j] = sc.nextInt();
            }
        }
//SUM OF BOTH MATRIX
        int [][] sumArr = new int [x][y];
        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr.length; j++){
                sumArr[i][j] = arr[i][j]+arr2[i][j];
            }
        }
//DISPLAY THE SUM
        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr.length; j++){
                System.out.print(sumArr[i][j]+" ");
            }
            System.out.println();
    
        }
        sc.close();
    }
}
