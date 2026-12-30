class Solution {
    public int compress(char[] chars) {
        int ind=0;
        int count=1;
        for(int i=1;i<chars.length;i++){
            if(chars[i]==chars[i-1]){
                count++;
            }else{
                chars[ind++]=chars[i-1];
                if(count>1){
                    for(char ch:String.valueOf(count).toCharArray()){
                        chars[ind++]=ch;
                    }
                }
                count=1;
            }
        }
        chars[ind++]=chars[chars.length-1];
        if(count>1){
            for(char ch:String.valueOf(count).toCharArray()){
                chars[ind++]=ch;
            }
        }
        return ind;
    }
}