public class P61 {
    public static void main(String[] args) {
        long a=0;
        long b=1;
        long c=0;
        long count=2;

        while(count<10){
            c=a+b;
            a=b;
            b=c;
            count++;
        }
        System.out.println(c);
    }
    
}
  