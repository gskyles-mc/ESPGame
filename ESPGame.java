/*
 * Class: CMSC203 
 * Instructor: Khandan Monshi
 * Description: Color guessing game
 * Due: 9/16/25
 * Platform/compiler:eclipse
 * I pledge that I have completed the programming assignment 
 * independently. I have not copied the code from a student or   
 * any source. I have not given my code to any student.
 * Print your Name here: Grace Skyles
*/

import java.util.Scanner;
import java.io.*;
import java.util.Random;

public class ESPGame {
	public static void main(String[] args) throws FileNotFoundException {
		int colorNum, userChoice, randomNum, correctGuesses = 0;
		String randomColor = "", userColor, continuePlaying = "Yes";
		Scanner input = new Scanner(System.in);
		File colorFile = new File("colors.txt");
		
		while(continuePlaying.equalsIgnoreCase("Yes")) {
			Scanner fileReader1 = new Scanner(colorFile);
			// display menu
			System.out.print("\nWelcome to ESP - extrasensory perception! "
					+ "\nPlease choose one of the 4 options from the menu:"
					+ "\na- read and display on the screen first 16 names of colors from a file colors.txt,"
					+ "\nb- read and display on the screen first 10 names of colors from a file colors.txt,"
					+ "\nc- read and display on the screen first 5 names of colors from a file colors.txt,"
					+ "\nd- Exit program"
					+ "\nEnter the option: ");
			userChoice = (int) input.next().charAt(0);
			switch(userChoice) {
				case 'a': 
					colorNum = 16;
					break;
				case 'b': 
					colorNum = 10;
					break;
				case 'c': 
					colorNum = 5;
					break;
				default:
					colorNum = 0;
					System.exit(0);
			}
			
			// print colors
			System.out.println("\nThere are " + colorNum + " colors to guess: ");
			for (int j = 1; j <= colorNum; j++) {
	            System.out.println(fileReader1.nextLine());
	        }
			
			// start game
			Random random1 = new Random();
			input.nextLine();
			for(int i = 1; i <= 3; i++) {
				Scanner fileReader2 = new Scanner(colorFile);
				randomNum = random1.nextInt(colorNum + 1);
				// find random color
				for (int j = 1; j < randomNum; j++) {
		            fileReader2.nextLine();
		        }
		        randomColor = fileReader2.nextLine();
		        System.out.print("\nRound " + i + "\nI am thinking of a color. Enter your guess: ");
		        userColor = input.nextLine();
		        System.out.println("I was thinking of " + randomColor + ". ");
		        if(userColor.equalsIgnoreCase(randomColor)) {
		        	correctGuesses++;
		        }
		        fileReader2.close();
			}
			System.out.print("\nYou guessed " + correctGuesses + " out of 3 colors correctly."
					+ "\nWould you like to play again? ");
			continuePlaying = input.next();
			fileReader1.close();
		}
		
		// sending info to other file
		PrintWriter writer = new PrintWriter("ESPGameResults.txt");
		String name, description, date;
		input.nextLine();
		System.out.print("Enter your name: ");
		name = input.nextLine();
		System.out.print("Describe yourself: ");
		description = input.nextLine();
		System.out.print("Due date: ");
		date = input.nextLine();
		writer.print("Game Over.\nYou guessed " + correctGuesses + " out of 3 colors correctly."
				+ "\nUsername: " + name + "\nDue Date: " + date + "\nDescription: " + description);
		
		System.out.println("\nGame Over.\nYou guessed " + correctGuesses + " out of 3 colors correctly."
				+ "\nUsername: " + name + "\nDue Date: " + date + "\nDescription: " + description);
		writer.close();
		input.close();
		
		

	}

}
