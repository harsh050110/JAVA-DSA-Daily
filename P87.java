public class P87 {
    public static void main(String[] args) {
        int i = 12345;
        int count =0;
        while(i!=0){
            i/=10;
            count++;
        }
        System.out.println(count);
    }
    
}
