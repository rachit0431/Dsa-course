package ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class SwapArray {
    static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int [] arr = {1,2,3,4,5};

        swap(arr,1,4);

        for (int a : arr){
            System.out.println(a);
        }

    }

    public static void swap (int[] arr, int i ,int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;

    }
}
