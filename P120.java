public class P120 {
    public static void main(String[] args) {
        int arr[]={-8,-3,-12,-5};
        int max = arr[0];
        for(int i=0; i<arr.length; i++){
            if(max<arr[i]){
            max=arr[i];
            }
        }
        System.out.println("Maximum Array: "+max);
    }
    
}
