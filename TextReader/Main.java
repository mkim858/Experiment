package TextReader; 

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        Scanner scnr = new Scanner(System.in);
        String[] fileNames = {"sample.txt"};

        System.out.print("Search: ");
        String keyword = scnr.nextLine().trim().toLowerCase();

        for (int i = 0; i < fileNames.length; i++) {
            String fileName = fileNames[i];
            Scanner fileScanner = new Scanner(new File("Study", fileName));
            int lineNumber = 0;

            int pdfPage = 0;
            int pageLine = 0;

            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                lineNumber++;

                if (line.startsWith("--- PDF page ")) 
                    {
                    String pageText = line.substring("--- PDF page ".length(),
                    line.length() - " ---".length());
                    pdfPage = Integer.parseInt(pageText);
                    pageLine = 0;
                    continue;
                    }

                pageLine++;


                if (line.toLowerCase().contains(keyword)) {

                    if (pdfPage > 0)
                    {
                        System.out.println("Keyword: " + keyword + " | PDF page: " + pdfPage
                        + " | Line on page: " + pageLine);
                    }

                    else
                    {
                        System.out.println(keyword + " - " + fileName + " - " + lineNumber);
                    }
                }
            }

            fileScanner.close();
        }

        scnr.close();
    }
}