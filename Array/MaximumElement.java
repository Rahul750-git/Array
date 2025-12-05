package Array;

public class MaximumElement {
    public static void main(String[] args) {
        int[] arr={2,3,4,5,6,56,89,90,35,67,54,34,67,};
        int max=arr[0];
        for (int i = 0; i < arr.length-1; i++) {
            if (arr[i]>max) max=arr[i];
        }
        System.out.println(max);
    }
}
