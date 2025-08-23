package leetcode;
public class LengthOfLastWord {
    public int wordsLength(String s) {
        String words[] = s.split(" ");
        String lastWord = words[words.length - 1];
        int length = lastWord.length();
        return length;
    }

    public static void main(String[] args) {
        LengthOfLastWord lengthOfLastWord = new LengthOfLastWord();

        String s1 = "Hello World";
        System.out.println("Input: \"" + s1 + "\" → Last word length: " + lengthOfLastWord.wordsLength(s1));


        String s2 = "   fly me   to   the moon  ";
        System.out.println("Input: \"" + s2 + "\" → Last word length: " + lengthOfLastWord.wordsLength(s2));


        String s3 = "luffy is still joyboy";
        System.out.println("Input: \"" + s3 + "\" → Last word length: " + lengthOfLastWord.wordsLength(s3));
    }
}
