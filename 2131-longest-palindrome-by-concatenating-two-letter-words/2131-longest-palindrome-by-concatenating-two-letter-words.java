
class Solution {
    public int longestPalindrome(String[] words) {

        HashMap<String, Integer> map = new HashMap<>();

        int n =words.length;
 for(int i = 0; i < n; i++) {
    map.put(words[i], map.getOrDefault(words[i], 0) + 1);
        }

        int ans =0;
 boolean middle = false;

        for(int j = 0; j < n; j++) {

            String str = words[j];
            String rev = "";

            for(int i = 0; i < 2; i++) {
                rev = str.charAt(i) + rev;
            }

            if(map.getOrDefault(str, 0) > 0) {

                if(rev.equals(str)) {
 if(map.get(str) >= 2) {
                        ans += 4;
                        map.put(str, map.get(str) - 2);
                    }
                    else {
                        if(!middle) {
                            ans += 2;
                            middle = true;
                        }
                        map.remove(str); }

                }
                else if(map.getOrDefault(rev, 0) > 0) {
                     ans += 4;
                    map.put(str, map.get(str) - 1);
                    map.put(rev, map.get(rev) - 1);

                    if(map.get(str) == 0) {
                        map.remove(str);
                    }
 if(map.containsKey(rev) && map.get(rev) == 0) {
                        map.remove(rev);
                    }
                }
            }
        }

        return ans;
    }
}
