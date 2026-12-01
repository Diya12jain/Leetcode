class Solution {
    public String[] findWords(String[] words) {
        String[] row={"qwertyuiop","asdfghjkl","zxcvbnm"};
        int k=0;
        String[] ans=new String[words.length];
        for(int i=0 ; i<words.length ; i++){
            String word=words[i].toLowerCase();
            int r=-1;
            if(row[0].indexOf(word.charAt(0))!=-1) r=0;
            else if(row[1].indexOf(word.charAt(0))!=-1) r=1;
            else r=2;
            boolean valid=true;
            for(int j=1 ; j<word.length() ; j++){
                if(row[r].indexOf(word.charAt(j))==-1){
                    valid=false;
                    break;
                }
            }
            if(valid){
                ans[k++]=words[i];
            }
        }
        
        String[] res=new String[k];
        for(int i=0 ; i<k ; i++){
            res[i]=ans[i];
        }
        return res;
    }
}