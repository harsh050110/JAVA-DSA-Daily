public class P94 {
    public static void main(String[] args) {
        int i = 58321;
        int largest =0;
        int smallest =9;
        while(i!=0){
            int digit = i%10;
            if(digit>=largest){
                largest=digit;
            }if(digit<smallest) {
                smallest=digit;
            }
            i/=10;
            
        }
        System.out.println(largest);
        System.out.println(smallest);
    }
    
}
