class Solution {
    public int secondHighest(String s) {
        int first=-1,sec=-1;
        for(char c:s.toCharArray()){
            if(Character.isDigit(c)){
                int num=c-'0';
                if(num>first){
                    sec=first;
                    first=num;
                }else if (num>sec &&num<first){
                    sec=num;
                }
            }
        }
    return sec;   
    }
}