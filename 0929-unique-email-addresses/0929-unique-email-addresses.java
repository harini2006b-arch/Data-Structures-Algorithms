class Solution {
    public int numUniqueEmails(String[] emails) {
        HashSet<String>set=new HashSet<>();
        for(String email:emails){
            StringBuilder sb=new StringBuilder();
            for(int i=0;i<email.length();i++){
                char c=email.charAt(i);
                if(c=='@'){
                    sb.append(email.substring(i));
                    break;
                }
                if(c=='+'){
                    while(email.charAt(i)!='@'){
                        i++;
                    }
                    sb.append(email.substring(i));
                    break;
                }
                if(c!='.'){
                    sb.append(c);
                }
            }
            set.add(sb.toString());
        }
        return set.size();

        
    }
}