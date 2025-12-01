package com.example.loganalyzer;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;

public class LogAnalyzer {

    //Map to count all the keywords
    private static final Map<String, Integer> keywordCounts = new HashMap<>();

    //Main Class of the project
    public static void main(String[] args){
        System.out.println("Log analyzer started ....");
        initializeCounts();
        readLogFile("sample1.logs");
    }

    private static void initializeCounts(){
        for (String keyword : FILTER_KEYWORDS){
            keywordCounts.put(keyword, 0);
        }
    }

    //This function loads the log file
    private static InputStream getLogFile(String fileName){
        return LogAnalyzer.class.getResourceAsStream("/logs/" + fileName);
    }

    // Reading log file line by line
    private static void readLogFile(String fileName){
        try (InputStream is = getLogFile(fileName);
        BufferedReader reader = new BufferedReader(new InputStreamReader(is))) {
            String line;
            while((line = reader.readLine()) != null){
                //Check if the line contains any keyword
                for (String keyword : FILTER_KEYWORDS){
                    LogEntry entry = parseLogLine(line);
                    if(entry != null){
                        System.out.println(entry);

                        //Increment count if type matches a keyword
                        String type = entry.getType();
                        if (keywordCounts.containsKey(type)){
                            keywordCounts.put(type, keywordCounts.get(type) + 1);
                        }
                    }
                    break;// Stop checking other keywords for this line
                }
            }
            System.out.println("\nSummary");
            for(String keyword : FILTER_KEYWORDS) {
                System.out.println(keyword + ":" + keywordCounts.get(keyword));
            }
        }
        catch (Exception e){
            e.printStackTrace();
        }
    }

    //Define keywords to be filtered
    private static final String[] FILTER_KEYWORDS = {
      "ERROR",
      "FAIL",
      "WARNING",
      "DISCONNECT"
    };

    //Parse line into structured components
    private static LogEntry parseLogLine(String line){

        try{
            int firstSpace = line.indexOf(" ");
            int secondSpace = line.indexOf(" ", firstSpace + 1);
            int colon = line.indexOf(":", secondSpace+1);

            if (firstSpace == -1 || secondSpace == -1 || colon == -1){
                return null; //malformed line
            }

            String timestamp = line.substring(0, secondSpace);
            String type = line.substring(secondSpace +1, colon).trim();
            String message = line.substring(colon + 1).trim();

            return new LogEntry(timestamp, type, message);


        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}
