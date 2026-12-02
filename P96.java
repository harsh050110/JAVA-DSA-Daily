public class P96 {
    public static void main(String[] args) {
        int i =40726;
        int largest =0;
        int smallest =9;
        while(i!=0){
            int digit = i%10;
            if(digit>largest){
                largest=digit;
            }if(digit<smallest){
                smallest=digit;
            }
            i/=10;
        }
        System.out.println("Largest: "+largest);
        System.out.println("Smallest: "+smallest);
    }
    
}
