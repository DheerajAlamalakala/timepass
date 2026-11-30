import java.io.*;

class FileReading {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        //System.out.println("Enter a file name:");
        String s = br.readLine();
        int s1, i = 1;
        FileInputStream fin = new FileInputStream(s);
        System.out.print(i++ + " ");
        
        do {
            s1 = fin.read();
            if (s1 != -1) {
                System.out.print((char) s1);
            }
            if ((char) s1 == '\n') {
                System.out.print(i++ + " ");
            }
        } while (s1 != -1);
        
        fin.close();
    }
}


