class Solution {
    public int majorityElement(int[] nums) {
       int majority = 0;
       int count = 0;

       for(int current : nums)  {
        if(count==0){
            majority=current;
        }if(current==majority){
            count++;
        }else{
            count--;
        }
       }
       return majority;
    }
}