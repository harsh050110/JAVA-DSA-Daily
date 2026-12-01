public class P69 {
    public static void main(String[] args) {
        int i=6;
        int n=1;
        int div=0;
        while(n<i){
            if(i%n==0){
                System.out.println(n);
                div=div+n;
            }
            n++;
        }
        if(div==i){
            System.out.println("Perfect Number");
        }else{
            System.out.println("Non-Perfect Number");
        }
    }
    
}
