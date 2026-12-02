public class P92 {
    public static void main(String[] args) {
        int i = 123456;
        
        int sum=0;
        int sum1 =0;
        while(i!=0){
            int digit = i%10;
            if(digit%2==0){
                sum+=digit;
            }else{
                sum1+=digit;
            }
            i/=10;
            
        }
        
        System.out.println("Even: " + sum);
        System.out.println("Odd: "+sum1);

    }
}
