import java.util.*;
public class keypad {
    static String keypad[] = {".",".","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
    public static void phone(String str, int indx, String combination){
        // base case
        if(indx == str.length()){
            System.out.println(combination);
            return;
        }
        // recurson
        char currchar = str.charAt(indx);
        String mapping = keypad[currchar-'0'];
        for(int i=0; i<mapping.length(); i++){
            phone(str, indx+1, combination+mapping.charAt(i));
        }
    }
public static void main(String arg[]){ 
    String str = "23";
    phone( str, 0, "");
}


}
