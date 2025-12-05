package TablePrinting;

public class PrimeNumber {
    public static void main(String[] args) {
        int n,i,c=0;
        n=2;
        while(n<=50){
            i=2;
            while (i<=n/2){
                if (n%i==0){
                    break;
                }
                i=i+1;

            }
            if (i>n/2) {
                System.out.print(n + " ");
            }   c=c+1;

            n=n+1;
        }
        System.out.println("Total Prime Number:"+c);
    }
}

