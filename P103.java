public class P103 {
    public static void main(String[] args) {
        int num = 1234;
        int sum =0;
        if(num ==0){
            sum = sum+num;
        }
        while(num!=0){
            int digit = num%10;
            sum=sum+(digit*digit);
            num/=10;
        }
        System.out.println("sum: "+sum);
    }
    
}
