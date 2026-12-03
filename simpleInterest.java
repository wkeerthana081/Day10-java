import java.util.Scanner;

public class simpleInterest{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter principal amount:");
        int p = sc.nextInt();
        System.out.println("Enter time:");
        int t = sc.nextInt();
        System.out.println("Enter rate:");
        int r = sc.nextInt();
        int Si = p * t * r;
        int tp = Si * p;
        System.out.println("Simple interest:" + Si);
        System.out.println("Total repayable amt:" + tp);
        sc.close();
    }
}