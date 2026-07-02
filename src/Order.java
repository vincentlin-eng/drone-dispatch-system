import java.util.ArrayList;

/**
 * represents order in drone dispatch system
 *
 * @author Xingyu Lin
 * @version 1.0
 * <p>1.1 - created the basic scaffold for the Order class</p>
 * <p>1.2 - added the addParcel method to add a parcel to the order
 * and also the isFull method to check if the order is full</p>
 * <p>1.3 - added the calculateTotalCost method to calculate
 * the total cost of the order</p>
 * <p>1.4 - added the determineFlightCategory method to
 * determine the flight category of the order</p>
 */
public class Order
{
    private Customer customer;
    private String deliveryAddress;
    private ArrayList<Parcel> parcels;
    private final int MAXIMUM_PARCELS = 5;
    private double totalCost;
    private FlightCategory flightCategory;

    /**
     * default constructor that creates an empty order.
     */
    public Order()
    {
        this.customer = new Customer();
        this.deliveryAddress = "";
        this.parcels = new ArrayList<Parcel>();
        this.flightCategory = FlightCategory.STANDARD;
    }

    /**
     * constructor with a specified customer and delivery address.
     *
     * @param customer the customer who placed the order
     * @param deliveryAddress the delivery address for the order
     */
    public Order(Customer customer, String deliveryAddress)
    {
        this.customer = customer;
        this.deliveryAddress = deliveryAddress;
        this.parcels = new ArrayList<Parcel>();
        this.flightCategory = FlightCategory.STANDARD;
    }

    /**
     * Construct an order with specified customer, delivery address
     * and list of parcels. Overloaded constructor
     * that adds the flight category.
     *
     * @param customer the customer who placed the order
     * @param deliveryAddress the delivery address for the order
     * @param flightCategory the flight category of the order
     */
    public Order(Customer customer, String deliveryAddress,
                 FlightCategory flightCategory)
    {
        this.customer = customer;
        this.deliveryAddress = deliveryAddress;
        this.parcels = new ArrayList<Parcel>();
        this.flightCategory = flightCategory;
    }

    /**
     * Adds a parcel to the order if the parcel is valid and order is not full
     *
     * @param parcel the parcel needed to be added
     * @return true if the parcel is added successfully, false otherwise
     */
    public boolean addParcel(Parcel parcel)
    {
        if (parcel == null || isFull())
        {
            return false;
        }
        this.parcels.add(parcel);
        return true;
    }

    /**
     * calculates the total price of the order by summing up the cost of
     * each parcel in the order. The cost of each parcel is determined
     * by its type, but we can use the getCost method in Parcel class
     * to get the cost of each parcel, which will automatically call
     * the overridden getCost method in Box and Envelope class
     * to calculate the cost based on the type of parcel.
     */
    public void calculateTotalCost()
    {
        double total = 0.0;

        for (Parcel parcel: this.parcels)
        {
            total += parcel.getTotalPrice();
        }
        this.totalCost = total;
    }

    /**
     * The flight category of the order is determined
     * by the most restrictive flight category among the parcels.
     */
    public void determineFlightCategory()
    {
        FlightCategory category = FlightCategory.STANDARD;

        for (Parcel parcel: this.parcels)
        {
            if (parcel.getFlightCategory() == FlightCategory.HAZARDOUS)
            {
                category = FlightCategory.HAZARDOUS;
            }
            else if (parcel.getFlightCategory() == FlightCategory.FRAGILE &&
            category != FlightCategory.HAZARDOUS)
            {
                category = FlightCategory.FRAGILE;
            }
        }

        this.flightCategory = category;
    }

    /**
     * getter method for customer
     * @return the customer who placed the order
     */
    public Customer getCustomer()
    {
        return this.customer;
    }

    /**
     * getter method for delivery address
     * @return the delivery address for the order
     */
    public String getDeliveryAddress()
    {
        return this.deliveryAddress;
    }

    /**
     * getter method for flight category
     * @return the flight category of the order
     */
    public FlightCategory getFlightCategory()
    {
        return this.flightCategory;
    }

    /**
     * getter method for maximum parcels
     * @return the maximum number of parcels allowed in an order
     */
    public int getMaximumParcels()
    {
        return this.MAXIMUM_PARCELS;
    }

    /**
     * getter method for parcels
     * @return the list of parcels in the order
     */
    public ArrayList<Parcel> getParcels()
    {
        return this.parcels;
    }

    /**
     * getter method for total Cost
     * @return the total cost of the order
     */
    public double getTotalCost()
    {
        return this.totalCost;
    }

    /**
     *  determine whether the order is full
     *
     * @return boolean value indicating whether
     * the order has reached the maximum number of parcels
     */
    public boolean isFull()
    {
        if (this.parcels.size() >= MAXIMUM_PARCELS)
        {
            return true;
        }
        return false;
    }

    /**
     * sets the customer for the order
     */
    public void setCustomer(Customer customer)
    {
        this.customer = customer;
    }

    /**
     * sets the delivery address for the order
     */
    public void setDeliveryAddress(String deliveryAddress)
    {
        this.deliveryAddress = deliveryAddress;
    }

    /**
     * sets the flight category for the order
     */
    public void setFlightCategory(FlightCategory flightCategory)
    {
        this.flightCategory = flightCategory;
    }

    /**
     * sets the parcels for the order
     */
    public void setParcels(ArrayList<Parcel> parcels)
    {
        this.parcels = parcels;
    }

    /**
     * sets the total cost for the order
     */
    public void setTotalCost(double totalCost)
    {
        this.totalCost = totalCost;
    }

    /**
     * returns a string representation of the order, including customer name,
     * delivery address, number of parcels and details of parcels using
     * box and envelope toString method in the order.
     */
    @Override
    public String toString()
    {
        String result = "Customer Name: "
                + this.customer.getCustomerName() + "\n"
                + "Customer Contact Number: "
                + this.customer.getCustomerNumber() + "\n"
                + "Delivery Address: " + this.deliveryAddress + "\n"
                + "Number of Parcels: " + this.parcels.size() + "\n"
                + "Total Price: $" + this.totalCost + "\n"
                + "Order Flight Category: " + this.flightCategory + "\n"
                + "Parcel Details:\n"
                + "----------------\n";


        for (Parcel parcel: this.parcels)
        {
            result += parcel.toString() + "\n";
        }
        return result;
    }
}
