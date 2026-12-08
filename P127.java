public class P127 {
    public static void main(String[] args) {
        int n = 153;
        int a =n;
        double cube =0;
        int sum = 0;
        while(n!=0){
            int digit = n%10;
            n/=10;
            cube = Math.pow(digit, 3);
            System.out.println(cube);
            

        sum = sum + (int) cube;
        }
        System.out.println(sum);
        if(a==sum){
            System.out.println("Armstrong number");
        }else{
            System.out.println("Not armstrong ");
        }
    }
}
