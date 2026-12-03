public class P105 {
    public static void main(String[] args) {
        int num = 0;
        int count=0;
        if(num==0 && num%3==0){
            count++;
        }
        while(num!=0){
            int digit = num%10;
            if(digit%3==0){
                count++;
            }
            num/=10;
        }
        System.out.println("Divisible by 3: "+ count);
    }
    
}
