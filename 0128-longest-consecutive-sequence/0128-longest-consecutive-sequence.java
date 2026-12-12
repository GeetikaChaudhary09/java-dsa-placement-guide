class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        int len=0;
        for(int num: nums){
            set.add(num);
        }
        for(int num: set){
            if(!set.contains(num-1)){
                int curr = num;
                int count = 1;
                while(set.contains(curr+1)){
                    curr++;
                    count++;
                }
                len=Math.max(len,count);
            }
        }
        return len;
    }
}