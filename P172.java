public class P172 {
    public static void main(String[] args) {
        int[]arr={4,8,2,10,6};
        int smallest = arr[0];
        int secondSmallest = Integer.MAX_VALUE;
        boolean foundsecondMin = false;

        for(int i=0; i<arr.length; i++){
            if(arr[i]<smallest){
                secondSmallest=smallest;
                smallest = arr[i];
                foundsecondMin=true;
            }else if(arr[i]<secondSmallest && smallest!=arr[i]){
                secondSmallest = arr[i];
                foundsecondMin=true;
            }
        }
        System.out.println("Smallest: "+smallest);
        System.out.println("Found SecondMin: "+foundsecondMin);
        System.out.println("second Smallest: "+secondSmallest);
    }
}
