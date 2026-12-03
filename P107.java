public class P107 {
    public static void main(String[] args) {
        int num = 0;
        int count =0;
        if(num==0){
            count++;
        }
        while(num!=0){
            int digit = num%10;
            if(digit >5){
                
                count++;
            }
            num/=10;
        }
        System.out.println("Count greater than 5: "+ count);
    }
    
}
