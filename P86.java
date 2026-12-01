public class P86 {
    public static void main(String[] args) {
        int i = 121;
        int a =i;
        int rev = 0;
        while(i!=0){
            int digit = i%10;
            i/=10;
            rev = rev *10 + digit ;

        }
        if(a==rev){
            System.out.println("Palindrome");
        }else{
            System.out.println("Not Palindrome.");
        }
    }
    
}
