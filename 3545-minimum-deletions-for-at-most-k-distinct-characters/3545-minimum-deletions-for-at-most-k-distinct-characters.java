class Solution {
    public int minDeletion(String s, int k) {
        
        HashMap<Character, Integer> map = new HashMap<>();
        for(int i= 0; i < s.length(); i++){
            char c = s.charAt(i);
            map.put(c, map.getOrDefault(c,0)+1);
        }
        if(map.size() <= k){
            return 0;
        }
        ArrayList<Integer> list = new ArrayList<>(map.values());
        Collections.sort(list);
        int deletion = 0;
        int remove = map.size()-k;
        for(int i = 0; i < remove; i++){
            deletion += list.get(i);
        }return deletion;
    }
}