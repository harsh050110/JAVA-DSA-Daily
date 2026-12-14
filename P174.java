public class P174 {
    public static void main(String[] args) {
        String str = "Srishti";
        String rev = "";
        for(int i=str.length()-1; i>=0; i--){
            rev= rev+str.charAt(i);
        }
        System.out.println(str+"is reversed "+ rev);
        if(str.equals(rev)){
            System.out.println("It is Palindrome.");
        }else{
            System.out.println("It is not a Palindrome.");
        }
    }
}
