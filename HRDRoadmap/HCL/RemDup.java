import java.util.HashSet;

public class RemDup {
    public static String RemDup(String str){
        HashSet<Character> set = new HashSet<>();
        char[] ch = str.toCharArray();
        String s = "";

        for(char c : ch){
            if(!set.contains(c)){ s+=c;}
            set.add(c);
        }

        return s;
    }
    public static void main(String [] args){
        // String str = "programming";
        // String str = "hcltech";
        String str = "";
        System.out.println(RemDup(str));
    }
}
