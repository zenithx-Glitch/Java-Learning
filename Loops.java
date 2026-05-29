import java.util.Scanner;
public class Loops {
    public static void main(String[] args) {
        int n;
        try (Scanner input = new Scanner(System.in)){
            System.out.println("Enter the value of n : ");
            n = input.nextInt();
        }
        System.out.println("Using for loop : ");
        for(int i=1; i<=10; i++){
            int table = n*i;
            System.out.println(n + " * " + i + " = " + table);
        }
        System.out.println("Using while loop : ");
        int i = 1;
        while(i<=10){
            int table = n*i;
            System.out.println(n + " * " + i + " = " + table);
            i++;
        }
        System.out.println("Using do-while loop : ");
        i=1;
        do{
            int table = n*i;
            System.out.println(n + " * " + i + " = " + table);
            i++;
        }while(i<=10);
    }
    
}
