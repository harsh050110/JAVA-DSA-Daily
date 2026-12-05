public class P117 {
    public static void main(String[] args) {
        int num = 12345678;
        int original =num;
        int reverse =0;
        while(num!=0){
            int digit = num%10;
            reverse = reverse*10+digit;
            num/=10;
        }
        if(reverse == original){
            System.out.println("Valid Palindrome.");
        }else{
            System.out.println("Non-Valid Palindrome.");
        }
        System.out.println(reverse);
    }
    
}
