/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author fredb
 */
import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;
import java.nio.file.Paths;

public class Book {

    private ArrayList<Recipe> recipes;

    public Book() {
        this.recipes = new ArrayList<>();
    }

    public boolean readFile(String file) {

        String name = "";
        int time = 0;
        try ( Scanner scanner = new Scanner(Paths.get(file))) {
            String line;
            int count = 0;
            int i = 0;

            while (scanner.hasNextLine()) {
                line = scanner.nextLine();
                //System.out.println(line);
                count++;
                if (count == 1) {
                    name = line;
                }
                if (count < 2) {
                    continue;
                }
                if (count == 2) {
                    time = Integer.valueOf(line);
                }
                if (count > 2 && !line.equals("")) {
                    this.recipes.get(i).addIngredients(line);
                    continue;
                }
                if (line.equals("")) {
                    count = 0;
                    i++;
                    continue;
                }
                this.recipes.add(new Recipe(name, time));
            }
            return true;

        } catch (Exception e) {
            //System.out.println("Error: " + e.getMessage());
            return false;
        }

    }

    public void listRecipes() {
        System.out.println("Recipes:");
        for (Recipe recipe : this.recipes) {
            //System.out.println(recipe);
            System.out.println(recipe.getName() + ", cooking time: " + recipe.getTime());
        }
    }

    public void findRecipeByName(String name) {
        for (Recipe recipe : this.recipes) {
            if (/* (name.length()>1) && */ recipe.getName().contains(name)) {
                System.out.println(recipe);
                //return recipe;
            }
        }
        //return null;
    }
    
    public void findRecipeByTime(int time){
        for (Recipe recipe : this.recipes){
            if(recipe.getTime()<=time){
                System.out.println(recipe);
            }
        }
    }
    
    public void findRecipeByIngredient(String name){
        for (Recipe recipe : this.recipes){
            for(String ingredient : recipe.getIngredients()){
                if(ingredient.equals(name)){
                    System.out.println(recipe);
                    break;
                }
            }
        }
    }
}
