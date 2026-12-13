public class P166 {
    public static void main(String[] args) {
        int[]arr={10,-5,0,8,-12,0,7,-3};
        int positive = 0;
        int negative =0;
        int zero =0;
        
        for(int i=0; i<arr.length; i++){
            if(arr[i]>0){
                positive++;
            }else if(arr[i]<0){
                negative++;
            }else if(arr[i]==0){
                zero++;
            }
        }
        System.out.println("Positive: "+positive);
        System.out.println("Negative: "+negative);
        System.out.println("Zero: "+zero);
    }
}
