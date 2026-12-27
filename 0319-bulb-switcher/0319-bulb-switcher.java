class Solution {
    public int bulbSwitch(int n) {

        // int []arr = new int[n];
        // for(int i=0; i<n; i++){
        //     arr[i] = 1;
        // }

        // int count = n;
        // for(int i=2; i<=n; i++){
        //     for(int j=i-1; j<n; j=j+i){
        //         if(arr[j]==1){
        //             arr[j] = -1;
        //             count -= 1;
        //         }else{
        //             arr[j] = 1;
        //             count += 1;
        //         }
        //     }
        // }

        // return count;

        // int sum = 0;
        // for(int i=2; i<=n; i++){
        //     sum += (n/i);
        // }
        // return n-sum;
        return (int)Math.sqrt(n);
    }
}