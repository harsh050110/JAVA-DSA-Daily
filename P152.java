public class P152 {
    public static void main(String[] args) {
        int[]arr={18,7,25,3,14,9};
        
        int min=arr[0];
        for(int i=1; i<arr.length; i++){
            if(arr[i]<min){
                min=arr[i];
            }
        }
        System.out.println("Min: "+min);
    }
}
