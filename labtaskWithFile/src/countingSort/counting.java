package countingSort;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class counting {
    static void countingSort(int[] arr){
        int max=arr[0];
        for(int i=1;i<arr.length;i++){
            if(arr[i]>max){
                max=arr[i];
            }
        }
        int[] count=new int[max+1];
        for(int i=0;i<arr.length;i++){
            count[arr[i]]++;
        }
        int k=0;
        for(int i=0;i<count.length;i++){
            while(count[i]!=0){
                arr[k]=i;
                k++;
                count[i]--;
            }
        }
    }
    public static void main(String[] args)  {
        File file = new File("count.txt");
        try (Scanner sc = new Scanner(file)) {
            int n = sc.nextInt();
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }
            countingSort(arr);
            for (int i = 0; i < n; i++) {
                System.out.print(arr[i] + " ");
                if(i%10==0 && i>=10){
                    System.out.println();
                }
            }
        }
        catch (IOException e) {
            e.printStackTrace();
        }

    }
}
