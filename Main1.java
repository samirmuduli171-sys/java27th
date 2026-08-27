
import java.util.Scanner;
public class Main1 {
    public static void main(String[] args) {
        //Update bit
        Scanner sc = new Scanner(System.in); 
        int oper = sc.nextInt();
        int n = 5;
        int pos = 1;
        int bitmask = 1<< pos;
        if(oper == 1){
            int newNumber = bitmask | n;
            System.out.println(newNumber);
        } else{
            int notbitmask = (~bitmask) & n;
            int newNumber = notbitmask & n;
            System.out.println(newNumber);
        }
        
    }
}
