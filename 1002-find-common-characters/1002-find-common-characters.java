class Solution {
    public List<String> commonChars(String[] words) {
        HashMap<Character, Integer> map1 = new HashMap<>();
        List<String> ans = new ArrayList<>();
        for (char c : words[0].toCharArray())
            map1.put(c, map1.getOrDefault(c, 0) + 1);
        for (int i = 1; i < words.length; i++) {
            HashMap<Character, Integer> map2 = new HashMap<>();
            for (char c : words[i].toCharArray()) {
                if (map1.containsKey(c)) {
                    map2.put(c, map2.getOrDefault(c, 0) + 1);
                    map1.put(c, map1.get(c) - 1);
                    if (map1.get(c) == 0)
                        map1.remove(c);
                }
            }
            map1 = map2;
        }
        for (Map.Entry<Character, Integer> entry : map1.entrySet()) {
            for (int i = 0; i < entry.getValue(); i++)
                ans.add(String.valueOf(entry.getKey()));
        }
        return ans;
    }
}