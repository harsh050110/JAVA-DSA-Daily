public class P76 {
    public static void main(String[] args) {
        int n=1;
        int digit =2;
        int fact =1; 
        while(n<=digit){
            fact=fact*n;
            n++;
        }
        System.out.println(fact);
    }
    
}
