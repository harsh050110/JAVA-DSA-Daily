public class P159 {
    public static void main(String[] args) {
        int n =6;
        int square =0;
        square = n*n;
        
        if(square%10==n){
            System.out.println("Automorphic");
        }else{
            System.out.println("Not an Automorphic");
        }
    }
}
