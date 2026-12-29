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
