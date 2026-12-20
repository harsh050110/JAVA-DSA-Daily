public class P192 {
    public static void main(String[] args) {
        int [] arr={5,10,15,20,25};

        int k =8;

        

        for(int j=0; j<k; j++){

            int temp = arr[0];

            for(int i=0; i<arr.length-1; i++){
                arr[i]=arr[i+1];
            }

            arr[arr.length-1]=temp;
        }

        for(int i=0; i<arr.length; i++){
            System.out.println(arr[i]+" ");
        }
        
    }
}
