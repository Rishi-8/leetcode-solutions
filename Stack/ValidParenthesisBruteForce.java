class Solution {
    public boolean isValid(String s) {
        while(true){
            if(s.contains("{}")){
                s.replace("{}","");
            } 
            else if(s.contains("()")){
                s.replace("()","");
            }     
            else if(s.contains("[]")){
                s.replace("[]","");
            }
            else{
                return s.isEmpty();
            }
        }
    }
}