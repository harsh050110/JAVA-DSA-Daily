public class P171 {
    public static void main(String[] args) {
        int[]arr={4,8,2,10,6};
        int largest =arr[0];
        int SecondMax= Integer.MAX_VALUE;
        boolean foundSecondMax = false;

        for(int i=0; i<arr.length; i++){
            if(arr[i]<largest){
                SecondMax=largest;
                largest =arr[i];
                foundSecondMax=true;
            }else if(arr[i]<SecondMax && largest!=arr[i]){
                SecondMax=arr[i];
                foundSecondMax=true;
            }
        }
        System.out.println("Largest: "+largest);
        System.out.println("SecondMax: "+SecondMax);
        System.out.println("FoundSecondMax: "+foundSecondMax);
    }
}
