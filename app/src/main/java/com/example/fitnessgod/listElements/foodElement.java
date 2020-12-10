package com.example.fitnessgod.listElements;

import java.util.ArrayList;

public class foodElement extends Object {
    private String name;
    private String description;
    private ArrayList<String> ingredients;
    private int calories;
    private int image;

    /**
     *
     * @param name
     * @param description
     * @param ingredients
     * @param calories
     * @param image
     */
    public foodElement(String name, String description, ArrayList<String> ingredients, int calories, int image) {
        this.name = name;
        this.description = description;
        this.ingredients = ingredients;
        this.calories = calories;
        this.image = image;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public ArrayList<String> getIngredients() {
        return ingredients;
    }

    public void setIngredients(ArrayList<String> igredients) {
        this.ingredients = igredients;
    }

    public int getCalories() {
        return calories;
    }

    public void setCalories(int calories) {
        this.calories = calories;
    }

    public int getImage() {
        return image;
    }

    public void setImage(int image) {
        this.image = image;
    }
}
