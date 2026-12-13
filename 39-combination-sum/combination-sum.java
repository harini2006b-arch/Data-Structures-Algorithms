
class Solution {
    public List<List<Integer>> combinationSum(int[] c, int t) {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(c);
        back(c,t,0,new ArrayList<>(),res);
        return res;
    }

    private void back(int[] c,int t,int start,List<Integer> curr, List<List<Integer>> res) {

        if (t == 0) {
            res.add(new ArrayList<>(curr));
            return;
        }

        for (int i = start; i < c.length; i++) {
            if (c[i] > t) {
                break;
            }
            curr.add(c[i]);
            back(c,t - c[i],i,curr,res);
            curr.remove(curr.size() - 1);
        }
    }
}
