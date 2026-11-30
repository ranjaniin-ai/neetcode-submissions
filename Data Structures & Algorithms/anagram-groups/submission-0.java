class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> resultMap = new HashMap<>();

        for(String str: strs){
            char[] sortedArray = str.toCharArray();
            Arrays.sort(sortedArray);
            String sorted = new String(sortedArray);
           
            resultMap.computeIfAbsent(sorted, k->new ArrayList<>()).add(str);
        }
        
        return new ArrayList<>(resultMap.values());
    }
}
