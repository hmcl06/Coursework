package Collections.TextTranslator;

import java.util.*;
import java.io.*;

//Student Name: Heath McLaughlin
//LSU ID: 896284248
//Assignment: Lab 8

public class TextTranslator {

    public static void main(String[] args) {

        // Load acronyms from file into a Map
        Map<String, String> acronyms = loadAcronyms("acronyms.txt");

        // Create scanner for user input (use delimiter "\n")
        Scanner in = new Scanner(System.in).useDelimiter("\\n");
        System.out.print("Enter a sentence: ");

        // Read full sentence from user
        String userInput = in.next();

        // Translate sentence using the Map
        String translated = translateSentence(userInput, acronyms);

        // Print the translated sentence
        System.out.println(translated);
    }

    // ------------------------------------------------------
    // Load acronyms from file into a Map
    // ------------------------------------------------------
    public static Map<String, String> loadAcronyms(String filename) {
        Map<String, String> map = new HashMap<>();

        try {
            Scanner fileScanner = new Scanner(new File(filename));

            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine().trim();
                if (line.isEmpty()) continue;

                String[] parts = line.split("\t", 2);
                if (parts.length == 2) {
                    String key = parts[0].trim().toLowerCase();
                    String value = parts[1].trim();
                    map.put(key, value);
                }
            }
            fileScanner.close();
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + filename);
            System.out.println("Make sure acronyms.txt is in the correct location.");
        }

        return map;
    }

    // ------------------------------------------------------
    // Translate full sentence
    // ------------------------------------------------------
    public static String translateSentence(String input, Map<String, String> acronyms) {
      
    	String[] words = input.split("\\s+");
    	StringBuilder result = new StringBuilder();
    	
    	for(int i = 0; i < words.length; i++){
    		result.append(translateWord(words[i], acronyms));
    		
    		if(i < words.length -1) {
    			result.append(" ");
    		}
    	}
    	
    	System.out.println(result.toString());
      
        return ""; // placeholder
    }

    // ------------------------------------------------------
    // Translate a single word (handles punctuation)
    // ------------------------------------------------------
    public static String translateWord(String word, Map<String, String> acronyms) {
        
    	int i = word.length() - 1;
    	
    	while (i >= 0 && !Character.isLetterOrDigit(word.charAt(i))) {
    		i--;
    	}
    	
    	String core = word.substring(0, i + 1);
    	String punctuation = word.substring(i + 1);
    	
    	String lowerCore = core.toLowerCase();
    	
    	if (acronyms.containsKey(lowerCore)) {
    		return acronyms.get(lowerCore) + punctuation;
    	} else {
    		return word;
    	}

    }
}