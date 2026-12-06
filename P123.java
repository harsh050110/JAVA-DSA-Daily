public class P123 {
    public static void main(String[] args) {
        int[]arr={12,45,7,89,23};
        int max=Integer.MIN_VALUE;
        int Secondmax= Integer.MIN_VALUE;
        for(int i=1; i<arr.length; i++){
            if(arr[i]>max){
                Secondmax = max;
                max=arr[i];
            }else if(arr[i]>Secondmax && max<Secondmax){
                Secondmax=arr[i];
            }
        }
        System.out.println("Max: "+max);
        System.out.println("Secondmax: "+Secondmax);
    }
    
}
