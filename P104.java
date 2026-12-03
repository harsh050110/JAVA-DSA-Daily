public class P104 {
    public static void main(String[] args) {
        int num =123456;
        int even=0;
        int odd =0;
        int count1=0;
        int count2=0;
        while(num!=0){
            int digit = num%10;
            if(digit*digit%2==0){
                even++;
                count1++;
            }
            if(digit*digit%2!=0){
                odd++;
                count2++;
            }
            num/=10;
        }
        System.out.println("Even: "+ even);
        System.out.println("Odd: "+odd);
        System.out.println("Even digit: "+count1);
    }
    
}
