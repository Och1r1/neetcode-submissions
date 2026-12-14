class Solution {

    public static String encode(List<String> strs) {
        String decoded_word = "";
        for(String str: strs){
            decoded_word += str.length() + "#" + str;
        }
        return decoded_word;
    }

    public static List<String> decode(String str) {
        ArrayList<String> result = new ArrayList<>();
        int i = 0;
        while(i < str.length()){
            int j = i;
            while(str.charAt(j) != '#'){
                j++;
            }
            int length = Integer.parseInt(str.substring(i, j));
            j++;
            String word = str.substring(j, j+length);
            result.add(word);

            i = j + length;
        }

        return result;
    }
}

