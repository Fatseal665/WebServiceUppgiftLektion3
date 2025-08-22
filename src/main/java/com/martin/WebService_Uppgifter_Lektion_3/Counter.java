package com.martin.WebService_Uppgifter_Lektion_3;

public class Counter {

    private int id;
    private int value;
    private int increment;

    //Constructor
    public Counter(int id, int value, int increment) {
        this.id = id;
        this.value = value;
        this.increment = increment;
    }

    //Getters and setters
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public int getValue() {
        return value;
    }
    public void setValue(int value) {
        this.value = value;
    }

    public int getIncrement() {
        return increment;
    }
    public void setIncrement(int increment) {}
}
