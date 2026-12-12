package com.srm;
import java.util.Scanner;
public class Vowel {
static boolean isVowel(char c) {
	c=Character.toLowerCase(c);
	return c == 'a' || c == 'e' || c == 'i' || c=='o'|| c=='u';
	
}

	public static void main(String[] args) {
		String text = "Welcome";
		int vowels = 0, consonants = 0;
		for (int i = 0; i<text.length();i++) {
			char c = text.charAt(i);
			if (isVowel(c))
				vowels++;
			else
				consonants++;
				
		}
		System.out.println("vowels "+ vowels);
		System.out.println("consonants "+ consonants);

	}

}
