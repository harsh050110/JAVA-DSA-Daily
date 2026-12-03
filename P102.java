public class P102 {
    public static void main(String[] args) {
        int num = 0000;
        int target1=0;
        int target2=0;
        int target3=0;
        int count1=0,count2=0,count3=0;
        if(num==0){
            count3++;
            count2++;
            count1++;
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
