class Solution {
    public int scoreOfString(String s) {

        int n = s.length()-1;

        int sum = 0;

        for(int i = 0; i<n; i++){
            int diff = Math.abs(s.charAt(i) - s.charAt(i+1));
            sum = sum + diff;
        }

        return sum;
        
    }
}