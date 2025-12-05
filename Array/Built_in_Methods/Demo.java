package Array.Built_in_Methods;

public class Demo {
    public static void main(String[] args) {
        int []arr={10,20,30,40,50,60};

        for (int i = 0; i < arr.length; i++) {
            if (arr[i]%2==0 ) {
                arr[i] *= 2;
            } else {
                arr[i] += 10;
                System.out.println(arr[i]);
            }
        }

    }
}
