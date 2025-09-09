package com.example.thidapleng;

public class TextNote extends Note {
    public String setTextContent;
    private String textContent;

    public TextNote(String title, String createdDate, String content) {
        super();
    }

    public String getTextContent() {
        return textContent;
    }

    public void setTextContent(String newContent) {
        this.textContent = newContent;
    }

    public String getSummary() {

        return title + ": " + setTextContent + " (" + createdDate + ")";
    }
}