public class P170 {
    public static void main(String[] args) {
        int[]arr={5,8,5,3,8,5,3};
        boolean[] visited = new boolean[arr.length];

        for(int i=0; i<arr.length; i++){
            if(visited[i]){
                continue;
            }
            int count =1;
        for(int j=i+1; j<arr.length; j++){
            if(arr[i]==arr[j]){
                count++;
            visited[j] =true;
            }
        }

        System.out.println(arr[i] +"occurs"+count+"times");
        }
    }
}
