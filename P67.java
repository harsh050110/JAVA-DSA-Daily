public class P67 {
    public static void main(String[] args) {
        int i=15;
        int j =25;
        int n=1;
        int gcd=0, lcm=0;
        while(n<=i && n<=j){
            if(i%n==0 && j%n==0){
                gcd=n;
            }
            n++;
        }
        System.out.println("GCD: "+gcd);
        lcm =i*j/gcd;
        System.out.println("LCM: "+lcm);
    }
    
}
