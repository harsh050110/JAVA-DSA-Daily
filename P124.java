public class P124 {
    public static void main(String[] args) {
        int arr[]={10,8,6};
        int max = arr[0];
        int secondMax=Integer.MIN_VALUE;
        boolean foundSecondMax = false;
        for(int i=1; i<arr.length; i++){
            if(max<arr[i]){
                secondMax=max;
                foundSecondMax=true;
                max=arr[i];
            }else if(secondMax<arr[i]&& max!=arr[i]){
                secondMax=arr[i];
            }
        }
        System.out.println("Max: "+max);
        System.out.println("Secondmax: "+secondMax);
        System.out.println("FoundSecondMax: "+foundSecondMax);
    }
    
}
