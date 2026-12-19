class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder();

        for(int i = 0; i < words.length; i++){
            sb.append(words[i]);

            if(s.length() == sb.length()){
                return s.equals(sb.toString());
            }
            if(sb.length() > s.length()){
                return false;
            }
        }
        return false; 
    }
}