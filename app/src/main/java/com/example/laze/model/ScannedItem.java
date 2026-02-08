package com.example.laze.model;

public class ScannedItem {
    private String field3;
    private String field4;
    public ScannedItem(String field3, String field4){
        this.field3 = field3;
        this.field4 = field4;
    }

    // getter
    public String getField3(){
        return this.field3;
    }
    public String getField4(){
        return this.field4;
    }
}
