import java.util.Scanner;

class FindingNumber {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of numbers");
        int n = sc.nextInt();
        System.out.println("Enter the numbers");
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter the number you want to find");
        int num = sc.nextInt();
        for (int i = 0; i < n; i++) {
            if (arr[i] == num) {
                System.out.println("The index of number which you are finding is " + i);
            }
        }
    }
}
