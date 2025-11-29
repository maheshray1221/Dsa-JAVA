            // PATTERNS
// import java.util.*;
//  public class patterns {
//     public static void main (String args[]){
//      // NESTED LOOP
//      for(int line=1; line<=4; line++){
//         for(int star=1; star<=line; star++){
//             System.out.print("*");
//         }
//            System.out.println();
//         }
//     }
// }
//   import java.util.*;
//  public class patterns {
//     public static void main (String args[]){
//         int n=4;
//         for(int line =1; line<=n; line++){
//             for(int star=1; star<=(n-line+1); star++){
//                 System.out.print("*");
//             }
//             System.out.println();
//         }
//     }
// }
//    import java.util.*;
//  public class patterns {
//     public static void main (String args[]){
//     int n=4;
//     for(int i=1; i<=n; i++){
//         for(int j=1; j<=i; j++){
//             System.out.print(j);
//         }
//         System.out.println();
//     }
// }
//  }
//  import java.util.*;
//  public class patterns {
//     public static void main (String args[]){
//          char ch= 'A';
//          int n = 4;
//      for(int i=1; i<=n; i++){
//         for(int j=1; j<=i; j++){
//            System.out.print(ch);
//             ch++;
//        }
//         System.out.println();
//     }
// }
// public class p{
// public static void hollow_rectangle(int row,int colam){
//   //outer loop
//   for(int i=1; i<=row; i++){
//       //inner loop
//       for(int j=1; j<=colam; j++){
//       if(i==1||i==row||j==1||j==colam){
//           //star
//           System.out.print("*"+" ");
//       }else{
//           System.out.print("  ");
//       }
//       }   
//       System.out.println();
//       }
//   }
//  }

// import java.util.Scanner;

// public class p {
//     public static void hollo_rectangle(int row, int col){
//       // outer loop
//        for(int i = 1; i<=row; i++){
//           // inner loop
//           for(int j = 1; j<=col; j++){
//             if(i==1||i==row||j==1||j==col){
//                 System.out.print("*"+" ");
//             }else{
//               System.out.print("  ");
//             }

//           }
         
//        System.out.println(); 
//       }
//     } 
//     public static void pramid(int n){
//       // outer loop
//       for(int i=1; i<=n; i++){
//         //space
//         for(int j = 1; j<=n-i; j++){
//           System.out.print(" ");
//         }
//           //star
//            for(int s = 1; s<=i; s++){
//             System.out.print("*");
//            }
//            System.out.println();
//         }
        
//       }
      
//     public static void number(int n){
//           //outer loop
//      for(int i=1; i<=n; i++){
//       //inner loop
//       for(int j=1; j<=n-i+1; j++){
//         System.out.print(j+" ");
       
//       }
//       System.out.println();
//      }
//     }
//    public static void floyd(int n){
//      int num =2; //outer loop
//  for(int i=1; i<=n; i++){
//   //inner loop
//   for(int j=1; j<=i; j++){
     
//       System.out.print(num+" ");
//    num+=2;
//   }
//   System.out.println();
//  }
// }
// public static void zero_one_triangle(int n){
//   //outer loop
//   for(int i=1; i<=n; i++){
//     for(int j=1; j<=i; j++){
//       if((i+j)%2==0){
//         System.out.print("1"+" ");
//       }else{
//         System.out.print("0"+" ");
//       }
//       }
//       System.out.println();
//     }
//   }
// public static void butterfly(int n){
//   //1st half
//   //outer loop
//   for(int i=1; i<=n; i++){
//     //star
//     for(int j=1; j<=i; j++){
//       System.out.print("*");
//     }
//     //SPACE
//     for(int s=1; s<=2*(n-i); s++){
//       System.out.print(" ");
//     }
//     //STAR
//     for(int j=1; j<=i; j++){
//       System.out.print("*");
//     }
//     System.out.println();
//   }
//    // 2nd half
//    for(int i=n; i>=1; i--){
//     //star
//     for(int j=1; j<=i; j++){
//       System.out.print("*");
//     }
  
//     //SPACE
//     for(int s=1; s<=2*(n-i); s++){
//       System.out.print(" ");
//     }
//     //STAR
//     for(int j=1; j<=i; j++){
//       System.out.print("*");
//     }
//     System.out.println();
//   }
   
// }
// public static void rhombus(int n){
//   //outer loop
//    for(int i=1; i<=n; i++){
//   //space - n-i
//   for(int j=1; j<=n-i; j++){
//     System.out.print(" ");
//   }
//   for(int j = 1; j<=n; j++){
//     System.out.print("*");
//   }

