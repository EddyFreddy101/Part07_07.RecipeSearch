
import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;
import java.nio.file.Paths;

public class RecipeSearch {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        String file;
        String input;
        String word;
        int time;
        Book book = new Book();

        System.out.println("File to read: "); // existing file to enter : "recipes.txt"
        file = scan.nextLine();
        if (book.readFile(file) == true) {

            System.out.println("");
            System.out.println("Commands:\nlist - lists the recipes\nstop - stops the program");
            System.out.println("find name - searches recipes by name");
            System.out.println("find cooking time - searches recipes by cooking time");
            System.out.println("find ingredient - searches recipes by ingredient");
            System.out.println("");

            //if (book.readFile(file) == true) {
            while (true) {
                System.out.println("Enter command: ");
                input = scan.nextLine();
                if (input.equals("list")) {
                    System.out.println("");
                    book.listRecipes();
                    System.out.println("");
                } else if (input.equals("find name")) {
                    System.out.println("Searched word:");
                    word = scan.nextLine();
                    System.out.println("");
                    book.findRecipeByName(word);
                    System.out.println("");
                } else if (input.equals("find cooking time")) {
                    System.out.println("Max cooking time:");
                    time = Integer.valueOf(scan.nextLine());
                    System.out.println("");
                    book.findRecipeByTime(time);
                    System.out.println("");
                } else if (input.equals("find ingredient")) {
                    System.out.println("Ingredient:");
                    word = scan.nextLine();
                    System.out.println("");
                    book.findRecipeByIngredient(word);
                    System.out.println("");
                } else if (input.equals("stop")) {
                    break;
                } else {
                    //continue;
                }
            }
        } 
        else {
           // alternate
           file = "recipes.txt";
           book.readFile(file);
           System.out.println("");
           System.out.println("Does not exist. Default file used : recipe.txt");
            System.out.println("Commands:\nlist - lists the recipes\nstop - stops the program");
            System.out.println("find name - searches recipes by name");
            System.out.println("find cooking time - searches recipes by cooking time");
            System.out.println("find ingredient - searches recipes by ingredient");
            System.out.println("");

            //if (book.readFile(file) == true) {
            while (true) {
                System.out.println("Enter command: ");
                input = scan.nextLine();
                if (input.equals("list")) {
                    System.out.println("");
                    book.listRecipes();
                    System.out.println("");
                } else if (input.equals("find name")) {
                    System.out.println("Searched word:");
                    word = scan.nextLine();
                    System.out.println("");
                    book.findRecipeByName(word);
                    System.out.println("");
                } else if (input.equals("find cooking time")) {
                    System.out.println("Max cooking time:");
                    time = Integer.valueOf(scan.nextLine());
                    System.out.println("");
                    book.findRecipeByTime(time);
                    System.out.println("");
                } else if (input.equals("find ingredient")) {
                    System.out.println("Ingredient:");
                    word = scan.nextLine();
                    System.out.println("");
                    book.findRecipeByIngredient(word);
                    System.out.println("");
                } else if (input.equals("stop")) {
                    break;
                } else {
                    //continue;
                }
            }
            // fin alternate
        }

    }

}
