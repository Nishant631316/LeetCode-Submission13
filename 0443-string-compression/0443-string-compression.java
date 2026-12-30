class Solution {
    public int compress(char[] chars) {
        int idx = 0;
        for(char i=0; i<chars.length; i++){
            char ch = chars[i];
            int count = 0;

            while(i < chars.length && chars[i] == ch){
                count++;
                i++;
            }

            if(count == 1){
                chars[idx++] = ch;
            }
            else{
                chars[idx++] = ch;
                String str = Integer.toString(count);
                for(char digit: str.toCharArray()){
                    chars[idx++] = digit;
                }
            }
             i--;
        }
        return idx;
    }
}