public class P123 {
    public static void main(String[] args) {
        int[]arr={7,7,7,7};
        int max=arr[0];
        int Secondmax= Integer.MIN_VALUE;
        for(int i=1; i<arr.length; i++){
            if(arr[i]>max){
                Secondmax = max;
                max=arr[i];
            }else if(arr[i]>Secondmax && arr[i]!=max){
                Secondmax=arr[i];
            }
        }
        System.out.println("Max: "+max);
        System.out.println("Secondmax: "+Secondmax);
    }
    
}
