package String;

public class Toggle {
    public static void main(String[] args) {
        String st1="Dhivya";
        int n=st1.length();
        for(int i=0;i<n;i++) {
            int ch=st1.charAt(i);
            if(ch>='a'&&ch<='z') {
                System.out.print((char)(ch-32));
            } 
            else{
                System.out.print((char)(ch+32));
            }
        }
    }
}
