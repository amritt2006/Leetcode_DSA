class Solution {
    public int[] replaceElements(int[] arr) {
        int n = arr.length;
        int result [] = new int[n];
        int rmax = arr[n-1];
        result[n-1] = -1;
        for(int i = n-2; i>=0; i--){
            result[i] = rmax;
            if(arr[i]>rmax){
                rmax = arr[i];
            }
        }
        return result;
    }
}
