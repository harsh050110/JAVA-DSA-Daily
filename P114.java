public class P114 {
    public static void main(String[] args) {
        int num = 2468;
        int count =0;
        while(num!=0){
            int digit = num%10;
            if(digit%2==0 && digit >4){
                count++;
            }
            num/=10;
        }
        System.out.println("Final: "+count);
    }
}
