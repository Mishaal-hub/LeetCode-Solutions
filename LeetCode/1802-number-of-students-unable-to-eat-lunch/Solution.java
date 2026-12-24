class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        Queue<Integer> q=new LinkedList<>();
        for(int i=0;i<students.length;i++){
            q.add(students[i]);
        }
        int c=0;
        int i=0;
        while(!q.isEmpty()&&c<q.size()){
            if(q.peek()==sandwiches[i]){
                q.poll();
                c=0;
                i++;
            }
            else{
                 q.offer(q.poll());
                 c++;
            }
        }
        return q.size();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna