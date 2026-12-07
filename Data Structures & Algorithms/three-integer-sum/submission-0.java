class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        HashSet<List<Integer>> hset=new HashSet<>();
        int n=nums.length;
        int i=0;
        while(i<n-2){
             int j=i+1;
             int k=n-1;
            while(j<k){
           int sum=nums[i]+nums[j]+nums[k];
           if(sum>0){
             k--;
           }
           else if(sum<0){
            j++;
           }
           else{
            List<Integer> ls=new ArrayList<>();
             ls.add(nums[i]);
             ls.add(nums[j]);
             ls.add(nums[k]);
             hset.add(ls);
             if(j<k) j++;
             if(k>j) k--;
           }
        }
        i++;
        
    }
     return new ArrayList<>(hset);
    }
}

