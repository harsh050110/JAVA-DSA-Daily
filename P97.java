public class P97 {
    public static void main(String[] args) {
        int num = 0;
        int target =0;
        int count =0;
        if(num==0 && target==0){
                count++;
            }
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
