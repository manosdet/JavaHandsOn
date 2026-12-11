package JavaDsa;

public class removeWhiteSpaces {
public static void main(String [] args) {
	String str = " can you reme white spaces from string ";
	String strdigit = "ihave3652$^$#digits";
	str = str.replaceAll("\\s+" , "");
	String stringwithoutdigit = strdigit.replaceAll("\\d+" , "");
	String stringwithoutdigitanspecial = strdigit.replaceAll("[^a-zA-Z]" , "");
	System.out.println(str);
	System.out.println(stringwithoutdigit);
	System.out.println(stringwithoutdigitanspecial);
}
}
