import java.util.*;
class Solution {
    public boolean containsDuplicate(int[] nums) {
        Set <Integer> st=new HashSet<>();
        for (int i:nums){
            st.add(i);
        }
        if(nums.length==st.size()){
            return false;
        }
        else{
            return true;
        }
    }
}