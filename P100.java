// Congrations

public class P100 {
    public static void main(String[] args) {
        int num = 2345;
        int product =1;
        if(num==0){
            product = product*num;
        }
        while(num!=0){
           int digit = num%10;
            product = product* digit;
            num/=10;
        }
        System.out.println(product);
    }
}
