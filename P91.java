public class P91 {
    public static void main(String[] args) {
        int i =0;
        int even =0;
        int odd =0;
        if(i%2==0){
            even++;
        }else{
            while(i!=0){
                int digit =i%10;
                if(digit%2==0){
                    even++;
                }else{
                    odd++;
                }
                i/=10;

            }
            i++;
        }
        System.out.println("Even: "+even);
        System.out.println("Odd: "+odd);
    }
    
}
