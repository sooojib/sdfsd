package quicksort;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class quicksort {

    static int partition(int[] arr, int low, int high) {
        int pivot=arr[high];
        int i = (low - 1);
        for (int j = low; j <= high - 1; j++) {
            if (arr[j] <= pivot) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        return (i + 1);
    }
    static void quicksort(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quicksort(arr, low, pi - 1);
            quicksort(arr, pi + 1, high);
        }
    }

    public static void main(String[] args) {
        File file = new File("quick.txt");
        try (Scanner sc = new Scanner(file)) {
            int n = sc.nextInt();
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }
            quicksort(arr, 0, n - 1);

            for (int i = 0; i < n; i++) {
                System.out.print(arr[i] + " ");
                if ((i + 1) % 10 == 0) System.out.println();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
