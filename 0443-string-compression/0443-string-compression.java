class Solution {
    public int compress(char[] chars) {
        
        int index=0;
        int i=0;
        while(i<chars.length){
            char c=chars[i];
            int count=0;
            while(i<chars.length && chars[i]==c){
                i++;
                count++;

            }

            chars[index++]=c;
            if(count>1){
                String s=String.valueOf(count);
                for(char digit:s.toCharArray()){
                    chars[index++]=digit;
                }
            }
        }
        return index;
        
    }
}