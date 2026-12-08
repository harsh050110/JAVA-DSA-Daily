public class P129 {
    public static void main(String[] args) {
        int i =28;
        int n=1;
        int div =0;
        while(n<i){
            if(i%n==0){
                System.out.println(n);
                div =div+n;
            }
            n++;
        }
        System.out.println(div);
    }
    
}
