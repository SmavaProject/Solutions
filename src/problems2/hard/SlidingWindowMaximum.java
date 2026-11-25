package problems2.hard;

public class SlidingWindowMaximum {

    //https://leetcode.com/problems/sliding-window-maximum/

    public int[] maxSlidingWindow(int[] nums, int k) {

        int[] res = new int[nums.length - k + 1];

        //store indexes
        java.util.ArrayDeque<Integer> q = new java.util.ArrayDeque<>();


        //all elements in the queue are in DESC order
        for (int j = 0; j< k; j++){
            while(!q.isEmpty() && nums[j]>=nums[q.peekLast()]){
                q.pollLast();
            }
            q.offerLast(j);
        }

        res[0] = nums[q.peekFirst()];


        for (int i = k; i< nums.length ; i++){
            //check weather the first element of the queue is outside of the window
            //if yes, remove it
            if(!q.isEmpty() && q.peekFirst() <= (i -k)){
                q.pollFirst();
            }
            //check weather the last element is smaller than the ccurrent i-th element
            //if yes, remove it. we always keep elements in the queue in DESC order so that
            // the max element is the first one
            while(!q.isEmpty() && nums[i]>nums[q.peekLast()]){
                q.pollLast();
            }
            q.offerLast(i);
            res[i-k+1] = nums[q.peekFirst()]; //<<<-------
        }

        return res;
    }

}
