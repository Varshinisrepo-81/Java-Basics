package main;

public class string_methods {
	public static void main(String[] args) {
		String str="Monica";
		String str1=" Belucci";
		System.out.println(str.length());
		System.out.println(str.charAt(2));
		System.out.println(str.substring(1,3));
		System.out.println(str.equals("MoniKa"));
		System.out.println(str.equalsIgnoreCase("monika"));
		System.out.println(str.toUpperCase());
		System.out.println(str.toLowerCase());
		System.out.println(str1.trim());
		System.out.println(str.replace(str1,str));
		System.out.println(str.endsWith(str1));
		System.out.println(str.indexOf('i'));
		System.out.println(str1.lastIndexOf('c'));
		System.out.println(str.isEmpty());
		System.out.println(str.concat(str1));
		System.out.println(str.split(str1));
		System.out.println(str.toCharArray());
		System.out.println(str.compareTo(str1));
		System.out.println(str.contains(str1));
		System.out.println(str.startsWith(str1));
		
		
	}

}
