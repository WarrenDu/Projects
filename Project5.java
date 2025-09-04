import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

/** This program implements the Wordle game. The game chooses a word from a file of possible words.
 * It then gives the user 6 turns to guess the word. For each guess it shows which letters are in the word but not in the right place with an !,
 * in the word and in the right place with an *, and not in the word with an X. 
 * 
 * Wordle is owned by the New York Times.
 * @author Deborah A. Trytten
 * @version 1.0
 */
public class Project5 
{
	// Constants for the game setup
	final private static int NUMBER_WORDS = 255;
	final private static int MAX_GUESSES = 6;
	final private static int WORD_LENGTH = 5;
	final private static String FILENAME = "Wordle.txt";
	
	// Symbols for printing out results
	final private static char SUCCESS = '*';
	final private static char RIGHT_LETTER_WRONG_PLACE = '!';
	final private static char WRONG_LETTER = 'X';
	
	/** Play a version of the Wordle game. The data is stored in Wordle.txt. Users guess five-letter words, and they are 
	 * told which letters and positions are correct. Users get six guesses.
	 * @param args There are no command line arguments.
	 * @throws FileNotFoundException If the Wordle.txt file is not available in the Project directory (not the src directory).
	 */
	public static void main(String[] args) throws FileNotFoundException
	{
		// Declare and construct a Scanner that is attached to the keyboard
		Scanner keyboard = new Scanner(System.in);
		
		// Get the hidden word from the file by calling the getWordFromFileMethod
		String chosenWord = getWordFromFile(NUMBER_WORDS, keyboard);
		
		// Convert the word to lower case.
		chosenWord = chosenWord.toLowerCase();
		
		// Counting loop
		int guesses = 0;
		boolean wordGuessed = false;

		while (guesses < MAX_GUESSES && !wordGuessed)
		{
			// Let the user enter their guess and convert it to lower case
			System.out.println("Enter your guess. Remember the word has 5 letters");
			String guess = keyboard.next().toLowerCase();
			
			// Show progress to the user
			int correct = showResult(chosenWord, guess);
			
			// If they guessed the word, exit the loop
			if (correct == WORD_LENGTH) 
			{
				wordGuessed = true;
			}

			// Increment the number of guesses
			guesses++;
		}
		
		// If they didn't guess the word, tell them what it was
		if (!wordGuessed)
		{
			System.out.println("The word was " + chosenWord);
		}
		
		// Print out the number of guesses
		System.out.println(guesses + " / " + MAX_GUESSES);
		
		keyboard.close();
	}
	
	/** Choose a word from the Wordle file. The word will be chosen by letting the user pick a
	 * word number. This allows the user to play the game multiple times in the same day.
	 * @param size The number of words that are in the file.
	 * @param keyboard A Scanner that is attached to the console--this should be constructed in the 
	 * main program.
	 * @return The selected word.
	 * @throws FileNotFoundException If the given filename is not in the home folder for the project.
	 */
	public static String getWordFromFile(int size, Scanner keyboard) throws FileNotFoundException
	{
		// Open the file
		Scanner file = new Scanner(new File(FILENAME));
		
		// Ask the user for the word number
		System.out.println("Which word number would you like? The maximum is " + (size));
		int wordNumber = keyboard.nextInt();
		
		// Skip lines to reach the chosen word
		for (int i = 0; i < wordNumber; i++)
		{
			file.nextLine();
		}
		
		// Read the chosen word, skipping over date and day information
		file.next();  // Skip date
		file.next();  // Skip date
		file.next();  // Skip day info
		file.next();  // Skip "Day"
		file.nextInt();  // Skip day number
		String word = file.next();  // Get the word

		// Close the file
		file.close();
		
		return word;
	}

	/** Show the user how well their guess did by printing an * if the letter is the
	 * right letter in the correct position, an ! if the letter is in the word but not in the
	 * correct position, and an X otherwise. 
	 * @param chosenWord The hidden word in the game.
	 * @param guess The user's guess.
	 * @return The number of characters that are in the correct position in the guess.
	 */
	public static int showResult(String chosenWord, String guess)
	{
		int correctLetters = 0;

		for (int i = 0; i < WORD_LENGTH; i++)
		{
			char guessChar = guess.charAt(i);
			char chosenChar = chosenWord.charAt(i);
			
			if (guessChar == chosenChar)
			{
				System.out.print(SUCCESS);
				correctLetters++;
			}
			else if (chosenWord.contains("" + guessChar))
			{
				System.out.print(RIGHT_LETTER_WRONG_PLACE);
			}
			else
			{
				System.out.print(WRONG_LETTER);
			}
		}
		
		System.out.println();  // Print a new line
		return correctLetters;
	}
}