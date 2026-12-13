public class P165 {
    public static void main(String[] args) {
        int[]arr={12,7,8,15,20,3,6};
        int even =0;
        int odd =0;
        for(int i=0; i<arr.length; i++){
            if(arr[i]%2==0){
                even++;
            }else{
                odd++;
            }
        }
        System.out.println("Even: "+even);
        System.out.println("Odd: "+odd);
    }
}
