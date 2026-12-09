import java.util.*;
class Main {
    static boolean isValid(String str){
        Stack<Character> st=new Stack<>();
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            if(ch=='('||ch=='{'||ch=='['){
                st.push(ch);
            } else if(ch==')'||ch=='}'||ch==']'){
                if(st.isEmpty()){
                    return false;
                }
                char top = st.pop();
                if ((ch==')'&&top!='(')||
                    (ch=='}'&&top!='{')||
                    (ch==']'&&top!='[')) {
                    return false;
                }
            }       
        }
        return st.isEmpty();
    }
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        String str=s.next();
        System.out.println(isValid(str)? "Valid" : "Invalid");
    }
}
