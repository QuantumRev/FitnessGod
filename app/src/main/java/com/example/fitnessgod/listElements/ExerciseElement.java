package com.example.fitnessgod.listElements;

public class ExerciseElement extends Object{
    private String name;
    private String description;
    private int duration;
    private int reps;
    private int image;

    /***
     *
     * @param name Name of the exercise
     * @param description Short description of the exercise
     * @param duration Duration in minutes of the exercise
     * @param reps  Number of repetitions of the exercise
     * @param image Image displayed on the exercise_element_layout
     */
    public ExerciseElement(String name, String description, int duration, int reps, int image) {
        this.name = name;
        this.description = description;
        this.duration = duration;
        this.reps = reps;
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

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public int getReps() {
        return reps;
    }

    public void setReps(int reps) {
        this.reps = reps;
    }

    public int getImage() {
        return image;
    }

    public void setImage(int image) {
        this.image = image;
    }
}
