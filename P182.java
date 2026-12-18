public class P182 {
    public static void main(String[] args) {
        int [] arr={-5,0,10,-15,20};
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
