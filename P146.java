public class P146{
    public static void main(String[] args) {
        int a=8, b=12;
        int lcm=0, n=1;
        int gcd=4;
        while(n!=0){
            lcm = (a*b)/gcd;
            n++;
        }
        System.out.println(lcm);
    }
}