import java.util. Scanner;
 class indexSmallerThan35 {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.println("Enter the number of marks");
int n= sc.nextInt();
System.out.println("Enter the marks");
int[] arr = new int[n];
for (int i=0; i<n ;i++){
arr[i] = sc.nextInt();
}
for (int i =0; i<n; i++){
if(arr[i]<35)
System.out.println(i+" is the index which is smaller than 35");
}
sc.close();
}
 }