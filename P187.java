public class P187 {
    public static void main(String[] args) {
        int[] arr = {12, -5, 0, 25, -10, 40, 15};
        int temp = arr[0];
        for(int i=0; i<arr.length-1; i++){
            arr[i]=arr[i+1];
            arr[i+1]=temp;
        }
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }
    }
}
