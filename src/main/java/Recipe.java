/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author fredb
 */

import java.util.ArrayList;

public class Recipe {
    
    private String name;
    private int time;
    private ArrayList<String> ingredients;
    
    public Recipe(String name, int time){
        this.name=name;
        this.time=time;
        this.ingredients=new ArrayList<>();
    }
    
    public Recipe(String name, int time, ArrayList<String> ingredients){
        this.name=name;
        this.time=time;
        this.ingredients=ingredients;
    }
    
    @Override
    public String toString(){
        return this.name+", cooking time: "+this.time;
    }
    
    public String getName(){
        return this.name;
    }
    
    public int getTime(){
        return this.time;
    }
    
    public void addIngredients(String ingredient){
        this.ingredients.add(ingredient);
    }
    
    public void addListIngredients(ArrayList<String> ingredients){
        this.ingredients=ingredients;
    }
    
    public ArrayList<String> getIngredients(){
        return this.ingredients;
    }
    
}
