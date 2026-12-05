
package Homework;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileAnalyzer {

    public String readFile(String path) throws IOException {
        return Files.readString(Path.of(path));
    }

    public int countWords(String path) throws IOException {
        String content = readFile(path);

        if (content.trim().isEmpty()) {
            return 0;
        }

        String[] words = content.trim().split("[^\\p{L}\\p{N}]+");
        return words.length;
    }

    public int countCharacters(String path) throws IOException {
        String content = readFile(path);
        return content.length();
    }

    public int countLines(String path) throws IOException {
        int count = 0;

        try (BufferedReader reader = Files.newBufferedReader(Path.of(path))) {
            while (reader.readLine() != null) {
                count++;
            }
        }

        return count;
    }

    public int countWordOccurrences(String path, String word) throws IOException {
        String content = readFile(path);

        if (content.trim().isEmpty() || word.isEmpty()) {
            return 0;
        }

        String[] words = content.trim().split("[^\\p{L}\\p{N}]+");
        int count = 0;

        for (String w : words) {
            if (w.equalsIgnoreCase(word)) {
                count++;
            }
        }

        return count;
    }

    public String findLongestWord(String path) throws IOException {
        String content = readFile(path);

        if (content.trim().isEmpty()) {
            return "";
        }

        String[] words = content.trim().split("[^\\p{L}\\p{N}]+");
        String longest = "";

        for (String word : words) {
            if (word.length() > longest.length()) {
                longest = word;
            }
        }

        return longest;
    }

    public int countCharacter(String path, char character) throws IOException {
        String content = readFile(path);
        int count = 0;

        for (int i = 0; i < content.length(); i++) {
            if (content.charAt(i) == character) {
                count++;
            }
        }

        return count;
    }

    public String findLongestLine(String path) throws IOException {
        String longestLine = null;

        try (BufferedReader reader = Files.newBufferedReader(Path.of(path))) {
            String line;

            while ((line = reader.readLine()) != null) {
                if (longestLine == null || line.length() > longestLine.length()) {
                    longestLine = line;
                }
            }
        }

        return longestLine == null ? "" : longestLine;
    }

    public int countSentences(String path) throws IOException {
        String content = readFile(path);
        int count = 0;

        for (int i = 0; i < content.length(); i++) {
            char c = content.charAt(i);

            if (c == '.' || c == '!' || c == '?') {
                count++;
            }
        }

        return count;
    }

    public String replaceWord(String path, String oldWord, String newWord)
            throws IOException {

        String content = readFile(path);

        return content.replace(oldWord, newWord);
    }

    public void writeAnalysisToFile(String path, String outputPath)
            throws IOException {

        StringBuilder result = new StringBuilder();

        result.append("Total words: ").append(countWords(path)).append("\n");
        result.append("Total characters: ").append(countCharacters(path)).append("\n");
        result.append("Total lines: ").append(countLines(path)).append("\n");
        result.append("Java occurrences: ").append(countWordOccurrences(path, "Java")).append("\n");
        result.append("Longest word: ").append(findLongestWord(path)).append("\n");
        result.append("Character 'a' count: ").append(countCharacter(path, 'a')).append("\n");
        result.append("Longest line: ").append(findLongestLine(path)).append("\n");
        result.append("Total sentences: ").append(countSentences(path)).append("\n");

        Files.writeString(Path.of(outputPath), result.toString());
    }
}
