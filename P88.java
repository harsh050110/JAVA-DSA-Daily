public class P88 {
    public static void main(String[] args) {
        int i =153;
        int a=i;
        int cube =0;
        int sum =0;
        while(i!=0){
            int digit = i%10;
            i/=10;
            cube = digit * digit * digit;
        System.out.println(cube);
        sum = sum+cube;
        }
        System.out.println(sum);
        if(sum==a){
            System.out.println("sum is equal to the a.");
        }else{
            System.out.println("sum is not equal to the a.");
        }
    }
    
}
