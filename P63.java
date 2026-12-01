public class P63 {
    public static void main(String[] args) {
        int a =0;
        int b=1;
        int c =0;
        int count =0;
        System.out.print(a+" "+b+" ");
        while(count<=5){
            c=a+b;
            System.out.print(c+" ");
            a=b;
            b=c;
            count++;
        }
        System.out.println("count: "+count);
    }
    
}
