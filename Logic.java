import java.util.*;
public class Logic{
    public static void pattern1(int n){
        int i, j;
        for(i=1; i<=n; i++){
            for(j = 1; j<=i; j++){
                System.out.print("*"+" ");
            }
            System.out.println();
        }
    }
    public static void pattern2(int n){
        int i, j;
        for(i=1; i<=n; i++){
            for(j = 1; j<=n-i+1; j++){
                System.out.print(j+" ");
            }
            System.out.println();
        }
    }
    public static void pattern3(int n){
        int i, j;
        for(i=1; i<=n; i++){
            for(j = 1; j<=i; j++){
                System.out.print(j+" ");
            }
            System.out.println();
        }
    }
    public static void pattern4(int n){
        int i, j;
        char ch = 'A';
        for(i=1; i<=n; i++){
            for(j = 1; j<=i; j++){
                System.out.print(ch+" ");
                ch++;
            }
            System.out.println();
        }
    }
    public static void pattern5(int n, int m){
        int i, j;
        for(i=1; i<=n; i++){
            for(j=1; j<=m; j++){
                if(i==1||i==n||j==1||j==m){
                    System.out.print("*"+" ");
                }else{
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
    public static void pattern6(int n){
        int i, j;
        int num =1;
        for(i=1; i<=n; i++){
            for(j = 1; j<=n-i; j++){
                System.out.print(" ");
            }
            for(int k = 1; k<=i; k++){
                System.out.print(num+" ");
            }
            num++;
            System.out.println();
        }
    }
  /*      1 
          0 1
          1 0 1
          0 1 0 1
          1 0 1 0 1*/  
    public static void pattern7(int n){
        int i, j;
        for(i=1; i<=n; i++){
            for(j = 1; j<=i; j++){
                if((i+j)%2==0){
                    System.out.print("1"+" ");
                }else{
                     System.out.print("0"+" ");
                }
               
            }
            System.out.println();
        }
    }
    /*        1
     *      2 1 2
     *    3 2 1 2 3
     *  4 3 2 1 2 3 4
    * 5 4 3 2 1 2 3 4 5
     */
    public static void pattern8(int n){
        int i, j;
        for(i=1; i<=n; i++){
            for(j = 1; j<=n-i; j++){
                System.out.print("  ");
            }
            for(int k = i; k>=1; k--){
                System.out.print(k+" ");
                 
            }
            for(int k = 2; k<=i; k++){
                System.out.print(k+" ");
                
            }
            System.out.println();
        }
    }
    /*       * * * * * 
              * * * * *
               * * * * *
                * * * * *
                 * * * * * 
    */
    public static void pattern9(int n){
        for(int i = 1; i<=n; i++){
            for(int j=i-1; j>=1; j--){
                System.out.print(" ");
            }
            for(int k = 1; k<= n; k++){
                System.out.print("*"+" ");
            }
            System.out.println();
        }
    }
    public static void pattern10(int n){
        for(int i=1; i<=n; i++){
            for(int j = 1; j<=n-i; j++){
                System.out.print(" ");
                 }
            for(int k = 1; k<=i; k++){
            System.out.print("*"+" ");
              }
              System.out.println();
            }
              for(int i = 1; i<=n; i++){
              for(int j = 1; j<=i; j++){
                System.out.print(" ");
                 }
            for(int k = n-i; k>=1; k--){
            System.out.print("*"+" ");
              }
              System.out.println();
              
    }
}
public static void pattern11(int n){
    for(int i=1; i<=n; i++){
        for(int j=1; j<=i; j++){
            if((i+j)%2==0){
                System.out.print("*");
            }else{
                System.out.print(" ");
            }
        }
        System.out.println();
    }
    for(int i=n; i>=2; i--){
        for(int j=i; j>=1; j--){
            if((i+j)%2==0){
                System.out.print("*");
            }else{
                System.out.print(" ");
            }
        }
        System.out.println();
    }
}
    public static void main(String arg[]){
       // pattern1(5);
        //pattern2(5);
       // pattern3(5);
        //pattern4(5);
        //pattern5(6,5);
        //pattern6(5);
        //pattern7(5);
        //pattern8(5);
        // pattern9(5);
        // pattern10(5);
        pattern11(4);
    }
}