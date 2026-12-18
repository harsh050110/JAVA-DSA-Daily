public class P176 {
    public static void main(String[] args) {
        
    
           int[] arr = {-5, -2, -5, -8, -2};
    
        int smallest = arr[0];
        int secondSmallest = Integer.MAX_VALUE;
        boolean foundsecondMin = false;
        
        for(int i=0; i<arr.length; i++){
            if(arr[i]<smallest){
                secondSmallest=smallest;
                smallest = arr[i];
                foundsecondMin = true;
            }else if(arr[i]<secondSmallest && smallest != arr[i]){
                secondSmallest =arr[i];
            }
        }
        System.out.println("Found SecondMin: "+foundsecondMin);
        System.out.println("Largest: "+smallest);
        System.out.println("Second Largest: "+secondSmallest);
    }
}
