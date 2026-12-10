public class P136 {
    public static void main(String[] args) {
        int n =1234;
        int reverse =0;

        while(n!=0){
            int digit = n%10;
            reverse = reverse*digit+10;
            n/=10;
        }
        System.out.println("Reverse: "+reverse);
    }
}
