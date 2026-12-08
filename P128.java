public class P128 {
    public static void main(String[] args) {
        int n =145; 
        int sum =0;
        int original =n;
        while(n!=0){
            int digit = n%10;
            int fact =1;
            for(int i=1; i<=digit; i++){
                fact =fact*i;
            }
            sum=sum+fact;
            n/=10;
        }
        if(sum==original){
            System.out.println("Strong Number");
        }else{
            System.out.println("Not strong");
        }
        System.out.println("Sum: "+sum);
    }

}
