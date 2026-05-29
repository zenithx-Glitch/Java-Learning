import java.util.Scanner;
public class DataType {
    public static void main(String[] args) {
        int a;
        float b;
        double c;
        char[] d = new char[10];
        boolean e;
        String f;

        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter the value of A(Integer Type) : ");
            a = sc.nextInt();
            System.out.print("Enter the value of B(Float Type) : ");
            b = sc.nextFloat();
            System.out.print("Enter the value of C(Double Type) : ");
            c = sc.nextDouble();
            System.out.print("Enter the value of D(Character Type) : ");
            d = sc.next().toCharArray();
            System.out.print("Enter the value of E(Boolean Type) : ");
            e = sc.nextBoolean();
            System.out.print("Enter the value of F(String Type) : ");
            f = sc.next();
        }
        System.out.println("The value of A is : "+a);
        System.out.println("The value of B is : "+b);   
        System.out.println("The value of C is : "+c);
        System.out.println("The value of D is : "+new String(d));
        System.out.println("The value of E is : "+e);
        System.out.println("The value of F is : "+f);
    }
}
