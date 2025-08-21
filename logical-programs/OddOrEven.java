import java.util.Scanner;

class OddOrEven {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number : ");
        int num = sc.nextInt();
        if(num % 2 == 0) //Brute Forcew Approach
            System.out.print("Even Number");
        else
            System.out.print("Odd Number");
    }
}