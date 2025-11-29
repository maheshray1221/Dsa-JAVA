import java.util.*;

import javax.naming.directory.DirContext;
public class Recursion {
    public static void Decresing(int n){
        // base
        if(n==1){
            System.out.println(n+" ");
            return;
        }
        // kaam
         System.out.println(n+" ");
        //inner loop
        Decresing(n-1);
    }
    public static void printIncreass(int n ){
        // base case
        if(n==1){
            System.out.print(1+"  ");
            return;

        }
        // iner case
        printIncreass(n-1);
        // kaam
        System.out.print(n+" ");
    }
    public static int factorial(int n){
        if(n==0){
            return 1;
        }
        //innner
        int fact_nm1 =factorial(n-1);
       // kaam
       int  fn = n*fact_nm1 ;
       return fn;
    }
    public static int Sum(int n){
        if(n==1){
            return 1;
        }
        int nm1 = Sum(n-1);
        int sn = n+nm1;
        return sn;
    }
    public static int Fib(int n){
        if((n==0) || (n==1)){
            return n;
        }
        int fnm1 = Fib(n-1);
        int fnm2 = Fib(n-2);
        int fibN = fnm1+fnm2;
        return fibN;
    }
    public static boolean isSorted(int arr[],int i){
        if(i==arr.length-1){
            return true;
        }
        if(arr[i]>arr[i+1]){
            return false;
        }
        return isSorted(arr, i+1);
    }
    public static int occurence(int arr[] , int key , int i){
        if(i==arr.length){
            return -1;
        }
        if(arr[i]==key){
            return i;
        }
        return occurence(arr, key, i+1);
    }
    public static int lastoccurence(int arr[] , int key , int i){
        // base case
        if(i==arr.length){
            return -1;
        }
        // look forword
        int found = lastoccurence(arr, key, i+1);
        if(found != -1){
            return found;
        }
        //cheak with self
         if(arr[i]==key){
           return i;
        }
        return found;
    }
  public static int PowXN(int x, int n){
    if(n==0){
        return 1;
    }
    // iner case
    int nm1 = PowXN(x,n-1);
   
    return x* nm1;
  }
  // optimaze method
  public static int pow(int x, int n){
    if(n==0){
        return 1;
    }
    int halfpow = pow(x,n/2);
    int halfpowsq = halfpow*halfpow;
    if(n%2!=0){
        halfpowsq = x*halfpowsq;
    }
    return halfpowsq;
  }
  // tiling problem(Amazon)
  public static int totalway(int n){
    // 2*n flor 2x1 tile
    if(n==0 || n==1){
        return 1;
    }
    // horizentally
    int nm1 = totalway(n-1);
    // vartically
    int nm2 = totalway(n-2);
    return nm1+nm2;
  }
  // Remove duplicate in a String(Google , Microsoft)
  // Variable - String str , StringBuilder newstr, boolean map[], int idx
  public static void duplicate(String str, StringBuilder newstr, boolean map[], int idx){
    // base case
    if(idx==str.length()){
       System.out.println(newstr);
        return ;
    }
    // kaam
    char currchar  = str.charAt(idx);
    if(map[currchar-'a']==true){
        duplicate(str, newstr, map, idx+1);
    }else{
        map[currchar-'a']=true;
        duplicate(str, newstr.append(currchar), map, idx+1);
    }
    
  }
  // pairing friend
  public static int pairFriend(int n){
    // base case
    if(n==1 || n==2){
        return n;
    }
    // sigle
    int nm1 = pairFriend(n-1);
    // pair
    int nm2 = pairFriend(n-2);
    int pairways = nm1*nm2;
    int totalpairways = nm1+pairways;
    return totalpairways;
  }
public static void occur(int arr[], int key, int n){
    // base casse
    if(n==arr.length){
        return;
    }
    //kaam
    if(arr[n] == key){
        System.out.print(n+" ");
    }
    //inner loop
    occur(arr, key, n+1);
} 
public static String digit[] = {"Zero","One","Two","Three","Four","Five","Six","Seven","Eight","Nine"};
public static void digitInEnglish(int num){
   // base case 
   if(num == 0){
      return;
   }
   //inner
   int lastd = num%10;
   // kaam
   digitInEnglish(num/10);
    System.out.print(digit[lastd]+" ");
}
public static int Length(String dtr){
    // base case
    if(dtr.length() == 0){
        return 0;
    }
    return Length(dtr.substring(1))+1;
}
public static void revese(String str, int i){
    if(i==0){
        System.out.print(str.charAt(i)+" ");
        return;
    }
    System.out.print(str.charAt(i)+" ");
    revese(str, i-1);
}
// subStrings
public static int subStrings(String str, int i, int j, int n){
    // base case
    if(n==1 || n<=0){
        return n;
    }
    // A U B = A + B - A intersection B
    // inner function
    int result = subStrings(str , i, j-1,n-1)+subStrings(str, i+1, j, n-1)-subStrings(str, i+1, j-1, n-2);
     // condition --> kaam
     if(str.charAt(i)==str.charAt(j)){
        result++;
     }
     System.out.print(result+" ");
     return result;
}
// tower of hanoi
public static void towerofHanoi(int n, String sorc, String helper, String dest){
    // base case
    if(n==1){
        System.out.println("transfer to "+n+" from "+sorc+" to "+dest);
        return;
    }
     towerofHanoi(n-1, sorc, dest, helper);
     System.out.println("transfer to "+n+" from "+sorc+" to "+dest);
     towerofHanoi(n-1, helper, sorc, dest);
}
public static void main(String[] args) {
 int n = 3;
 towerofHanoi(n, "S","H","D");
}
}