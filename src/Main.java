import javax.sound.sampled.*;
import java.io.*;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        String filePath = "src\\words.txt";
        ArrayList<String> words = new ArrayList<>();
        String tempWord;

        try(BufferedReader reader = new BufferedReader(new FileReader(filePath))){
            while((tempWord = reader.readLine()) != null){
                words.add(tempWord.trim());
            }
        }
        catch(FileNotFoundException e){
            System.out.println("FileNotFoundException");
        }
        catch(IOException e){
            System.out.println("IOException");
        }

        Random random = new Random();

        String word = words.get(random.nextInt(words.size()));
        ArrayList<Character> wordStatus = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        char guess;
        int wrongGuesses = 0;
        int correctGuesses = 0;

        System.out.println("Welcome to Hangman");

        for(int i = 0; i < word.length(); i++){
            wordStatus.add('_');
        }

        while(wrongGuesses < 6){


            System.out.print("Word: ");

            for(char s : wordStatus){
                System.out.print(s + " ");
            }
            System.out.println();

            System.out.print("Enter your guess: ");
            guess = scanner.next().toLowerCase().charAt(0);

            if(word.indexOf(guess) >= 0){
                System.out.println("You are correct!");
                for(int i = 0; i < word.length(); i++){
                    if(word.charAt(i) == guess){
                        wordStatus.set(i, guess);
                        correctGuesses++;
                    }
                }
            }
            else{
                System.out.println("You are wrong");
                wrongGuesses++;
            }

            if(correctGuesses == word.length()){
                System.out.println("You won!! The word was " + word);
                break;
            }
        }




        scanner.close();

    }
}
