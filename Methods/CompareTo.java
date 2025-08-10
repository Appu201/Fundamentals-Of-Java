package Methods;

public class CompareTo {
	public static void main(String[] args){
		String st1="appu";
		String res="appu";
		String ret="appuhehe";
		String reu="awxuhehe";		
		System.out.println(st1.compareTo(res));
		System.out.println(st1.compareTo(ret));//negative length
		System.out.println(ret.compareTo(st1));//positive length
		System.out.println(ret.compareTo(reu));//difference in ascii(first difference)
		
	}

}
//ascii difference
//length
//return 0