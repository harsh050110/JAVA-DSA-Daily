public class P102 {
    public static void main(String[] args) {
        int num = 1002;
        int target1=1;
        int target2=0;
        int target3=2;
        int count1=0,count2=0,count3=0;
        if(num==0){
            
            count2++;
        }
        while(num!=0){
            int digit = num%10;
            if(digit==target1){
                count1++;
            }
            if(digit==target2){
                count2++;
            }
            
            if(digit==target3){
                count3++;
            }
            num/=10;
        }
            

        
        System.out.println("Target1: "+count1);
        System.out.println("Target2: "+count2);
        System.out.println("Target3: "+count3);
    }
    
}
