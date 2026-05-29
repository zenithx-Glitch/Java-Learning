import java.util.Scanner;
public class ConditionalStatement {
    public static void main(String[] args) {
        int a,b,c;
        try(Scanner sc = new Scanner(System.in)){
            System.out.print("Enter the value of A : ");;
            a= sc.nextInt();
            System.out.print("Enter the value of B : ");
            b = sc.nextInt();
            System.out.print("Enter the value of C : ");;
            c = sc.nextInt();
        }
        if(a>b && a>c){
            System.out.println("A is the greatest number");;
        }else if(b>a && b>c){
            System.out.println("B is the greatest number");
        }else if(c>a && c>b){
            System.out.println("C is the greatest number");
        }else if(a==b && a==c){
            System.out.println("All the numbers are equal");
        }else if(a==b && a>c){
            System.out.println("A and B are the greatest numbers");
        }else if(a==c && a>b){
            System.out.println("A and C are the greatest numbers");
        }else if(b==c && b>a){
            System.out.println("B and C are the greatest numbers");
        }else{
            System.out.println("Invalid input");
        }
    }
}
