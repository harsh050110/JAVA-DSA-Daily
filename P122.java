public class P122 {
    public static void main(String[] args) {
        int[]arr={50,40,30,20,10};
        int min = arr[0];

        for(int i=0; i<arr.length; i++){
            if(min>arr[i]){
                min=arr[i];
            }
        }
        System.out.println("Min: "+min);
    }
}
