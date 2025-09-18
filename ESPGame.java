/* 

 * Class: CMSC203  

 * Instructor: Khandan Monshi

 * Description:  

 * Due: 9/17/2025 

 * Platform/compiler: 
Visual Studio Code

 * I pledge that I have completed the programming assignment  

* independently. I have not copied the code from a student or   * any source. I have not given my code to any student. 

 * Print your Name here: Timothy Efendiev

*/ 





import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Random;
import java.util.Scanner;

public class ESPGame {



    public static void main(String[] args) {

        File outputFile = new File("EspGameResults.txt");
        String name;
        String duedate;
        String description;
        String userName;
        String date;
        
        
        String condition = null;
        do{    
            int option = 0;
            int correct = 0;
            int incorrect = 0;
            String fileName;
            int lowerBound = 0;
            int upperBound = 0;
            

            
            File colors = new File("colors.txt");
            Scanner input = new Scanner(System.in);
            Random random = new Random();


            System.out.println("1- read and display on the screen first 16 names of colors from a file colors.txt, so the player can\n   select one of them names of colors.");
            System.out.println("2- read and display on the screen first 10 names of colors from a file colors.txt, so the player can\n   select one of them names of colors. ");
            System.out.println("3- read and display on the screen first 5 names of colors from a file colors.txt, so the player can\n   select one of them names of colors. ");
            System.out.println("4- Exit from program");

            System.out.println("Enter the option: ");

            
            option = input.nextInt();
            input.nextLine();
            System.out.println("Enter the filename: ");
            fileName = input.nextLine();
            



            if(option == 1){
                System.out.println("There are sixteen colors from a file: ");
                try{
                    Scanner fileReader = new Scanner(colors);
                    while(fileReader.hasNextLine()){
                        System.out.println(fileReader.nextLine());
                    }
                    fileReader.close();
                }
                catch(FileNotFoundException e){

                }
                for(int i = 1; i <=3; i++){
                    int num = 0;
                    String chosenColor = null;
                    System.out.println("\nRound " + i + " \n");
                    System.out.println("I am thinking of a color.\nIs it one of the list of colors above?\nEnter your guess: ");

                    num = random.nextInt(16);
                    try(Scanner reader = new Scanner(colors)){
                    int currentIndex = 0;

                    while (reader.hasNextLine()) {
                        String color = reader.nextLine();
                        if (currentIndex == num) {
                            chosenColor = color;
                            break;
                        }
                        currentIndex++;
                    }
                    reader.close();
                    }
                    catch(FileNotFoundException e){

                    }
                    String guess = input.nextLine();

                    if(guess.equals(chosenColor)){
                        correct++;
                        System.out.println("I was thinking of " + chosenColor + ".");

                    }
                    else{
                        incorrect++;
                        System.out.println("I was thinking of " + chosenColor + ".");
                    }

                }
                System.out.println("Your guessed " + correct + " out of 3 colors correctly.");
                System.out.println("Enter your name: ");
                name = input.nextLine();
                System.out.println("Enter the due date MM/DD/YY:");
                duedate = input.nextLine();
                System.out.println("Description about yourself: ");
                description = input.nextLine();
                System.out.println("Enter the current date MM/DD/YY:");
                date = input.nextLine();
                try{
                    PrintWriter writer = new PrintWriter(outputFile);
                    writer.println(name);
                    writer.println(duedate);
                    writer.println(description);
                    writer.println(date);
                    writer.close();

                }
                catch(FileNotFoundException e){

                }
                System.out.println("Game Over");

                System.out.println("\n Would you like to continue a Game? Type Yes/No ");
                condition = input.nextLine();
            }
            if (option == 2){
                System.out.println("There are ten colors from a file: ");
                int count = 0;
                try{
                    Scanner fileReader = new Scanner(colors);
                    while(fileReader.hasNextLine() && count < 10){
                        
                        System.out.println(fileReader.nextLine());
                        
                        ++count;
                    }
                    
                    fileReader.close();
                }
                catch(FileNotFoundException e){

                }

                for(int i = 1; i <=3; i++){
                    int num = 0;
                    String chosenColor = null;
                    System.out.println("\nRound " + i + " \n");
                    System.out.println("I am thinking of a color.\nIs it one of the list of colors above?\nEnter your guess: ");

                    num = random.nextInt(10);
                    try{
                    Scanner read = new Scanner(colors);
                    int currentIndex = 0;

                    while (read.hasNextLine()) {
                        String color = read.nextLine();
                        if (currentIndex == num) {
                            chosenColor = color;
                            break;
                        }
                        currentIndex++;
                    }
                    read.close();
                    }
                    catch(FileNotFoundException e){

                    }
                    String guess = input.nextLine();

                    if(guess.equals(chosenColor)){
                        correct++;
                        System.out.println("I was thinking of " + chosenColor + ".");

                    }
                    else{
                        incorrect++;
                        System.out.println("I was thinking of " + chosenColor + ".");
                    }

                }
                System.out.println("Your guessed " + correct + " out of 3 colors correctly.");
                System.out.println("Enter your name: ");
                name = input.nextLine();
                System.out.println("Enter the due date MM/DD/YY:");
                duedate = input.nextLine();
                System.out.println("Description about yourself: ");
                description = input.nextLine();
                System.out.println("Enter the current date MM/DD/YY: ");
                date = input.nextLine();
                try{
                    PrintWriter writer = new PrintWriter(outputFile);
                    writer.println(name);
                    writer.println(duedate);
                    writer.println(description);
                    writer.println(date);
                    writer.close();

                }
                catch(FileNotFoundException e){

                }
                System.out.println("Game Over");

                System.out.println("\n Would you like to continue a Game? Type Yes/No ");
                condition = input.nextLine();
            }
            if(option == 3){
                System.out.println("There are five colors from a file: ");
                int count = 0;
                try{
                    Scanner fileReader = new Scanner(colors);
                    while(fileReader.hasNextLine() && count < 5){
                        
                        System.out.println(fileReader.nextLine());
                        
                        ++count;

                    }
                    fileReader.close();
                }
                catch(FileNotFoundException e){

                }
                for(int i = 1; i <=3; i++){
                    int num = 0;
                    String chosenColor = null;
                    System.out.println("\nRound " + i + " \n");
                    System.out.println("I am thinking of a color.\nIs it one of the list of colors above?\nEnter your guess: ");

                    num = random.nextInt(5);
                    try{
                    Scanner rea = new Scanner(colors);
                    int currentIndex = 0;

                    while (rea.hasNextLine()) {
                        String color = rea.nextLine();
                        if (currentIndex == num) {
                            chosenColor = color;
                            break;
                        }
                        currentIndex++;
                    }
                    rea.close();
                    }
                    catch(FileNotFoundException e){

                    }
                    String guess = input.nextLine();

                    if(guess.equals(chosenColor)){
                        correct++;
                        System.out.println("I was thinking of " + chosenColor + ".");

                    }
                    else{
                        incorrect++;
                        System.out.println("I was thinking of " + chosenColor + ".");
                    }

                }

                System.out.println("Your guessed " + correct + " out of 3 colors correctly.");
                System.out.println("Enter your name: ");
                name = input.nextLine();
                System.out.println("Enter the due date MM/DD/YY:");
                duedate = input.nextLine();
                System.out.println("Description about yourself: ");
                description = input.nextLine();
                System.out.println("Enter the current date MM/DD/YY: ");
                date = input.nextLine();

                try{
                    PrintWriter writer = new PrintWriter(outputFile);
                    writer.println(name);
                    writer.println(duedate);
                    writer.println(description);
                    writer.println(date);
                    writer.close();

                }
                catch(FileNotFoundException e){

                }

                System.out.println("Game Over");

                System.out.println("\n Would you like to continue a Game? Type Yes/No ");
                condition = input.nextLine();




            }
            else if(option == 4){
                
            }
        }
        while(condition.equalsIgnoreCase("yes"));



        









    }
}
