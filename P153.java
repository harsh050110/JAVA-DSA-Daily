public class P153 {
    public static void main(String[] args) {
        int arr[]={12,35,7,35,20,18};
        int max1= arr[0];
        int max2= arr[0];

        for(int i=1; i<arr.length; i++){
            if(arr[i]>max1){
                max2=max1;
                max1=arr[i];
            }else if(arr[i]>max2 && max1!=arr[i]){
                max2=arr[i];
            }
        }
        System.out.println("Max: "+max1);
        System.out.println("Max2: "+max2);
    }
}
