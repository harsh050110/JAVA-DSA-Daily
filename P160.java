public class P160 {
    public static void main(String[] args) {
        int n =123;
        int sum =0;
        int product =1;
        while(n!=0){
            int digit =n%10;
            n/=10;
            sum=sum+digit;
            product = digit*product;
        }
        System.out.println("Sum: "+sum);
        System.out.println("Product: "+product);
        if(sum==product){
            System.out.println("Spy Number.");
        }else{
            System.out.println("Not a Spy number.");
        }
    }
}
