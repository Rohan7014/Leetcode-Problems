class Solution {
    public int secondHighest(String s) {
        if( s == null || s.length() < 2 ){
            return -1;
        }
        char[] ch = s.toCharArray();
        int first = -1 , second = -1;
        for(char c : ch){
            if( c >= '0' && c <= '9'){
                int num = c - '0';
                if(num > first ){
                    second = first;
                    first = num;
                }
                else if(num < first && num > second){
                    second = num;
                }
            }
        }
        return second;
    }
}