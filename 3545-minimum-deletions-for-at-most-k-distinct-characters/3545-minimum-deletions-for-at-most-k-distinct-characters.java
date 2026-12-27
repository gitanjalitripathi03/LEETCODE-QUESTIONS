class Solution {
    public int minDeletion(String s, int k) {
        
        int []freq = new int[26];
        for(char ch : s.toCharArray()){
            freq[ch-'a']++;
        }

        Arrays.sort(freq);
        int count = 0;
        for(int i=0; i<26-k; i++){
            count += freq[i];
        }

        return count;
    }
}