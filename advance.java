import java.util.*;
public class advance {
   public static void hollow_rectangle(int row,int colam){
    //outer loop
    for(int i=1; i<=row; i++){
        //inner loop
        for(int j=1; j<=colam; j++){
        if(i==1||i==row||j==1||j==colam){
            //star
            System.out.print("*"+" ");
        }else{
            System.out.print("  ");
        }
        }   
        System.out.println();
        }
    }
    //INVERTED & ROTATED HALF - PYRAMID:
    public static void rotated_half_pyramid(int n){
      //outer loop
        for(int i=1; i<=n; i++){
           //inner loop
            for(int j=1; j<=n-i; j++){
                System.out.print(" ");
             }
              for(int j=1; j<=i; j++){
                    System.out.print("*");
                }              
            System.out.println();
        }
    }  
    //INVERTED HALF-PYRAMID WITH NUMBER:
    public static void half_pyramid_number(int n){
        for(int i=1; i<=n; i++){
            for(int j=1; j<=n-i+1; j++){
                System.out.print(j+" ");
            }
          System.out.println(); 
        }
    }
    public static void rhombus(int n){
        for(int i=1; i<=n; i++){
            for(int j=1; j<=n-i; j++){
                System.out.print(" ");
            }
            for(int j=1; j<=5; j++){
                System.out.print("*"+" ");
            }
            System.out.println();
        }
    }
     //HOLLOW Rectangle
     public static void hollo(int row,int colam){
        for(int i=1; i<=row; i++){
            for(int j=1; j<=colam; j++){
                if(i==1 || i==row ||j==1 ||j==colam){
                    System.out.print("*"+" ");
                }else{
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
     }
    //SOLID RHOMBUS
    public static void solid_rhombus(int n){
        //outer loop
        for(int i=1; i<=n; i++){
           //inner loop -> space
            for(int j=1; j<=(n-i); j++){
                System.out.print(" ");
            }
            //star
            for(int j=1; j<=n; j++){
                System.out.print("*");
            }
        System.out.println();
        }
    }
    public static void hollow_rhombus(int n){
        //outer loop
        for(int i=1; i<=n; i++){
            //inner loop->space
            for(int j=1; j<=(n-i); j++){
                System.out.print(" ");
            }
             for(int j=1; j<=n; j++){
                if(i==1||i==n||j==1||j==n){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
             }
             System.out.println();
        }
    }
    public static void hollowrectangle(int row,int col){
        //outer loop ->row
        for(int i=1; i<=row; i++){
            //inner loop ->colam
            for(int j=1; j<=col; j++){
                if(i==1||i==row||j==1||j==col){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
    public static void rotated_halfpyramid(int n){
        //outer loop
        for(int i=1; i<=n; i++){
            //inner loop-> star
            for(int j=1; j<=n-i; j++){
                System.out.print(" ");

            }
            //star
            for(int j=1; j<=i; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void half_pyramidwithnumber(int n){
        for(int i=1; i<=n; i++){
            for(int j=1; j<=n-i+1; j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }
    public static void floyds_triangle(int n){
        int counter=1;
        for(int i=1; i<=n; i++){
            for(int j=1; j<=i; j++){
                System.out.print(counter+" ");
                counter++;
            }
            System.out.println();
        }
    }
    public static void zero_one_triangle(int n){
        for(int i=1; i<=n; i++){
            for(int j=1; j<=i; j++){
                if((i+j)%2==0){
                    System.out.print("1");
                }else{
                    System.out.print("0");
                }
            }
            System.out.println();
        }
    }
    public static void solidrhombus(int n){
        for(int i=1; i<=n; i++){
            for(int j=1; j<=n-i; j++){
                System.out.print(" ");
            }
            for(int j=1; j<=n; j++){
                System.out.print("*");
            }
            System.out.println();
        }

    }
    public static void hollowrhombus(int n){
        for(int i=1; i<=n; i++){
            for(int j=1; j<=n-i; j++){
                System.out.print(" ");
            }
            for(int j=1; j<=n; j++){
                if(i==1||i==n||j==1||j==n){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
    public static void main(String args[]){
        solid_rhombus(8);
        //   hollow_rectangle(4,5);
    // rotated_half_pyramid(4);
     //half_pyramid_number(5);
     //hollo(4,5);
    //solid_rhombus(5);
    //hollow_rhombus(5);
   // hollowrectangle(7,9);
   // rotated_half_pyramid(4);
  // floyds_triangle(5);
  //zero_one_triangle(5);
 //hollowrhombus(5);
 // solidrhombus(5); 
  //half_pyramidwithnumber(5);
}
   }  

