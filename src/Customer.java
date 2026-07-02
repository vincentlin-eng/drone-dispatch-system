/**
 * represent a customer in drone dispatch system
 *
 * @author Xingyu Lin
 * @version 1.0 - created the basic scaffold for the Customer class
 */
public class Customer
{
    private String customerName;
    private String customerNumber;

    /**
     * default constructor that creates an empty customer
     */
    public Customer()
    {
        customerName = "";
        customerNumber = "";
    }

    /**
     * constructs a customer with a name and a contact number
     *
     * @param customerName the customer's name
     * @param customerNumber the customer's number
     */
    public Customer(String customerName, String customerNumber)
    {
        this.customerName = customerName;
        this.customerNumber = customerNumber;
    }

    /**
     * get customer's name
     *
     * @return the customer's name
     */
    public String getCustomerName()
    {
        return this.customerName;
    }

    /**
     * get customer's contact number
     *
     * @return the customer's contact number
     */
    public String getCustomerNumber()
    {
        return this.customerNumber;
    }

    /**
     *  Sets customer's name
     *
     * @param customerName the new customer's name
     */
    public void setCustomerName(String customerName)
    {
        this.customerName = customerName;
    }

    /**
     * Sets customer's contact number
     *
     * @param customerNumber the new contact number
     */
    public void setCustomerNumber(String customerNumber)
    {
        this.customerNumber = customerNumber;
    }

    /**
     * return customer's details as a string
     *
     * @return the customer details
     */
    @Override
    public String toString()
    {
        return "Customer's name: " + this.customerName +
                ", Contact number: " + this.customerNumber;
    }
}
