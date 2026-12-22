public class P195 {
    static void  reverse(int[]arr,int left, int right){
        while(left<right){
            int temp = arr[left];
            arr[left]=arr[right];
            arr[right]= temp;

            left++;
            right--;
        }
    }
    public static void main(String[] args) {
        int [] arr ={5,10,15,20,25,30};
        int k =2;

        k = k % arr.length;

        for(int j = 0; j < k; j++){

            int temp = arr[0];

        for(int i=0; i<arr.length-1; i++){

            reverse(arr,0,k-1);
            reverse(arr,k,arr.length-1);
            reverse(arr,0,arr.length-1);
        }

        }
    for(int i=0; i<arr.length; i++){
        System.out.print(arr[i]+" ");
    }

    }
}
