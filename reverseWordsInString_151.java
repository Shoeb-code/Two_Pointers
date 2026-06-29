package Two_pointers;

public class reverseWordsInString_151 {
    public static void main(String[] args) {
        String s = "the sky is blue";
        String ans=reverseStringUsingSplit(s);
    }
    public String reverseWordUsingPointer(String s){
        int i=s.length()-1;
        int j=s.length();
        String ans="";
        while(i>=0){
            if(s.charAt(i) ==' '){
                if(i+1<j){
                    ans+=s.substring(i+1,j)+" ";
                }
                j=i;
            }
            i--;
        }
        if (0 < j) ans += s.substring(0, j);
        return ans.trim();
    }
    public static String reverseStringUsingSplit(String s) {

        String[] ss = s.trim().split("\\s+");

        StringBuilder ans = new StringBuilder();

        for (int i = ss.length - 1; i >= 0; i--) {
            ans.append(ss[i]);

            if (i != 0) {
                ans.append(" ");
            }
        }

        return ans.toString();
    }
}
