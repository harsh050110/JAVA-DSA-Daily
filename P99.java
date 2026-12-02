public class P99 {
    public static void main(String[] args) {
        int num = 1002001;
        int target =0;
        int count =0;
        while(num!=0){
            int digit = num%10;
            if(digit==target){
                count++;
            }
            num/=10;

        }
        System.out.println("Occurence: "+count);
    }
    
}
