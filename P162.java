public class P162 {
    public static void main(String[] args) {
        int[]arr={35,12,20,18};

        int largest =arr[0];
        int secondMax = Integer.MIN_VALUE;
        boolean foundSecondMax = false;

        for(int i =1; i<arr.length; i++){
            if(arr[i]>largest){
                secondMax = largest;
                largest = arr[i];
                foundSecondMax = true;
            }else if(arr[i]<largest && arr[i]>secondMax){
                secondMax=arr[i];
                foundSecondMax = true;
            }
        }
        System.out.println("Largest: " + largest);
System.out.println("Second Maximum: " + secondMax);
System.out.println("Found Second Maximum: " + foundSecondMax);
    }
}
