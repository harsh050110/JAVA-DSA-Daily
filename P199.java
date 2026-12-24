public class P199 {
    static void reverse(int[]arr, int left, int right){
        while(left<right){
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left ++;
            right --;
        }

    }
        public static void main(String[]args){
            int[] arr={10, 5, 14, 20, 25, 30};

            int k=6;
            k = k % arr.length;

                reverse(arr, 0, k-1);
                reverse(arr,k,arr.length-1);
                reverse(arr,0,arr.length-1);
              
                for(int i=0; i<arr.length; i++){
                    System.out.print(arr[i]+" ");
                }
        }
    
}
