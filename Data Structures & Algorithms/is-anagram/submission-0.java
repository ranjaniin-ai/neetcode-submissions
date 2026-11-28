class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length())
            return false;
        
        char[] src = s.toCharArray();
        Arrays.sort(src);

        char[] target = t.toCharArray();
        Arrays.sort(target);

        for(int i=0;i<s.length();i++){
            if(src[i]!=target[i])
                return false;
        }
        return true;
    }
}
