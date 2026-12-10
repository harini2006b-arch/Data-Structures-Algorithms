class Solution {
    public int compareVersion(String version1, String version2) {
        String[] a=version1.split("\\.");
        String[] b=version2.split("\\.");
        int i=0;
        while(i<a.length || i<b.length){
            int x=i<a.length ? Integer.parseInt(a[i]):0;
            int y=i<b.length ? Integer.parseInt(b[i]):0;
            if(x>y){
                return 1;
            }
            if(x<y){
                return -1;
            }
            i++;
        }
        return 0;

        
    }
}