package com.example.thidapleng;

import java.util.Date;

public abstract class Note {
    public Date getCreatedDate;
    protected String title;
    protected String createdDate;

    public abstract String getSummary();


}