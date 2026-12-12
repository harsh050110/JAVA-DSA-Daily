public class P157 {
    public static void main(String[] args) {
        String str = "Madam";
        String rev = "";

        str = str.toUpperCase();
        for(int i=str.length()-1; i>=0;i--){
            rev = rev+str.charAt(i);
        }
        System.out.println("Reverse: "+rev);
        if(rev.equals(str)){
            System.out.println("Palindrome");
        }else{
            System.out.println("Not a Palindrome");
        }
    }
    
}
