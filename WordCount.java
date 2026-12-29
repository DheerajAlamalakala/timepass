import java.io.*;

class WordCount {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
       // System.out.println("Enter a file name");
        String s = br.readLine();
        int s1, ch = 0, ln = 0, wd = 0;
        FileInputStream fin = new FileInputStream(s);

        do {
            s1 = fin.read();
            if (s1 != -1) {
                ch++;
                 if ((char) s1 == '\n') {
                    ln++;
                }
            }
                // ln++;
                if ((char) s1 == ' ' || (char) s1 == '\n') {
                    wd++;
                }
               
        } while (s1 != -1);

        // Increment the word count by 1 if the file doesn't end with a newline
        // if (ch > 0 && (char) s1 != '\n' && (char) s1 != ' ') {
        //     wd++;
        // }
         if (ch > 0 ) {
            wd++;
        }

        System.out.println("The number of characters is " + ch);
        System.out.println("The number of words is " + wd);
        System.out.println("The number of lines is " + ln);
        fin.close();
    }
}


// type B
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Scanner;

public class WordCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String fileName = sc.nextLine();
        sc.close();

        int chars = 0;
        int words = 0;
        int lines = 0;
        boolean inWord = false;
        int lastChar = -1;
        int ch;

        try (FileInputStream fis = new FileInputStream(fileName)) {
            while ((ch = fis.read()) != -1) {
                if (ch != '\r') {
                    chars++;
                }

                if (ch == '\n') {
                    lines++;
                }

                if (Character.isWhitespace(ch)) {
                    inWord = false;
                } else if (!inWord) {
                    inWord = true;
                    words++;
                }

                lastChar = ch;
            }

            if (chars > 0 && lastChar != '\n') {
                lines++;
            }

            System.out.println("The number of characters is " + chars);
            System.out.println("The number of words is " + words);
            System.out.println("The number of lines is " + lines);

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}
