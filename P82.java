public class P82 {
    public static void main(String[] args) {
        String str = "Programming";
        String reverse ="";
        for(int i =str.length()-1; i>=0; i--){
            reverse = reverse + str.charAt(i);
        }
        if(reverse==str){
            System.out.println("Palindrome");
        }else{
            System.out.println("Not a Palindrome.");
        }
    }
    
}
