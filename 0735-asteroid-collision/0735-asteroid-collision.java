class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> st = new Stack<>();
        int n = asteroids.length;
        int i = 0;
        while (i < n) {
            // Stack empty hai toh asteroid push kar do
            if (st.isEmpty()) {
                st.push(asteroids[i]);
                i++;
            }
            // Collision tabhi hoga jab stack ka +ve aur current -ve ho
            else if (st.peek() > 0 && asteroids[i] < 0) {
                // Current asteroid ka absolute value
                int absVal = Math.abs(asteroids[i]);
                // Stack wala bada hai, current asteroid destroy
                if (st.peek() > absVal) {
                    i++;
                }
                // Current asteroid bada hai, stack wala destroy
                else if (st.peek() < absVal) {
                    st.pop();
                    // i++ nahi karenge, current dobara check hoga
                }
                // Dono equal hain, dono destroy
                else {
                    st.pop();
                    i++;
                }
            }
            // Collision nahi hoga, current asteroid push kar do
            else {
                st.push(asteroids[i]);
                i++;
            }
        }
        // Stack ke elements ko result array mein convert karo
        int[] res = new int[st.size()];
        // Stack se elements reverse order mein nikalte hain
        for (int j = res.length - 1; j >= 0; j--) {
            res[j] = st.pop();
        }
        return res;
    }
}
