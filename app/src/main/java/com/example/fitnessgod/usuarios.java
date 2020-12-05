package com.example.fitnessgod;

public class usuarios {
    private int id, height, initWeight, finalWeight;
    private String gender, birthDate, registerDate;

    public usuarios(int id, String gender, String birthDate, int height, int initWeight, int finalWeight, String registerDate){
        setId(id);
        setGender(gender);
        setBirthDate(birthDate);
        setHeight(height);
        setInitWeight(initWeight);
        setFinalWeight(finalWeight);
        setRegisterDate(registerDate);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public int getInitWeight() {
        return initWeight;
    }

    public void setInitWeight(int initWeight) {
        this.initWeight = initWeight;
    }

    public int getFinalWeight() {
        return finalWeight;
    }

    public void setFinalWeight(int finalWeight) {
        this.finalWeight = finalWeight;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(String birthDate) {
        this.birthDate = birthDate;
    }

    public String getRegisterDate() {
        return registerDate;
    }

    public void setRegisterDate(String registerDate) {
        this.registerDate = registerDate;
    }
}
