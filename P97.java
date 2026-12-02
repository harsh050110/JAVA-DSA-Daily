public class P97 {
    public static void main(String[] args) {
        int num = 505050;
        int target =5;
        int count =0;
        while(num!=0){
            int digit = num%10;
            
            if(digit==target){
                count++;
            }
            
            num/=10;
        }
        System.out.println("Occurence: "+ count);
       
    }
    
}
