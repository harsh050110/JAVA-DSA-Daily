public class P57 {
    public static void main(String[] args) {
        int a =0;
        int b =1;
        int c = 0;
        int count =0;


        while(count<5){
            c= a+b;
            System.out.println(c+" ");
            a=b;
            b=c;
            count++;
            
            
        }


    }
}
