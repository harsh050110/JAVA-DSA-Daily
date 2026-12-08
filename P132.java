public class P132 {
    public static void main(String[] args) {
        int n =169;
        int a =n;
        int sum =0;
        double cube =0;
        while(n!=0){
            int digit = n%10;
            cube = Math.pow(digit, 3);
            System.out.println("cube: "+cube);
            n/=10;
            sum=sum+(int) cube;
        }
        
        System.out.println("Sum: "+sum);
        if(a==sum){
            System.out.println("Armstrong Number.");
        }else{
            System.out.println("Not a Armstrong Number.");
        }

    }
}
