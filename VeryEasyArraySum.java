import java.util.*;

public class VeryEasyArraySum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
System.out.print("Himanshu Saini 24csu350");
        int arr[] = new int[5];
        int sumAll = 0, sumAlt = 0;

        System.out.println("Enter 5 numbers:");
        for (int i = 0; i < 5; i++) {
            arr[i] = sc.nextInt();
            sumAll += arr[i];
            if (i % 2 == 0) sumAlt += arr[i];
        }

        System.out.println("Sum of all = " + sumAll);
        System.out.println("Sum of alternate = " + sumAlt);
    }
}
