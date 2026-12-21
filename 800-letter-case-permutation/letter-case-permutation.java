class Solution {
    public List<String> letterCasePermutation(String s) {
        List<String>list=new ArrayList<>();
        list.add("");

        for(char c:s.toCharArray()){
            int size=list.size();
            for(int i=0;i<size;i++){
                String str=list.remove(0);
                if(Character.isLetter(c)){
                    list.add(str+Character.toLowerCase(c));
                    list.add(str+Character.toUpperCase(c));
                }
                else{
                    list.add(str+c);
                }
            }
        }
        return list;
    }
}