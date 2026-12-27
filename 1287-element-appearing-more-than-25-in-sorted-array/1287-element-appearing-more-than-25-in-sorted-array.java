class Solution {
    public int findSpecialInteger(int[] arr) {
        
        int count = 0;
        int num = arr[0];

        int []freq = new int[100001];
        for(int n : arr){
            freq[n]++;
        }

        for(int i=0; i<freq.length; i++){
            if(freq[i]>count){
                count = freq[i];
                num = i;
            }
        }
        return num;
    }
}