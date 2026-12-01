public class P66 {
    public static void main(String[] args) {
        int i=12;
        int j=18;
        int n=1;
        int gcd = 0;
        int lcm=0;
        while(n<=i && n<=j){
            if(i%n==0 && j%n==0){
                gcd=n;
            }
            n++;
        }

             lcm = i*j/gcd;
        System.out.println(lcm);
        

    }
    
}
