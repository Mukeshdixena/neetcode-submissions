class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()){
            return false;
        }
        int [] freq = new int[26];
        int n = s.length();
        for(int i = 0; i < n; i++){
            int idx = s.charAt(i) - 'a';
            freq[idx]++;
        }
        for(int j = 0; j < n; j++){
            int idx = t.charAt(j) - 'a';
            freq[idx]--;
        }
        for(int i = 0; i < 26; i++){
            if(freq[i] != 0){
                return false;
            }
        }
        return true;
    }
}
