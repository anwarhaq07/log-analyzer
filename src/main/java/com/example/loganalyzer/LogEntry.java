package com.example.loganalyzer;

public class LogEntry {
    private final String timestamp;
    private final String type;
    private final String message;

    public LogEntry(String timestamp, String type, String message){
        this.timestamp = timestamp;
        this.type = type;
        this.message = message;
    }

    public String getMessage() {return message; }
    public String getTimestamp(){return timestamp; }
    public String getType(){return type;}

    @Override
    public String toString(){
        return String.format("%s | %s | %s", timestamp, type, message);
    }
}
