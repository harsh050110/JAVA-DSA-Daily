public class P75 {
    public static void main(String[] args) {
        int num=2;
        int sum=0;
        int temp=sum;
        while(temp>0){
            int digit= num%10;
            int fact =1;
            for(int i=1; i<digit; i++){
                fact=fact*i;
                sum=sum+fact;
                temp/=10;
            }
            
            
        }
        System.out.println("Sum: "+sum);
        System.out.println("fact: "+fact);
            if(sum==num){
                System.out.println("Strong Number.");
            }else{
                System.out.println("Not a Strong Number.");
            }
        
    }
    
}
