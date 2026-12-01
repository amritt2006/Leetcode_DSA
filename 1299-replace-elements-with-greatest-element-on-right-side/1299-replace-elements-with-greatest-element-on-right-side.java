class Solution {
    public int[] replaceElements(int[] arr) {
        int n = arr.length;
        int rmax = -1;
        for(int i = n-1; i >= 0; i--) {
            int curr = arr[i]; // Current element save karo
            arr[i] = rmax;     // Right maximum se replace karo
            rmax = Math.max(rmax, curr); // Maximum update karo
        }
        return arr;
    }
}
