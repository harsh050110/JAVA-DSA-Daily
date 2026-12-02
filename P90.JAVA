public class P90{
    public static void main (String[]args){
        int num = 0;
        int even = 0;
        int odd = 0;
        
        
            // int digit = num%10;
            
            if(num%2==0){
                even++;
            }else{
                odd++;
            }
            // num/=10;
            num++;
            
        
        System.out.println("Even number: "+even);
        System.out.println("Odd number:  "+odd);
    }
}