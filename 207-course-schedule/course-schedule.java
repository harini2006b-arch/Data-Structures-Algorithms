class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> graph=new ArrayList<>();
        for(int i=0;i<numCourses;i++){
            graph.add(new ArrayList<>());
        }
        int[] inDegree=new int[numCourses];
        for(int[] pre:prerequisites){
            int course=pre[0];
            int prerequisite=pre[1];
            graph.get(prerequisite).add(course);
            inDegree[course]++;
        }
        Queue<Integer>queue=new LinkedList<>();
        for(int i=0;i<numCourses;i++){
            if(inDegree[i]==0){
                queue.add(i);
            }
        }
        int completed=0;
        while(!queue.isEmpty()){
            int current=queue.poll();
            completed++;
            for(int next:graph.get(current)){
                inDegree[next]--;
                if(inDegree[next]==0){
                    queue.add(next);
                }
            }
        }
        return completed==numCourses;
    }
}