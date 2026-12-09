public class P135 {
    public static void main(String[] args) {
        int a =0;
        int b =1;
        int c = 0;
        System.out.println(a+" "+b+" ");
        for(int i=1; i<=8; i++){
            c = a+b;
            a=b;
            b=c;
        }
        System.out.println("Fibonnaic series: "+c+" ");
    }
    
}
