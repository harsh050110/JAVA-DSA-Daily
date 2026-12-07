public class P125 {
    public static void main(String[] args) {
        int arr[]={Integer.MIN_VALUE, Integer.MIN_VALUE};
        int max = arr[0];
        int secondMax= Integer.MIN_VALUE;
        boolean foundSecondMax = false;
        for(int i=1; i<arr.length; i++){
            if(arr[i]>max){
                secondMax=max;
                foundSecondMax=true;
                max=arr[i];
            }else if(secondMax<arr[i]&&max!=arr[i]){
                secondMax=arr[i];
                foundSecondMax = true;
            }
        }
        System.out.println("Max: "+max);
        System.out.println("SecondMax: "+secondMax);
        System.out.println("foundSecondMax: "+foundSecondMax);
    }
    
}