//   System.out.println();
// }
// }
// public static void hollow_rhombus(int n){
//   //outer loop
//   for(int i=1; i<=n; i++){
//     //space
//     for(int j=1; j<=n-i; j++){
//       System.out.print(" ");
//     }
//     //star
//     for(int j = 1; j<=n; j++){
//       if(i==1||i==n||j==1||j==n){
//         System.out.print("*");
//       }else{
//         System.out.print(" ");
//       }
//     }
//     System.out.println();
//   }
// }
// public static void dimond(int n){
//   //1st half
//   //outer loop
//   for(int i = 1; i<=n; i++){
//    //space - n-i
//     for(int j=1; j<=n-i; j++){
//       System.out.print(" ");
//     }
//     //star - i
//     for(int j=1; j<=(2*i)-1; j++){
//       System.out.print("*");
//     }
//     System.out.println();
//   }
//   //2nd half
//   for(int i=n; i>=1; i-- ){
//     for(int j=1; j<=n-i; j++){
//       System.out.print(" ");
//     }
//     //star - i
//     for(int j=1; j<=(2*i)-1; j++){
//       System.out.print("*");
//     }
//     System.out.println();
//   }
// }
// public static void inverted(int n){
//   //outer loop
//   for(int i=1; i<=n; i++){
//     for(int j=n; j>=i; j--){
//       System.out.print("*");
//     }
//     System.out.println();
//   }
// }
// public static void print(int n){
//   char ch = 'a';
//   for(int i=1; i<=n; i++){
//     for(int j=1; j<=i; j++){
//       System.out.print(ch);
//       ch++;
//     }
//     System.out.println();
//   }
// }
//     public static void main(String arg[]){
//      print(4);//inverted(5);
     // dimond(10);
      //hollow_rhombus(5) ;
      //rhombus(5);
      //butterfly(4);
      //zero_one_triangle(5);
      // floyd(5);
      //number(5);
      // pramid(5);  
    //   //hollo_rectangle(4, 3);
    //   }
    // }
      
   // }
    // public static void main (String args[]){
//        int n=4;
//        for(int line =1; line<=n; line++){
//           for(int star=1; star<=(n-line+1); star++){
//                System.out.print("*");           }
//            System.out.println();
//          }
//     }
// }
// Scanner sc=new Scanner(System.in);
// int n = sc.nextInt();
// for(int line= 0; line<=n; line++){
//  for(int star=n+2; star>=1; star--){
//       System.out.print("*");
//       for(int j= line; j<=line+1; j++){
//     System.out.println(" ");
  
     
//      }

//   }
// }
//     }
//   }
// hollo rombus 
import java.util.*;
public class p {

  public static void hollow_rhombus(int row, int col){
    //outer loop
    for(int i=1; i<=row; i++){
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
  public static void roted_half_pyramid(int n){
    //outer loop
    for(int i=1; i<=n; i++){
      for(int j=1; j<=n-i; j++){
        System.out.print(" ");
      }
      for(int j=1; j<=i; j++){
        System.out.print("*");
      }
      System.out.println();
    }
  }
  public static void number(int n){
    //outer loop
    for(int i=1; i<=n; i++){
      //iner loop
      for(int j=1; j<=n-i+1; j++){
        System.out.print(j+" ");

      }
      System.out.println();
    }
  }public static void floyd(int n){
    int num = 1;//outer loop
    for(int i=1; i<=n; i++){
      //iner loop
      for(int j=1; j<=i; j++ ){
        System.out.print(num+" ");
        num++;
      }
      System.out.println();
    }
  }
  public static void zero_one_triangle(int n){
    //outer loop
    for(int i=1; i<=n; i++){
      for(int j=1; j<=i; j++){
        if((i+j)%2==0){
          System.out.print("1"+" ");
        }else{
          System.out.print("0"+" ");
      }
      }
      System.out.println();
    }
  }
  public static void butterfly(int n){
    //1st half
    for(int i=1; i<=n; i++){
      // star - i
      for(int j=1; j<=i; j++){
        System.out.print("*");
      }
      //space
      for(int j=1; j<=2*(n-i); j++){
         System.out.print(" ");
      }
      //star -i
      for(int j=1; j<=i; j++){
        System.out.print("*");
      }
      System.out.println();
      
    }
//  2nd half
    for(int i=n; i>=1; i--){
       // star - i
       for(int j=1; j<=i; j++){
        System.out.print("*");
      }
      //space
      for(int j=1; j<=2*(n-i); j++){
         System.out.print(" ");
      }
      //star -i
      for(int j=1; j<=i; j++){
        System.out.print("*");
      }
      System.out.println();
      
    }
    
  }
  public static void solid_rhombus(int n){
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
  public static void hollo_rhombus(int n){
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
  public static void dimond(int n){
  //1st half
    for(int i=1; i<=n; i++){
      for(int j=1; j<=n-i; j++){
        System.out.print(" ");
      }
      for(int j=1; j<=((2*i)-1); j++){
        System.out.print("*");
      }
      System.out.println();
    }
    //2nd half
    for(int i=n; i>=1; i--){
      for(int j=1; j<=n-i; j++){
        System.out.print(" ");
      }
      for(int j=1; j<=((2*i)-1); j++){
        System.out.print("*");
      }
      System.out.println();
    }
  }public static void triangle(int n){
    for(int i=1; i<=n; i++){
      for(int j=1; j<=n-i; j++){
        System.out.print(" ");
      }for(int j=1; j<=i; j++){
        System.out.print("*" +" ");
      }
      System.out.println();
  }
}
public static void reverse(int n){

  for(int i=1; i<=n; i++){
    for(int j=1; j<i; j++){
      System.out.print(" ");
 
    }for(int j=1; j<=n; j++){
      System.out.print(j+" ");
    }
    System.out.println();
  }
} public static void number_triangle(int n){
  for(int i=1; i<=n; i++){
    for(int j=1; j<=n-i; j++){
      System.out.print(" ");
    }for(int j=1; j<=i; j++){
      System.out.print(i +" ");
    }
    System.out.println();
}
}
  public static void main(String arg[]){
       //reverse(4);
       //number_triangle(4);

     triangle(5);
    //hollo_rhombus(5);
   //dimond(4);
    //solid_rhombus(5);
 // butterfly( 4);
   // zero_one_triangle(5);
    //floyd(5); 
    // number(5);
    // roted_half_pyramid(4);
   // hollow_rhombus(4, 5);
  }
}
