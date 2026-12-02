class Solution {
    public int countPairs(int[] deliciousness) {
        int mod=1_000_000_007;
        Map<Integer,Integer> map=new HashMap<>();
        long cnt=0;
        for(int num: deliciousness){
            int power =1;
            for(int i=0;i<=21;i++){
                int target=power-num;
                if(map.containsKey(target)){
                    cnt=(cnt+map.get(target))%mod;

                }
                power<<=1;
            }
            map.put(num,map.getOrDefault(num,0)+1);
        }
        return (int) cnt;
    }
}