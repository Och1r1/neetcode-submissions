class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int s1Length = s1.length();
        int s2Length = s2.length();

        if(s2Length < s1Length || s2Length == 0){
            return false;
        }
        if(s1Length == 0){
            return true;
        }
        
        int[] ls1 = new int[26];
        int[] ls2 = new int[26];

        for(int i = 0; i < s1Length; i++){
            ls1[s1.charAt(i) - 'a']++;
            ls2[s2.charAt(i) - 'a']++;
        }

        for(int k = s1Length; k < s2Length; k++){
            if(Arrays.equals(ls1, ls2)){
                return true;
            }

            ls2[s2.charAt(k - s1Length) - 'a']--;
            ls2[s2.charAt(k) - 'a']++;
        }

        if(Arrays.equals(ls1, ls2)){
            return true;
        } else{
            return false;
        }
    }
}
