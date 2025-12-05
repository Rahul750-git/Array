package Array.Built_in_Methods;

import java.util.Arrays;

public class sortArray {
    public static void main(String[] args) {
        int []arr={9,8,7,6,5,4,3,2,1,0};
        //sort - ascending order
        print(arr);
        Arrays.sort(arr);
        print(arr);
    }
    public static void print(int[] arr) {
        for (int j : arr) {
            System.out.print(j + " ");
        }
        System.out.println();
    }
}
