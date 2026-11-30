public class P53 {
    public static void main(String[] args) {
        int i =154;
        int a = i;
         double cube =0;
         while(i!=0){
            int digit = i%10;
            i=i/10;
            cube = Math.pow(digit, 2);
            System.out.println(cube);
         }
         System.out.println();
    }
    
}
