public class P194 {
     static void reverse(int[] arr,int left, int right){
        while(left<right){
            int temp = arr[left];
            arr[left]=arr[right];
            arr[right]=temp;
            left++;
            right--;
        }
    }
        public static void main(String[]args){
            int[] arr ={10,20,30,40,50};
            int k =2;
            k = k % arr.length;
            for(int j=0; j<k; j++){
                int temp =arr[0];
                for(int i=0; i<arr.length-1; i++){
                    temp = arr[i];
                    arr[i]=arr[i+1];
                    arr[i+1]=temp;
                }
            }
            for(int i=0; i<arr.length; i++){
                System.out.println(arr[i]+" ");
            }
        }
    
    
}
