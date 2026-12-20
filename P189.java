public class P189 {
    public static void main(String[] args) {
        int [] arr ={10,20,30,40};
        int k =3;

            int temp = arr[0];
        for(int j=0; j<k; j++){
            for(int i=0; i<arr.length-1; i++){

                temp=arr[i];
                arr[i]=arr[i+1];
                arr[i+1]=temp;
            }
        }
        for(int i=0; i<arr.length; i++){

            System.out.println(arr[i]+" ");
        }
    }
}
