import java.util.*;
public class P108 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println( "Take the inetger?");
        int num=sc.nextInt();
        int count =0;
        if(num==0){
            count++;
        }
        while(num!=0){
            int digit = num%10;
            if(digit%3==0){
                count++;
            }
            num/=10;
        }
        System.out.println("Final count: "+count);
    }
}
