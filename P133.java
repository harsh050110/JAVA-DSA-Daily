public class P133 {
    public static void main(String[] args) {
        int  a =0;
        int b =1;
        System.out.println("Fibonacci Series: ");
        for(int i=1; i<=8; i++){
            System.out.println(a+" ");
            int c=a+b;
            a=b;
            b=c;
        }
    }
}
