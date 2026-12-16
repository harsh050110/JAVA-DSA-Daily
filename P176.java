public class P176 {
    public static void main(String[] args) {
        
    
    int[]arr ={10,17,21,34,50};
        int largest = arr[0];
        int secondLargest = Integer.MIN_VALUE;
        boolean foundsecondMin = false;
        
        for(int i=0; i<arr.length; i++){
            if(arr[i]>largest){
                secondLargest=largest;
                largest = arr[i];
                foundsecondMin = true;
            }else if(arr[i]>secondLargest && secondLargest != arr[i]){
                secondLargest =arr[i];
            }
        }
        System.out.println("Found SecondMin: "+foundsecondMin);
        System.out.println("Largest: "+largest);
        System.out.println("Second Largest: "+secondLargest);
    }
}
