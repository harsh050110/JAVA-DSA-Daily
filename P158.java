public class P158 {
    public static void main(String[] args) {
        int n=25;
        int square = 0;
        square = n*n;
        System.out.println(square);
        int sum =0;

        while(square!=0){
            int digit = square%10;
            square/=10;
            System.out.println(digit);
            sum = sum+digit;
        }
        System.out.println(sum);

    }
    
}
