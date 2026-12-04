import java.util.*;

public class P109 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Take the Integer: ");
        int num = sc.nextInt();
        int count =0;
        // if(num==0){
        //     count++;
        // }
        while(num!=0){
            int digit = num%10;
            if(digit>5 || digit%2==0){
                count++;
            }
            num=num/10;
        }
        System.out.println("Final count: "+ count);
    }
}
