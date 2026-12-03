public class P101 {
    public static void main(String[] args) {
        int num = 122333;
        int target1= 1;
        int target2 = 2; 
        int count1 =0;
        int count2=0;
        int count3 =0;
        int target3=3;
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
