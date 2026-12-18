public class P178 {
    public static void main(String[] args) {
        int[] arr = {5, 5, 5, 5};
        int largest = Integer.MIN_VALUE;
        int secondLargest= Integer.MIN_VALUE;
        int thirdLargest = Integer.MIN_VALUE;

        for(int i=0; i<arr.length;i++){
            if(arr[i]>largest){
                thirdLargest = secondLargest;
                secondLargest=largest;
                largest = arr[i];
            }else if(arr[i]>secondLargest && largest !=arr[i]){
                thirdLargest = secondLargest;
                secondLargest=arr[i];
            }else if(arr[i]>thirdLargest && secondLargest!=arr[i]&&largest!=arr[i]){
                thirdLargest=arr[i];
            }
        }
        System.out.println("Largest: "+largest);
        System.out.println("Second Largest: "+secondLargest);
        System.out.println("Third Largest: "+thirdLargest);
    }
}
