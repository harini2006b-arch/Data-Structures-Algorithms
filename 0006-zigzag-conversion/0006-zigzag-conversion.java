class Solution {
    public String convert(String s, int numRows) {
        if(numRows==1 || numRows>=s.length()) return s;
        StringBuilder[] sb=new StringBuilder[numRows];
        for(int i=0;i<numRows;i++){
            sb[i]=new StringBuilder();
        }
        int row=0;
        boolean downgoing=false;
        for(char c:s.toCharArray()){
            sb[row].append(c);
            if(row==0 || row==numRows-1){
                downgoing=!downgoing;
            }
            row+=downgoing?1:-1;
        }
        StringBuilder result=new StringBuilder();
        for(StringBuilder r:sb){
            result.append(r);
        }
        return result.toString();
        
        
    }
}