import java.util.Scanner;
public class TakingInput {
    public static void main(String[] args) {
        int a, b, sum;;
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter the value of A : ");
            a = sc.nextInt();
            System.out.print("Enter the value of B : ");
            b = sc.nextInt();
        }
        sum = a + b;
        int sub = a-b;
        System.out.println("The sum of "+a+" + "+b+" = "+sum+" \nand\nThe sub of "+a+" - "+b+" = "+sub);
    }
}
