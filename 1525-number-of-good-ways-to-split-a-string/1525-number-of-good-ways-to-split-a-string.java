class Solution {
    public int numSplits(String s) {
        HashMap<Character,Integer> mapl = new HashMap<>();
        HashMap<Character,Integer> mapr = new HashMap<>();
        int count = 0;
        int n = s.length();
        // pehele saare characters right map mein insert karna hai 
        for(int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            if(mapr.containsKey(ch)) {
                mapr.put(ch, mapr.get(ch) + 1);
            }
            else {
                mapr.put(ch, 1);
            }
        }
        // Left aur right map me comapare karne ke liye 
        for(int i = 0; i < n-1; i++) {
            char ch = s.charAt(i);
            // Left map mein character add karo
            if(mapl.containsKey(ch)) {
                mapl.put(ch, mapl.get(ch) + 1);
            }
            else {
                mapl.put(ch, 1);
            }
            // Right map se character remove/decrease karo
            if(mapr.get(ch) == 1) {
                mapr.remove(ch);
            }
            else {
                mapr.put(ch, mapr.get(ch) - 1);
            }
            // Distinct characters compare karo
            if(mapl.size() == mapr.size()) {
                count++;
            }
        }
        return count;
    }
}
