class Solution {
    public int minChanges(String s) {
        int count = 0;
        for(int i = 0 ; i < s.length() - 1 ; i+=2){
            char curr = s.charAt(i);
            char next = s.charAt(i + 1);
            if(curr != next){
                count++;
            }
        }
        return count;
    }
}
