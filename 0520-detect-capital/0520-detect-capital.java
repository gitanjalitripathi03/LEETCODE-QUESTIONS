class Solution {
    public boolean detectCapitalUse(String word) {
        
        String s1 = word.toUpperCase();
        String s2 = word.toLowerCase();
        String s3 = "" +s1.charAt(0)+s2.substring(1, s2.length());
        return (word.equals(s1) || word.equals(s2) ||word.equals(s3));
    }
}