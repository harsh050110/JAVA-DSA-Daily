import java.util.*;
public class P113{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your integer: ");
        int num= sc.nextInt();
        int count =0;
        while(num!=0){
            int digit = num%10;
            if(digit>3 && digit<8){
                count++;
            }
            num/=10;
        }
        System.out.println("Final count: "+count);
    }
}