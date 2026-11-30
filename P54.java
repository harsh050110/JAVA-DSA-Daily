public class P54 {
    public static void main(String[] args) {
        int n =1;
        int  i =2; 

       boolean  isPrime = false;

       while(i<n){
        if(n<=1){
                isPrime = false;
                break;
        }
        i++;
       }
       if(isPrime){
        System.out.println("Prime Number.");
       }else{
        System.out.println("Non-Prime.");
       }
    }
    
}
