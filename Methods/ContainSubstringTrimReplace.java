package Methods;

public class ContainSubstringTrimReplace {
		public static void main(String[] args) {
			String st1="    I love Pizza.";
			System.out.println(st1.contains("love"));
			System.out.println(st1.contains("don't"));
			System.out.println(st1.substring(16));
		    System.out.println(st1.trim());
		    System.out.println(st1);
		    System.out.println(st1.replace("love","hate"));
		    System.out.println(st1.replace('a','o'));
		    System.out.println(st1.replaceAll("[a,e,i,o,u]","*"));
		    
		}
	}

