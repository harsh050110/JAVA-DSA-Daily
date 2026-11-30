public class P59 {
    public static void main(String[] args) {
        int count=0;
        for(int a=0;  count<=4; count++){
            for(int b=1; count<=4; count++){
                for(int c=0; count<=4; count++ ){
                    c=a+b;
                System.out.print(c+ " ");
                a=b;
                b=c;
                }
                
                System.out.print(b+" ");
            }

            System.out.print(a+ " ");
        }
        count++;
    }
    
}
