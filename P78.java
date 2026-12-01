public class P78 {
    public static void main(String[] args) {
        int n=17;
        int i=2;
        
        boolean isPrime= true;
        if(n<=1){
            isPrime=false;
        }
        while(i*i<=n){
            if(n%i==0){
                isPrime=false;
                break;
            
        }
        i++;

    }
    if(isPrime){
        System.out.println("Prime Number.");
    }else{
        System.out.println("Not a Prime Number.");
    }
}

    
}
