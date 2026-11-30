public class P54 {
    public static void main(String[] args) {
        int n =11;
        int  i =2; 

       boolean  isPrime = true;

       while(i<n){
        if(n%i==10){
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
