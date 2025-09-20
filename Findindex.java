import java.util.*;

public class FindIndex {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
System.out.print("Himanshu Saini 24csu350");
        System.out.print("Enter size: ");
        int n = sc.nextInt();
        int arr[] = new int[n];

        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();

        System.out.print("Enter number to search: ");
        int key = sc.nextInt();

        System.out.print("Array: ");
        for (int i = 0; i < n; i++) System.out.print(arr[i] + " ");
        System.out.println();

        int index = -1;
        for (int i = 0; i < n; i++) {
            if (arr[i] == key) { index = i; break; }
        }

        System.out.println("Index = " + index);
    }
}
