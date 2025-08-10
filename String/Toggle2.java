package String;
public class Toggle2 {
    public static void main(String[] args) {
        String st1="Dhivya is a dOnKeY";
        char ch;
        String res=" ";
        for(int i=0;i<st1.length();i++) {
            ch=st1.charAt(i);
            if(ch>='a'&&ch<='z') {
                ch=(char)(ch-32);
            }
            else if(ch>='A'&& ch<='Z') {
                ch=(char)(ch+32);
            }
            res+=ch;
            }
        System.out.println(res);
    }

}