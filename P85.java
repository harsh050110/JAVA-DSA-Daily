public class P85 {
    public static void main(String[] args) {
         int i = 12345;
        // int reverse =0;
        int sum =0;
        while(i!=0){
            int digit = i%10;
            i/=10;
            sum = sum+digit;

        }
        System.out.println(sum);
    }
    
}
