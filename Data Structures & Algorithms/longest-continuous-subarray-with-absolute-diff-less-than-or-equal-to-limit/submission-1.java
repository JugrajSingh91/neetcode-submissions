class Solution {
    public int longestSubarray(int[] nums, int limit) {
        // Dequeue monotonic decreasing is same as monotonic decreasing stack
        // the pollEnd() of deque  is same as stack.poll()
        // pollFirst() of deque is not possible in stack as we cannot pooll the bottom of the stack
        // but the idea is that front of the deque or bottom of the stack would be the max value in a window
        // when either is used for monotonic decreasing elements

        // So we use 
        // one monotonicalluy decreasing deque
        // And another monotonically increasing deqeue 
        // When extending the window to right we update the end of the deque
        // When shrinking the window fro left, we check if the front of the deque needs to be trimmed 
        // of the left window element happens to tbe max of min in the current window
        // Otherwise we allow stale values in the deques as long as they are neither min nor max so
        // they dont affect the diff when comparing against limit
        Deque<Integer> decreasing = new ArrayDeque<>();
        Deque<Integer> increasing = new ArrayDeque<>();
        int l = 0; 
        int max = 0;
        for (int r = 0; r < nums.length; r++) {
            // add curr element to  both dqs
            int curr = nums[r];
            while(!decreasing.isEmpty() && decreasing.peekLast() < curr) decreasing.pollLast();
            decreasing.offerLast(curr);

            while(!increasing.isEmpty() && increasing.peekLast() > curr) increasing.pollLast();
            increasing.offerLast(curr);

            // fix window size until diff > limit
            while(decreasing.peekFirst() - increasing.peekFirst() > limit) {
                int leftElement = nums[l];
                if (decreasing.peekFirst() == leftElement) decreasing.pollFirst();
                if (increasing.peekFirst() == leftElement) increasing.pollFirst();
                l++;
            }
            max = Math.max(max, r-l+1);
        }
        return max;
    }
}