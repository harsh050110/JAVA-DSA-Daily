public class P151 {
    public static void main(String[] args) {
        int[]arr={15,8,25,12,30,5};

        int max =arr[0];

        for(int i=1; i<arr.length; i++){
            if(arr[i]>max){
                max = arr[i];
            }
        }
        System.out.println("Max Value: "+max);
    }
    
}
