package TernaryOperaters;

import java.util.Scanner;

public class TernaryOperaters {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The Numbers:");
        int n = sc.nextInt();
        // condition ? sach:jhoot
        System.out.println(n+" "+((n%2==0) ? "Even" :"Odd"));
    }
}
