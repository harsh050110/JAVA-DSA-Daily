public class P167 {
    public static void main(String[] args) {
        int[]arr={2,5,2,8,5,2,9,8};
        int n1 =2;
        int n2 =5;
        int n3 =8; int n4 =9;
        int count1=0;
        int count2=0;
        int count3=0;
        int count4=0;

        for(int i=0; i<arr.length; i++){
            if(arr[i]==n1){
                count1++;
            }
            if(arr[i]==n2){
                count2++;
            }
            if(arr[i]==n3){
                count3++;
            }
            if(arr[i]==n4){
                count4++;
            }
        }
        System.out.println(count1);
        System.out.println(count2);
        System.out.println(count3);
        System.out.println(count4);
    }
}
