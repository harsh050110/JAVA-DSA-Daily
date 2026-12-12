public class P161 {
    public static void main(String[] args) {
        int[]arr={10,10,10,10};
        int largest =arr[0];
        int secondlargest =arr[0];
        for(int i=1; i<arr.length;i++){
            if(arr[i]>largest){
                secondlargest=largest;
                largest =arr[i];
                
            }else if(arr[i]>secondlargest && largest!=arr[i]){
                secondlargest=arr[i];
            }
        }
        System.out.println("Largest: "+largest);
        System.out.println("Second: "+secondlargest);
    }
}
