import java.util.*;

public class P111 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("take the integer:");
        int num = sc.nextInt();
        int count =0;
        if(num==0){
            count++;
        }
        while(num!=0){
            int digit = num%10;
            if(digit>7 || digit%2==0){
                count++;
            }
            num/=10;
        }
        System.out.println("Final Count: "+count);
    }
}
