public class P59 {
    public static void main(String[] args) {
        int a=0;
        int b= 1;
        int c=0;
        System.out.print(a+" "+b+" ");
        for(int count=1; count<=5; count++){
            c=a+b;
            System.out.print(c+" ");
            a=b;
            b=c;
        }
        
    }
    
}
