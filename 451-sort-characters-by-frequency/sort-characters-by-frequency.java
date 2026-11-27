class Solution {
    public String frequencySort(String s) {
        HashMap<Character,Integer>map=new HashMap<>();
        for(int i=0;i<s.length();i++){
            map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
        }
        ArrayList<Character>li=new ArrayList<>(map.keySet());
        for(int i=0;i<li.size();i++){
            for(int j=i+1;j<li.size();j++){
                if(map.get(li.get(i))<map.get(li.get(j))){
                    char temp=li.get(i);
                    li.set(i,li.get(j));
                    li.set(j,temp);
                }
            }
        }
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<li.size();i++){
            char c=li.get(i);
            for(int j=0;j<map.get(c);j++){
                sb.append(c);
                
            }
        }
        return sb.toString();
    }
}