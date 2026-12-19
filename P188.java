public class P188 {
    public static void main(String[] args) {
        int[] arr ={12,-5,0,25,-10,40,15};
        int temp = arr[arr.length-1];
        for(int i=arr.length-1; i>0; i--){
            arr[i]=arr[i-1];
            arr[i-1]=temp;
        }
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }
    }
}
