package com.example.fitnessgod;

import java.util.Date;

public class user {
    private int id;
    private String gender;
    private Date birthDate;
    private int height;
    private int initWeight;
    private int finalWeight;
    private Date registerDate;

    public user(int _id, String _gender, Date _birthDate, int _height, int _initWeight, int _finalWeight, Date _registerDate){
        id = _id;
        gender = _gender;
        birthDate = _birthDate;
        height = _height;
        initWeight = _initWeight;
        finalWeight = _finalWeight;
        registerDate = _registerDate;
    }

    public int getId(){
        return id;
    }

    public String getGender(){
        return gender;
    }

    public Date getBirthDate() {
        return birthDate;
    }

    public int getHeight() {
        return height;
    }

    public int getInitWeight() {
        return initWeight;
    }

    public int getFinalWeight() {
        return finalWeight;
    }

    public Date getRegisterDate(){
        return registerDate;
    }
}
