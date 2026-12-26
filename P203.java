public class P203 {
    static void reverse(int[]arr,int left, int right){
        while(left<right){
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }
    }
    public static void main(String[] args) {
        int[] arr = {5,10,15,20,25,30};
        int k = 3;
        int n = arr.length;
        k=k%n;

        reverse(arr,0,n-1);
        reverse (arr,0,k-1);
        reverse(arr,k,n-1);

        for(int i=0; i< arr.length;i++){
            System.out.println(arr[i]+" ");
        }
    }
}
