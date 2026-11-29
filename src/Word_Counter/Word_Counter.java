import java.util.Scanner;

public class Word_Counter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
          System.out.println("Enter a Paragraph:");
          String sentence=sc.nextLine();
          int characters=sentence.length();
          String [] words=sentence.trim().split(" ");
          int wordCount= words.length;
          String[] CountSentence=sentence.trim().split("[.!?]+");
          int sentenceCount=CountSentence.length;
          String[] CountQ=sentence.trim().split("// ?");
          int QCount=CountQ.length;
        String[] CountE=sentence.trim().split("// !");
        int ECount= CountE.length;
          System.out.println("Characters:"+characters);
          System.out.println("Words:"+wordCount);
          System.out.println("Sentences:"+sentenceCount);
        System.out.println("Question Marks:"+QCount);
        System.out.println("Exclamatory Marks:"+ECount);

    }
}
