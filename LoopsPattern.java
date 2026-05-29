import java.util.Scanner;
public class LoopsPattern {
    public static void main(String[] args) {
        int n ;
        int m ;
        try(Scanner input = new Scanner(System.in)){
            System.out.print("Enter numbers of rows : ");
            n = input.nextInt();
            System.out.print("Enter numbers of columns : ");
            m = input.nextInt();
        }

        //Pattern 1
        for(int i = 1; i<=n; i++){
            for(int j = 1; j<=m; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
        System.out.println();

        //Pattern 2
        for(int i=1;i<=n;i++){
            for(int j = 1; j<=m; j++){
                if(i==1 || j==1 || i==n || j==m){
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }System.out.println();
        }
        System.out.println();

        //Pattern 3
        for(int i=1; i<=n; i++){
            for(int j=1; j<=m; j++){
                if(i==j || i+j==m+1){
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }System.out.println();
        }
        System.out.println();

        //Pattern 4
        for(int i=1; i<=n; i++){
            for(int j=1; j<=m; j++){
                if(i==1 || j==1 || i==n || j==m || i==j || i+j==m+1){
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }System.out.println();
        }System.out.println();

        //Pattern 5
        for(int i=1; i<=n; i++){
            for(int j=1; j<=i; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
        System.out.println();

        //Pattern 6
        for(int i=1; i<=n; i++){
            for(int j=1; j<=i; j++){
                if(j==1 || j==i || i==n){
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }System.out.println();

        //Pattern 7
        for(int i=n; i>=1; i--){
            for(int j = 1; j<=i; j++){
                System.out.print("* ");
            }
            System.out.println();
        }System.out.println();

         //Pattern 8
        for(int i=n; i>=1; i--){
            for(int j=1; j<=i; j++){
                if(j==1 || j==i || i==n){
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }System.out.println();

       //Pattern 9
        for(int i=1; i<=n; i++){
            for(int j = 1; j<=n-i; j++){
              System.out.print("  ");
            }
            for(int j=1; j<=i; j++){
                System.out.print("* ");
            }
            System.out.println();
        }System.out.println();

        //Pattern 10
        for(int i = n; i>=1; i--){
            for(int j =1 ; j<=n-i;j++){
                System.out.print("  ");
            }
            for(int j=1; j<=i; j++){
                System.out.print("* ");
            }
            System.out.println();
        }System.out.println();

        //Pattern 11
        for(int i=1; i<=n; i++){
            for(int j=1; j<=n-i; j++){
                System.out.print("  ");
            }
            for(int j=1; j<=2*i-1; j++){
                System.out.print("* ");
            }
            System.out.println();
        }System.out.println();

        //Pattern 12
        for(int i=n; i>=1; i--){
            for(int j =1; j<=n-i; j++){
                System.out.print("  ");
            }
            for(int j=1; j<=2*i-1; j++){
                System.out.print("* ");
            }System.out.println();
        }
    }
}
