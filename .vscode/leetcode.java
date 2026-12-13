public class leetcode {
    public static boolean isAnagram(String s, String t) {
        int count = 0;
        for(int i =0; i < s.length(); i++) {
            for(int j= 0; j< t.length(); j++) {
                if(s.charAt(i) == t.charAt(j)) {
                   count++;
                   break;
                }
            }
        }
        System.out.println(count);
        if(count == t.length()) {
            return true;
        } else {
            return false;
        }
    }

    public static void main(String[] args) {
       String s = "anagram";
       String t = "nagaram";
       System.out.println(isAnagram( s, t));
    }
}
