class Solution {
    public String simplifyPath(String path) {
        String []ans=path.split("/");
        Stack<String> st=new Stack<>();
       for(String i:ans){
        if(i.equals("")||i.equals(".")){
            continue;
        }
        else if(i.equals("..")){
            if(!st.isEmpty()){
                st.pop();
            }
        }
        else{
            st.push(i);
        }
       }
       StringBuilder res=new StringBuilder();
       for (String a:st){
        res.append("/");
        res.append(a);
       }
       if(res.length()==0){
        res.append("/");
       }
       return res.toString();
    }
}