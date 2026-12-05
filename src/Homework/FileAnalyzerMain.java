package Homework;

import java.io.IOException;

public class FileAnalyzerMain {

    public static void main(String[] args) {

        FileAnalyzer analyzer = new FileAnalyzer();

        String path = "sample.txt";

        try {

            System.out.println(analyzer.readFile(path));
            System.out.println("Total words: " + analyzer.countWords(path));
            System.out.println("Total characters: " + analyzer.countCharacters(path));
            System.out.println("Total lines: " + analyzer.countLines(path));
            System.out.println("Java occurrences: " +
                    analyzer.countWordOccurrences(path, "Java"));
            System.out.println("Longest word: " +
                    analyzer.findLongestWord(path));
            System.out.println("Character 'a' count: " +
                    analyzer.countCharacter(path, 'a'));
            System.out.println("Longest line: " +
                    analyzer.findLongestLine(path));
            System.out.println("Total sentences: " +
                    analyzer.countSentences(path));
            System.out.println("After replacement:");
            System.out.println(
                    analyzer.replaceWord(path, "Java", "Python")
            );
            analyzer.writeAnalysisToFile(path, "analysis.txt");

            System.out.println("Analysis successfully saved to analysis.txt");

        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }

    }
}
