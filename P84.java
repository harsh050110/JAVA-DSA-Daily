public class P84 {
    public static void main(String[] args) {
        String str = "Programming";
        String rev = "";
        int vowel =0;
        int consonant =0;


        for(int i=str.length()-1; i>=0; i--){
            rev = rev +str.charAt(i);
            char ch = str.charAt(i);
            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'){
                vowel++;
            }else{
                consonant++;
            }
        }
        System.out.println("rev: "+ rev);
        System.out.println("Vowels: "+ vowel);
        System.out.println("consonant: "+ consonant);
    }
    
}
