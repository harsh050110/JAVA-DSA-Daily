public class P89 {
    public static void main(String[] args) {
        int vowel =0;
        int consonant =0;
        String str = "Programming";
        String rev = "";
        for(int i=str.length()-1; i>=0; i--){
            rev = rev+str.charAt(i);
            char ch = str.charAt(i);
            ch = Character.toLowerCase(ch);

            if(ch=='a'|| ch=='e'||ch=='i'||ch=='o'||ch=='u'){
                vowel++;
            } else if(Character.isLetter(ch)) {
                consonant++;
            }
        }
        System.out.println("Vowel: "+vowel);
        System.out.println("Consonant: "+consonant);
        System.out.println("rev: "+rev);

    }
    
}
