import java.util.Scanner;

/**
 * The ConsoleIO class provide a simple class for handling
 * input and output operations.
 *
 * @author Xingyu Lin
 * @version 1.0 - create class for console input and output and added
 * scaffold methods
 * <p>1.1 - getStringInput method added to prompt user for input and return the
 * input as string</p>
 * <p>1.2 - getIntInput method added to prompt user for input and
 * parse the response to integer</p>
 */
public class ConsoleIO
{
    private final Scanner INPUT;

    /**
     * default constructor that initialise the scanner to read from user
     */
    public ConsoleIO()
    {
        INPUT = new Scanner(System.in);
    }

    /**
     * construct a consoleIO using the provided scanner
     */
    public ConsoleIO(Scanner INPUT)
    {
        this.INPUT = INPUT;
    }

    /**
     * close the scanner
     * <p>once it is closed, no further operations can be done</p>
     */
    public void close()
    {
        INPUT.close();
    }

    /**
     * display a message to console
     *
     * @param displayMessage the message that will be displayed to user
     */
    public void display(String displayMessage)
    {
        System.out.println(displayMessage);
    }

    /**
     * Prompt the user for input and parse the response to integer
     *
     * @param prompt the message displayed to user
     * @return the integer that entered by user
     */
    public int getIntInput(String prompt) throws NumberFormatException
    {
        String result = getStringInput(prompt);
        return Integer.parseInt(result);
    }

    /**
     * Prompt user for input and return entered values as string
     *
     * @param prompt the message displayed to user
     * @return the user's input as string
     */
    public String getStringInput(String prompt)
    {
        System.out.println(prompt);
        return this.INPUT.nextLine();
    }
}
