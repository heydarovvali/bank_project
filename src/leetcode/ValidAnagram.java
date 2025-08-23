package leetcode;

public class ValidAnagram {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()){
            return false;
        }
        int[] count = new int[26];
        for(int i = 0;i< s.length();i++){
            char ch = s.charAt(i);
            count[ch - 'a']++;
        }
        for(int i =0;i < t.length();i++){
            char ch = t.charAt(i);
            count[ch - 'a']--;
        }
        for(int i = 0; i < count.length; i++){
            if(count[i]>0){
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        ValidAnagram va = new ValidAnagram();
        String s1 = "anagram";
        String t1 = "nagaram";
        System.out.println(s1 + " və " + t1 + " anagramdır? " + va.isAnagram(s1, t1));

        String s2 = "rat";
        String t2 = "car";
        System.out.println(s2 + " və " + t2 + " anagramdır? " + va.isAnagram(s2, t2));

        String s3 = "listen";
        String t3 = "silent";
        System.out.println(s3 + " və " + t3 + " anagramdır? " + va.isAnagram(s3, t3));
    }
    }

