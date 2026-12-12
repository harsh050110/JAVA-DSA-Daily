public class P155 {
    public static void main(String[] args) {
        String str = "Education";
        int vowel =0;
        int consonant =0;

        for(int i =0; i<str.length(); i++){
            char ch = str.charAt(i);
             ch = Character.toUpperCase(ch);
            if(ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U'){
                vowel++;
            }else{
                consonant++;
            }
        }
        System.out.println(vowel);
        System.out.println(consonant);
    }
    
}
