/**
 * This is the Parcel class which is the parent class of Box and Envelope.
 * It contains the common attributes and methods for both Box and Envelope.
 * The Parcel class is an abstract class,
 * which means it cannot be instantiated directly.
 *
 * @author Xingyu Lin
 * @version 1.0 - created the basic scaffold for the Parcel class
 * <p>1.1 - determineFlightCategory method to
 * determine the flight category of the parcel</p>
 * <p>1.2 - calculateCost method to calculate the total cost of the parcel</p>
 */
public abstract class Parcel
{
    protected FlightCategory flightCategory;
    protected double totalCost;
    protected final double BASE_PRICE = 11.50;

    /**
     * default constructor that initializes the flight category to STANDARD
     * and total cost to the base price.
     */
    public Parcel()
    {
        this.flightCategory = FlightCategory.STANDARD;
        this.totalCost = BASE_PRICE;
    }

    /**
     * parameterized constructor that initializes
     * the flight category and total cost
     *
     * @param flightCategory the flight category of the parcel
     * @param totalCost      the total cost of the parcel
     */
    public Parcel(FlightCategory flightCategory, double totalCost)
    {
        if (flightCategory != null)
        {
            this.flightCategory = flightCategory;
        }
        else
        {
            this.flightCategory = FlightCategory.STANDARD;
        }
        if (totalCost >= BASE_PRICE)
        {
            this.totalCost = totalCost;
        }
        else
        {
            this.totalCost = BASE_PRICE;
        }
    }

    /**
     * calculates the total cost of the parcel. The cost is determined by the
     * type of the parcel and its contents.
     * The specific calculation is implemented
     * in the subclasses since they have different attributes and
     * cost calculation methods.
     */
    public abstract void calculateCost();

    /**
     * determines the flight category of the parcel based on its contents.
     * The specific criteria for determining the flight category
     * are implemented in the subclasses since they have different attributes
     * and criteria for categorization.
     */
    public abstract void determineFlightCategory();

    /**
     * getter method for base price
     *
     * @return the base price of the parcel
     */
    public double getBasePrice()
    {
        return this.BASE_PRICE;
    }

    /**
     * getter method for flight category
     *
     * @return the flight category of the parcel
     */
    public FlightCategory getFlightCategory()
    {
        return this.flightCategory;
    }

    /**
     * getter method for total cost
     *
     * @return the total cost of the parcel
     */
    public double getTotalPrice()
    {
        return this.totalCost;
    }

    /**
     * sets the flight category of the parcel
     *
     * @param flightCategory the flight category to set for the parcel
     */
    public void setFlightCategory(FlightCategory flightCategory)
    {
        if (flightCategory != null)
        {
            this.flightCategory = flightCategory;
        }
    }

    /**
     * sets the total cost of the parcel
     *
     * @param totalCost the total cost to set for the parcel
     */
    public void setTotalCost(double totalCost)
    {
        if (totalCost >= BASE_PRICE)
        {
            this.totalCost = totalCost;
        }
    }

    /**
     * returns a string representation of the parcel, including its type,
     * flight category, and total cost. The specific format of the string is
     * implemented in the subclasses since they have different attributes and
     * information to display.
     *
     * @return a string representation of the parcel
     */
   
}
