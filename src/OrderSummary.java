import java.util.ArrayList;
/**
 * Represents an order summary for a list of orders
 * in the drone dispatch system.
 *
 * @author Xingyu Lin
 * @version 1.0 - created the basic scaffold for the OrderSummary class
 * <p>1.1 - countTotalParcels method to count the total number of parcels
 * in the orders list</p>
 * <p>1.2 - calculateTotalCostOfOrderList method to
 * calculate the total cost of all orders in specific order list</p>
 * <p>1.3 - countOrdersByFlightCategory method
 * to count orders by flight category in the orders list</p>
 */
public class OrderSummary
{
    private ArrayList<Order> orders;
    private String summaryTitle;

    /**
     * default constructor that creates an empty order summary.
     */
    public OrderSummary()
    {
        this.orders = new ArrayList<Order>();
        this.summaryTitle = "";
    }

    /**
     * constructor with a specified summary title and list of orders.
     *
     * @param orders the list of orders to be included in the summary
     * @param summaryTitle the title of the order summary
     */
    public OrderSummary(ArrayList<Order> orders, String summaryTitle)
    {
        if (orders != null)
        {
            this.orders = orders;
        }
        else
        {
            this.orders = new ArrayList<Order>();
        }

        if (summaryTitle != null)
        {
            this.summaryTitle = summaryTitle;
        }
        else
        {
            this.summaryTitle = "";
        }
    }

    /**
     * calculate the total cost of all orders in specific order list
     * @return the total cost of all orders in specific order list
     */
    public double calculateTotalCostOfOrderList()
    {
        double totalCost = 0.0;

        for (Order order : this.orders)
        {
            totalCost += order.getTotalCost();
        }

        return totalCost;
    }

    /**
     * count orders by flight category in the summary.
     *
     * @param category the flight category to count
     * @return the number of orders in the summary that
     *              belong to the specified flight category
     */
    public int countOrdersByFlightCategory(FlightCategory category)
    {
        int count = 0;

        for (Order order : this.orders)
        {
            if (order.getFlightCategory() == category)
            {
                count += 1;
            }
        }
        return count;
    }

    /**
     * count the total number of parcels in the summary.
     */
    public int countTotalParcels()
    {
        int totalParcels = 0;

        for (Order order : this.orders)
        {
            totalParcels += order.getParcels().size();
        }

        return totalParcels;
    }

    /**
     * getter method for orders
     * @return the list of orders
     */
    public ArrayList<Order> getOrders()
    {
        return this.orders;
    }

    /**
     * getter method for summary title
     * @return the title of the order summary
     */
    public String getSummaryTitle()
    {
        return this.summaryTitle;
    }

    /**
     * setter method for orders
     * @param orders the list of orders to set for the summary
     */
    public void setOrders(ArrayList<Order> orders)
    {
        if (orders != null)
        {
            this.orders = orders;
        }
    }

    /**
     * setter method for summary title
     * @param summaryTitle the title to set for the order summary
     */
    public void setSummaryTitle(String summaryTitle)
    {
        if (summaryTitle != null)
        {
            this.summaryTitle = summaryTitle;
        }
    }

    /**
     * Override the toString method to provide a string representation
     * of the order summary.
     */
    @Override
    public String toString()
    {
        String result = this.summaryTitle;

        result = result
                + "\nTotal number of Orders: " + this.orders.size() + "\n"
                + "Total Parcels: " + countTotalParcels() + "\n"
                + "Total Cost: $" + calculateTotalCostOfOrderList() + "\n"
                + "Number of Orders by Flight Category: \n"
                + "  HAZARDOUS: "
                + countOrdersByFlightCategory(FlightCategory.HAZARDOUS) + "\n"
                + "  FRAGILE: " +
                countOrdersByFlightCategory(FlightCategory.FRAGILE) + "\n"
                + "  STANDARD: " +
                countOrdersByFlightCategory(FlightCategory.STANDARD) + "\n";

        return result;
    }
}
