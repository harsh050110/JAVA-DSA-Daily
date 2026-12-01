public class P70 {
    public static void main(String[] args) {
        int i=12;
        int n=1;
        int div=0;
        while(n<i){
            if(i%n==0){
                System.out.println("Divisor: "+ n);
                div = div+n;
            }
            n++;
        }
        System.out.println("Sum: "+div);
        if(div==i){
                System.out.println("Perfect Number.");
            }else{
                System.out.println("Non-Perfect Number.");
            }

    }
    
}
