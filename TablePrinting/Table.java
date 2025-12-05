package TablePrinting;

public class Table {
    public static void main(String[] args) {
        int n ,m;
        n=1;

        while (n<=5){
            m=1;
            while (m<=10){
                System.out.println(n+"*"+m+"="+(n*m) );
                m++;
            }
            System.out.println(" ");
           n= n+1;

        }

    }
}
