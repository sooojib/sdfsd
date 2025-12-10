package quicksort;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class quicksort {

    static void quicksort(int[] arr, int low, int high) {
        if (low >= high) return;

        int pivot = arr[low];
        int i = low;
        int j = high;

        // Hoare partition
        while (i <= j) {
            while (arr[i] <= pivot && i<=high-1) i++;
            while (arr[j] >= pivot && j>=low+1) j--;
            if (i <= j) {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        // now [low..j] and [i..high] are the two partitions
        if (low < j) quicksort(arr, low, j);
        if (i < high) quicksort(arr, i, high);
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
