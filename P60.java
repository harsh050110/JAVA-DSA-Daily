public class P60 {
    public static void main(String[] args) {
        long a =0;
        long b=1; long c=0;
        
         
        System.out.print(a+ " "+b+" ");
        while(c<=48){
            c=a+b;
            if(c<=50){
            System.out.print(c+" ");
            }
            a=b;
            b=c;
            
        }
    }
    
}
