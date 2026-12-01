public class P64 {
    public static void main(String[] args) {
        int i=20;
        int j=30;
        int n=1;
        int gcd =0;

        while(n<=i && n<=j){
            if(i%n==0&&j%n==0){
                gcd=n;
            }
            n++;
        }
        System.out.println(gcd);
    }
    
}
