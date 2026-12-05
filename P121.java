public class P121 {
    public static void main(String[] args) {
        int[]arr = {12,45,7,89,23};
        int min=arr[0];
        for(int i =0; i<arr.length; i++){
            if(min>arr[i]){
                min=arr[i];
            }
        }
        System.out.println("Min: "+min);
    }
    
}
