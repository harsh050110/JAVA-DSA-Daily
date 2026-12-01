public class P65 {
    public static void main(String[] args) {
        int i=24;
        int j=36;
        int n=1;
        int gcd=0;
        while(n<=i && n<=j){
            if(i%n==0 && j%n==0){
                gcd=n;
            }
            n++;
        }
        System.out.print(gcd);

    }
    
}
