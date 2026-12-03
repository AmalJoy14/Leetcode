class Solution {
    public int uniqueMorseRepresentations(String[] words) {
        Set<String> set = new HashSet<>();
        String[] arr = new String[]{".-","-...","-.-.","-..",".","..-.","--.","....","..",".---","-.-",".-..","--","-.","---",".--.","--.-",".-.","...","-","..-","...-",".--","-..-","-.--","--.."};
        for(String s : words){
            StringBuilder sb = new StringBuilder();
            for(int i = 0 ; i < s.length() ; i++){
                char ch = s.charAt(i);
                sb.append(arr[ch - 'a']);
            }
            set.add(String.valueOf(sb));
        }
        return set.size();
    }
}
