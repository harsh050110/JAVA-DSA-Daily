public class P147 {
    public static void main(String[] args) {
        int a =21;
        int b =28;

        int num1 =a;
        int num2=b;

        int gcd =0;
        int lcm =0;

       
        while(b!=0){
            int temp = b;
            b =a%b;
            a =temp;
            
        }
        gcd =a;
        lcm =(num1*num2)/gcd;

        System.out.println("GCD: "+gcd);
        System.out.println("LCM: "+lcm);
    }
    
}
