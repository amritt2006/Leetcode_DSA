class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        ArrayList<Integer> list = new ArrayList<>();
        int n = matrix.length;
        int m = matrix[0].length;
        // boundaries define kar rahe hain
        int strow = 0;       // Starting row
        int endrow = n - 1;  // Ending row
        int stcol = 0;       // Starting column
        int endcol = m - 1; // Ending column
        // Jab tak rows aur columns ki boundaries valid hain
        while((strow <= endrow) && (stcol <= endcol)) {
            // LEFT TO RIGHT
            // Starting row ke saare elements print karenge
            for(int i = stcol; i <= endcol; i++) {
                list.add(matrix[strow][i]);
            }
            // Starting row complete ho gayi, ab next row par jayenge
            strow++;
            // TOP TO BOTTOM
            // Last column ke elements top se bottom tak traverse karenge
            for(int i = strow; i <= endrow; i++) {
                list.add(matrix[i][endcol]);
            }
            // Last column complete ho gaya, ab usse exclude karenge
            endcol--;
            // RIGHT TO LEFT
            // Check karenge ki bottom row abhi bachi hai ya nahi
            if(strow <= endrow) {
                // Last row ko right se left traverse karenge
                for(int i = endcol; i >= stcol; i--) {
                    list.add(matrix[endrow][i]);
                }
                // Bottom row complete ho gayi
                endrow--;
            }
            // BOTTOM TO TOP
            // Check karenge ki left column abhi bacha hai ya nahi
            if(stcol <= endcol) {
                // First column ko bottom se top traverse karenge
                for(int i = endrow; i >= strow; i--) {
                    list.add(matrix[i][stcol]);
                }
                // Left column complete ho gaya
                stcol++;
            }
        }
        // Final spiral order return karenge
        return list;
    }
}
