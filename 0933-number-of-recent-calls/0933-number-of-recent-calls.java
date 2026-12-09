class RecentCounter {
     // 1. Queue initialize ki requests ko store karne ke liye
    private Queue<Integer> queue;

    public RecentCounter() {
        // Constructor mein LinkedList ka use karke queue ko create kiya
        this.queue = new LinkedList<>();
    }
    
    public int ping(int t) {
        // 2. Naye request ke time 't' ko hamesha queue ke peeche add karo
        queue.add(t);
        
        // 3. Jo requests 3000ms se purani ho chuki hain (t - 3000 se choti hain),
        // unhe queue ke aage se nikaalte (poll) jao.
        while (!queue.isEmpty() && queue.peek() < (t - 3000)) {
            queue.poll(); 
        }
        
        // 4. Ab queue mein sirf wahi elements bache hain jo range mein hain.
        // Unka count (size) hi hamara answer hai.
        return queue.size();
    }
}
/**
 * Your RecentCounter object will be instantiated and called as such:
 * RecentCounter obj = new RecentCounter();
 * int param_1 = obj.ping(t);
 */