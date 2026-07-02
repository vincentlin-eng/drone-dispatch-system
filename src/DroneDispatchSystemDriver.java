/**
 * The main driving class to the DroneDispatchSystem.
 *
 * @author Xingyu Lin
 * @version 1.0 - created a main method
 */
public class DroneDispatchSystemDriver
{
    /**
     * Main method, this is where execution starts
     *
     * @param args command line arguments
     */
    public static void main(String[] args)
    {
        // creating an object of the DroneDispatchSystem class so that we can
        // call the run method
        DroneDispatchSystem droneDispatchSystem = new DroneDispatchSystem();

        droneDispatchSystem.run();

    }
}