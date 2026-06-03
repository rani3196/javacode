package basics.programs;

public class Stringpractice_2 {

	public static void main(String[] args) {
		String a ="Automa tion90";
		String b ="testing ";
		
		System.out.println(a.toLowerCase());
		System.out.println(a.toUpperCase());
		System.out.println(a.equals("Testing"));
		System.out.println(a.equalsIgnoreCase("automation"));
		System.out.println(a.contains("o"));
		System.out.println(b.trim());
		System.out.println(a.indexOf("t"));
		System.out.println(a.isEmpty());
		System.out.println(a.substring(5));
		System.out.println(a.replace("o", "z"));
		System.out.println(a.replace(a, b));
		System.out.println("Replace all");
		System.out.println(a.replaceAll("[\\s]", "X"));
		
		
		
		
		
		
		
	}

}
