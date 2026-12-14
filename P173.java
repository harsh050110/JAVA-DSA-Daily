public class P173 {
    public static void main(String[] args) {
        int[]arr={10,9,4,6,8,2};
        int smallest = arr[0];
        int secondSmallest = Integer.MAX_VALUE;
        boolean foundsecondMin = false;
        for(int i=0; i<arr.length; i++){
            if(arr[i]<smallest){
                secondSmallest =smallest;
                smallest = arr[i];
                foundsecondMin = true;
            }else if(arr[i]<secondSmallest && smallest!=arr[i]){
                secondSmallest = arr[i];
                foundsecondMin = true;
            }
        }
        System.out.println("Found SecondMin: "+foundsecondMin);
        System.out.println("Smallest: "+smallest);
        System.out.println("Second Smallest: "+secondSmallest);
    }
}
