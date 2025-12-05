package TernaryOperaters;

import java.util.Scanner;

public class TernaryInVarible {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The Numbers:");
        int n = sc.nextInt();

        int ram =(n>=0)? 100:0 ;
        System.out.println(ram);

    }
}
