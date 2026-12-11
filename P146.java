
public class P146 {
    public static void main(String[] args) {

        int a = 0;
        int b = 12;

        int num1 = a;
        int num2 = b;

        int gcd = 0;
        int lcm = 0;

        while(b != 0) {
            gcd = b;
            b = a % b;
            a = gcd;
        }

        gcd = a;

        if(num1 == 0 || num2 == 0) {
            lcm = 0;
        } else {
            lcm = (num1 * num2) / gcd;
        }

        System.out.println("GCD = " + gcd);
        System.out.println("LCM = " + lcm);
    }
}
