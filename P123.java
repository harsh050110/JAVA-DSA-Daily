public class P123 {
    public static void main(String[] args) {
        int[]arr={5,10,3};
        int max=arr[0];
        int Secondmax= Integer.MIN_VALUE;
        boolean foundSecondMax =false;
        for(int i=1; i<arr.length; i++){
            if(arr[i]>max){
                Secondmax = max;
                foundSecondMax= true;
                max=arr[i];
            }else if(arr[i]>Secondmax && arr[i]!=max){
                Secondmax=arr[i];
                
            }
        }
        System.out.println("Max: "+max);
        System.out.println(foundSecondMax);
        System.out.println("Secondmax: "+Secondmax);
    }
    
}
