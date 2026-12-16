package string16_12_2026;

import java.util.Scanner;

public class String_Task {

	private static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {

		System.out.println("Enter a string:- ");
		String ss = sc.nextLine();
		System.out.println();
		System.out.println("Display Original String- ");
		System.out.println(ss);
		System.out.println();

		String_Task st = new String_Task();
		st.pattern(ss);
		st.reverseWords(ss);
		st.reverseSentence(ss);
		st.removeSpaces(ss);
		st.removeSpecialSymbol(ss);

	}

	public void pattern(String ss) {

		StringBuilder sb = new StringBuilder();
		for (int i = 0; i < ss.length(); i++) {
			char ch = ss.charAt(i);
			if (i == 0 || ss.charAt(i - 1) == ' ') {
				ch = Character.toUpperCase(ch);
				sb.append(ch);
			} else {
				ch = Character.toLowerCase(ch);
				sb.append(ch);
			}
		}
		System.out.println("String using Pattern:- ");
		System.out.println(sb);
		System.out.println();
	}

	public void reverseWords(String ss) {
		StringBuilder word = new StringBuilder();
		StringBuilder result = new StringBuilder();

		for (int i = 0; i < ss.length(); i++) {

			char ch = ss.charAt(i);

			if (ch == ' ') {

				word.reverse();
				result.append(word);
				result.append(" ");
				word.delete(0, word.length());
			} else {
				word.append(ch);
			}
		}
		result.append(word.reverse());

		System.out.println("Reverse Words of String- ");
		System.out.println(result);
		System.out.println();
	}

	public void reverseSentence(String ss) {
		String arr[] = ss.split(" ");
		System.out.println("Reversed Sentence- ");
		for (int i = arr.length - 1; i >= 0; i--) {
			System.out.print(arr[i] + " ");
		}
		System.out.println();
	}

	public void removeSpaces(String ss) {
		StringBuilder sb = new StringBuilder();
		for (int i = 0; i < ss.length(); i++) {
			char ch = ss.charAt(i);
			if (ch != ' ') {
				sb.append(ch);
			}

		}
		System.out.println();
		System.out.println("String without space: ");
		System.out.println(sb);
		System.out.println();
	}

	public void removeSpecialSymbol(String ss) {
		StringBuilder sb = new StringBuilder();
		String special = "!@#$%^&*()_+={}[]|;:'?<>~`";
		for (int i = 0; i < ss.length(); i++) {
			char ch = ss.charAt(i);
			if (special.indexOf(ch) == -1) {
				sb.append(ch);
			}
		}
		System.out.println("String without Special Characters- ");
		System.out.println(sb);
		System.out.println();
	}

}
