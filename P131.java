public class P131 {
    public static void main(String[] args) {
        int n = 123;
        int   original =0;
        int sum=0;
        while(n!=0){
            int digit = n%10;
            int fact =1;
            n/=10;
            for(int i=1; i<digit; i++){
                fact= fact *i;
            }
            sum=sum+fact;
        }
        System.out.println("Sum: "+sum);
        if(sum==original){
            System.out.println("Strong number.");
        }else{
            System.out.println("Not a Strong.");
        }
    }
}
