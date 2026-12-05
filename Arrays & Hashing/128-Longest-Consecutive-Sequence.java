// https://leetcode.com/problems/longest-consecutive-sequence/description/

// Using set and O(1) retrieval of set to solve it in O(n)
class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> numSet = new HashSet<>();
        
        for(int num: nums) {
            numSet.add(num);
        }
        int longest = 0;

        for(int num: numSet) {
            if(!numSet.contains(num-1)) {
                int length = 1;

                while(numSet.contains(num+length)){
                    length++;
                }

                longest = Math.max(longest, length);
            }
        }

        return longest;
    }
}

// We can solve it O(nlogn). By sorting array and looking for previous (-1) number and increasing count accordingly. 
