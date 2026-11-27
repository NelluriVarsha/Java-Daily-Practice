import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        String str=s.next();
        HashMap<Character,Integer> hm=new HashMap<>();
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i); 
            if(hm.containsKey(ch)){
                hm.put(ch, hm.get(ch)+1);
            }
            else {
                hm.put(ch, 1);
            }
        }
        int maxCount=0;
        char maxCharacter=' ';
        for(int i=0;i<str.length();i++) {
            char ch=str.charAt(i);
            if(hm.get(ch)>maxCount){
                maxCount = hm.get(ch);
                maxCharacter = ch;
            } 
        }
        System.out.println(maxCharacter+": "+maxCount);
    }
}
