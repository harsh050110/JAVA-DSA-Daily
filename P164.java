public class P164 {
    public static void main(String[] args) {
        int[] arr ={-10,-5,-20,-5,-15};
        int largest =arr[0];
        int second = Integer.MIN_VALUE;
        boolean foundsecond = false;
        for(int i=1; i<arr.length; i++){
            if(arr[i]>largest){
                second=largest;
                largest=arr[i];
                foundsecond=true;
            }else if(arr[i]>second && largest!=arr[i]){
                second=arr[i];
                foundsecond = true;
            }
        }
        System.out.println("Largest: "+largest);
        System.out.println("SecondMax: "+second);
        System.out.println("Found Second: "+foundsecond);
    }
}
