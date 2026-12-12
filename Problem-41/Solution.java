class Solution {
    public int firstMissingPositive(int[] nums) {
        int[] newnum = Arrays.stream(nums).filter(n -> n > 0).toArray();

        Arrays.sort(newnum);

        int na = 1;
        for(int i = 0; i < newnum.length; i++){
            if(newnum[i] == na){
                na++;
            } else {
                if(newnum[i] > na){
                    return na;
                }
            }
        }
        return na;
    }
}
