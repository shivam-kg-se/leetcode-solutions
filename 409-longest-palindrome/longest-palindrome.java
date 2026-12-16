class Solution {
    public int longestPalindrome(String s) {
        Map<Character,Integer> map = new HashMap<>();
        int ans =0;
        boolean hasOdd = false;
        if(s.length()==1){
            return 1;
        }
        for(char ch :s.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
       for(int count : map.values()){
        if(count%2==0){
            ans+=count;
        }
        else{
            ans+=count-1;
            hasOdd=true;
        }
       }
       if(hasOdd){
        ans++;
       }
        return ans;
    }
}