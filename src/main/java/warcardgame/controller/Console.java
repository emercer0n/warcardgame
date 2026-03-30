package warcardgame.controller;

public class Console {
	
	public final static String SEPARATOR_LINE = "-------------------------------------------------------------";
	
	public static void message(String texte) {
		System.out.println(texte);
	}
	
	public static void title(String text) {
		Console.message(Console.SEPARATOR_LINE);
		Console.message(text);
		Console.message(Console.SEPARATOR_LINE);
	}
	
}
