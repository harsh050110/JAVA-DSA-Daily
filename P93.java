public class P93 {
    public static void main(String[] args) {
        int num = 90721;
        int sum =0;
        int sum1 =0;
        while(num!=0){
            int digit = num%10;
            if(digit%2==0){
                sum+=digit;
            }else{
                sum1+= digit;
            }
            num/=10;
        }
        System.out.println("Even: "+sum);
        System.out.println("Odd: "+sum1);
    }
    
}
