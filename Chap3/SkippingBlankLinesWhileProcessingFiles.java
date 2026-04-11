package Chap3;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.*;

public class SkippingBlankLinesWhileProcessingFiles {
    public static void main(String[] args) {
        BufferedReader reader = new BufferedReader(new FileReader("data.txt"));
        String line;

        while ((line = reader.readLine()) != null )  {
            if (line.trim().isEmpty()){
                continue;
            }
            System.out.println(line);
            
        }
    }
    reader.close();
}

