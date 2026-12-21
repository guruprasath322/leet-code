class Solution {
    public boolean canFinish(int num, int[][] prereq) {
        ArrayList<Integer>[] ar = new ArrayList[num];
        for(int i=0;i<num;i++){
            ar[i] = new ArrayList<>();
        }
        int indegree[] = new int[num];
            for(int[] list: prereq){
                int course = list[0];
                int req = list[1];
                ar[req].add(course);
                indegree[course]++;
            }
        Queue<Integer> q = new LinkedList<>();
        for(int i=0;i<num;i++){
            if(indegree[i] == 0) q.offer(i);
        }
        int count = 0;
        while(!q.isEmpty()){
            int removed = q.poll();
            count++;
            for(int i: ar[removed]){
                indegree[i]--;
                if(indegree[i]==0) q.offer(i);
            }
        }
        return count == num;
    }
}