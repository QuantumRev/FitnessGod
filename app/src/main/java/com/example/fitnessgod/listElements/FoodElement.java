package com.example.fitnessgod.listElements;

import java.util.ArrayList;

public class FoodElement extends Object {
    private String name;
    private ArrayList<String> ingredients;
    private int calories;
    private int image;

    /**
     *
     * @param name
     * @param ingredients
     * @param calories
     * @param image
     */
    public FoodElement(String name, ArrayList<String> ingredients, int calories, int image) {
        this.name = name;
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

    public String ingredientsToString(){
        String list="";
        for(int i=0; i<ingredients.size();i++){
            list+=" - "+ingredients.get(i)+"\n";
        }
        return list;
    }
}
