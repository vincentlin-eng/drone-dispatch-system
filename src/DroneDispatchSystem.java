import java.util.ArrayList;
/**
 * This is a manager class for the system. It is used to manage the system
 * and provide some basic functions.
 *
 * @author Xingyu Lin
 * @version 1.0 - created the basic scaffold for the DroneDispatchSystem class
 * <p>1.1 - write scaffold of run method,
 * implement displayWelcomeMessage and displayMenu</p>
 * <p>1.2 - added the addNewOrder method to add new orders to the system,
 * also implement the createParcel, getIntInput and getStringInput method</p>
 * <p>1.3 - add the handleDelivery method to handle the delivery of orders</p>
 * <p>1.4 - add the printAllOrders method to print all orders in the system</p>
 * <p>1.5 - add the displayStatistics method to display the
 * statistics of the system</p>
 * <p>1.6 - add the displayOrdersByCustomerInformation method to display orders
 * based on the customer information</p>
 *
 */
public class DroneDispatchSystem
{
    private ArrayList<Order> orders;
    private ArrayList<Order> historyOrders;
    private ConsoleIO console;

    /**
     *  default constructor that initialise the system with empty order list
     *  and consoleIO
     */
    public DroneDispatchSystem()
    {
        this.orders = new ArrayList<Order>();
        this.historyOrders = new ArrayList<Order>();
        this.console = new ConsoleIO();
    }

    /**
     *  constructor that initialise the system with provided order list
     *  and consoleIO
     *
     * @param orders the list of orders to be managed by the system
     * @param historyOrders the list of delivered orders in the system
     * @param console the ConsoleIO instance for handling input
     *                and output operations
     */
    public DroneDispatchSystem(ArrayList<Order> orders,
                               ArrayList<Order> historyOrders,
                               ConsoleIO console)
    {
        this.orders = orders;
        this.historyOrders = historyOrders;
        this.console = console;
    }

    /**
     * Add a new order to the system,
     * which will prompt user for the customer's name, contact number,
     * delivery address and the number of parcels in the order.
     * It then creates customer and order objects with the provided information
     * and add the order to the orders list.
     * If the input is invalid,
     * it will display a message to console and prompt user for input again.
     */
    private void addNewOrder()
    {
        String customerName = getCustomerNameInput("Please enter " +
                "the customer's name: " +
                "(cannot be empty and cannot contain digits): ");
        String customerNumber = getCustomerNumberInput("Please enter " +
                "the customer's contact number: " +
                "(must contain 8-15 digits and may start with a plus sign): ");

        String deliveryAddress = getStringInput("Please enter " +
                "the delivery address: ");

        Customer customer = new Customer(customerName, customerNumber);
        Order order = new Order(customer, deliveryAddress);


        int numParcels = getIntInput("Please enter the number of parcels " +
                "in the order: (choose 1-5)", 1, order.getMaximumParcels());


        for (int i = 0; i < numParcels; i++)
        {
            console.display("Creating parcel " + (i + 1)
                    + " of " + numParcels);

            Parcel newParcel = createParcel();
            order.addParcel(newParcel);
        }

        order.calculateTotalCost();

        order.determineFlightCategory();

        this.orders.add(order);

        console.display("Order added successfully!");
    }

    /**
     * Creates a new box parcel, and prompts the user for the box contents.
     * The user will be prompted to enter the number of items in the box,
     * and then for each item, the user will be prompted to select
     * the item type from available options.
     * The method will validate the user input
     * and ensure that the number of items does not exceed
     * the maximum allowed for a box.
     * It will also validate the item type input
     * and ensure that it is one of the allowed types.
     * The method will return the created box parcel.
     */
    private Box createBox()
    {
        Box box = new Box();

        int capacity = getIntInput("Please enter the number of items " +
                        "in the box: (choose 1-5)",
                1, box.getMaxContents());

        for (int i = 0; i < capacity; i++)
        {
            displayBoxContentOptions();

            int contentType = getIntInput("Please choose the content type" +
                    " for item " + (i + 1) + " (choose 1-6): ", 1, 6);

            switch (contentType)
            {
                case 1:
                    box.addContent(BoxContent.CLOTHES);
                    break;
                case 2:
                    box.addContent(BoxContent.DOCUMENTS);
                    break;
                case 3:
                    box.addContent(BoxContent.GLASSWARE);
                    break;
                case 4:
                    box.addContent(BoxContent.PERISHABLES);
                    break;
                case 5:
                    box.addContent(BoxContent.ELECTRONICS);
                    break;
                case 6:
                    box.addContent(BoxContent.LIQUIDS);
                    break;
            }
        }

        // based on the contents in box to update flight category
        box.determineFlightCategory();
        // based on the  contents in box to calculate total cost and update it
        box.calculateCost();

        return box;
    }

    /**
     * Creates a new envelope parcel, and prompts the user for the envelope
     * features. The user will be prompted to select the envelope type from
     * available options. The method will validate the user input
     * and ensure that it is one of the allowed types.
     * The method will return the created
     * envelope parcel.
     */
    private Envelope createEnvelope()
    {
        Envelope envelope = new Envelope();

        displayEnvelopeFeatureOptions();

        int featureType = getIntInput("Please choose the envelope feature" +
                "(1-4): ", 1, 4);

        switch (featureType)
        {
            case 1:
                envelope.setFeature(EnvelopeFeature.STANDARD);
                break;
            case 2:
                envelope.setFeature(EnvelopeFeature.CONFIDENTIAL);
                break;
            case 3:
                envelope.setFeature(EnvelopeFeature.TAMPER_EVIDENT);
                break;
            case 4:
                envelope.setFeature(EnvelopeFeature.WATERPROOF);
                break;
        }

        // based on the contents in envelope to update flight category
        envelope.determineFlightCategory();
        // based on the contents in envelope
        // to calculate total cost and update it
        envelope.calculateCost();

        return envelope;
    }

    /**
     * create a new parcel, based on the user input for the parcel type.
     * And then call the helper method to get the parcel information
     * based on the parcel type. And return the created parcel.
     */
    private Parcel createParcel()
    {
        int ParcelType = getIntInput("Please choose the parcel type: " +
                "1. Box, 2. Envelope", 1, 2);

        switch (ParcelType)
        {
            case 1:
                return createBox();
            case 2:
                return createEnvelope();
            default:
                console.display("Invalid parcel type. Please choose again.");
                return createParcel();
        }
    }

    /**
     * Box content options
     */
    private void displayBoxContentOptions()
    {
        String boxContentOptions = """
                Please choose the box content type:
                1. Clothes
                2. Documents
                3. glassware
                4. perishables
                5. electronics
                6. liquids
                """;

        console.display(boxContentOptions);
    }

    /**
     * Envelope feature options
     */
    private void displayEnvelopeFeatureOptions()
    {
        String envelopeFeatureOptions = """
                Please choose the envelope feature:
                1. Standard
                2. Confidential
                3. Tamper-evident
                4. Waterproof
                """;

        console.display(envelopeFeatureOptions);
    }

    /**
     * display the menu to user, which includes the following options:
     * 1. Add a new order
     * 2. Handle delivery
     * 3. Print all orders
     * 4. Exit
     * <p>
     * The menu will be displayed until the user choose to exit the system.
     */
    public void displayMenu()
    {
        String menu = """
                Please choose an option:
                1. Add a new order
                2. Handle delivery
                3. Print all orders
                4. Display statistics
                5. Display orders by customer information
                6. Exit
                """;

        console.display(menu);
    }

    /**
     * display the orders searched by customer name,
     * customer contact number or delivery address,
     * which will call the searchOrdersByCustomerInformation method
     * to get the orders information based on the input customer information,
     * and then display the information to console.
     */
    public void displayOrdersByCustomerInformation()
    {
        String keyWord = getStringInput(
                "Please enter the customer's name " +
                        "or contact number or delivery address " +
                "to search for their orders: ");

        String ordersInformation =
                searchOrdersByCustomerInformation(keyWord);

        if (!ordersInformation.equals(""))
        {
            console.display(ordersInformation);
        }
    }

    /**
     * display the information of orders in the list, which will be used to
     * display the current orders and history orders in the system.
     *
     */
    public void displayOrdersList(ArrayList<Order> orders,
                                  String displayTypeOfOrdersMessage)
    {
        String result = generateOrdersListString(orders,
                displayTypeOfOrdersMessage);

        console.display(result);
    }

    /**
     * display the statistics of the system,
     * which will create two order summary
     * objects for current orders and history orders, and then using the
     * toString method in order summary to get the statistics information of
     * two orders list.
     *
     */
    public void displayStatistics()
    {
        OrderSummary currentOrders = new OrderSummary
                (this.orders, "Current Orders Summary");
        OrderSummary historyOrders = new OrderSummary
                (this.historyOrders, "History Orders Summary");

        console.display(currentOrders.toString());
        console.display(historyOrders.toString());
    }

    /**
     * display a welcome message to user when the system is run
     */
    public void displayWelcomeMessage()
    {
        String welcomeMessage = """
                Welcome to the Delivery Management System!
               
                This system allows you to manage delivery orders 
                using drone efficiently.
                
                You can add new orders, handle deliveries, 
                and print all orders in the system.
               
                """;

        console.display(welcomeMessage);
    }

    /**
     * generate a string containing the information of all orders in the list,
     * which will be used to display the orders information to console.
     * If there is no order in the list, we will display a message to console.
     */
    private String generateOrdersListString(ArrayList<Order> orders,
                                         String displayTypeOfOrdersMessage)
    {
        String result = displayTypeOfOrdersMessage + "\n";

        if (orders.size() == 0)
        {
            result = result + "No orders in the system." + "\n";
        }
        else
        {
            for (int i = 0; i < orders.size(); i++)
            {
                result = result + "------------------------" + "\n";
                result = result + "This is the" + " order: " + (i + 1) + "\n";
                Order order = orders.get(i);
                result = result + "\n" + order + "\n";
            }
        }
        return result;
    }

    /**
     * getter method for console
     */
    public ConsoleIO getConsole()
    {
        return this.console;
    }

    /**
     * Gets a valid customer name from user input
     *
     * @param prompt the message displayed to user
     * @return the valid customer name entered by user
     */
    private String getCustomerNameInput(String prompt)
    {
        String customerName = "";
        boolean isValid = false;

        do
        {
            customerName = console.getStringInput(prompt);
            customerName = customerName.trim();

            if (!isValidCustomerName(customerName))
            {
                console.display("Invalid customer name. " +
                        "Please enter a valid customer name." +
                        "A valid customer's name cannot be empty " +
                        "and cannot contain digits.");
            }
            else
            {
                isValid = true;
            }
        }
        while(!isValid);

        return customerName;
    }

    /**
     * Gets a valid customer contact number from user input
     *
     * @param prompt the message displayed to user
     * @return the valid customer contact number entered by user
     */
    private String getCustomerNumberInput(String prompt)
    {
        String customerNumber = "";
        boolean isValid = false;

        do
        {
            customerNumber = console.getStringInput(prompt);

            if (!isValidCustomerNumber(customerNumber))
            {
                console.display("Invalid contact number. " +
                        "Please enter a valid contact number." +
                        "with 8-15 digits and may start with a plus sign.");
            }
            else
            {
                isValid = true;
            }
        }
        while(!isValid);

        return customerNumber;
    }

    /**
     * getter method for historyOrders arraylist
     */
    public ArrayList<Order> getHistoryOrders()
    {
        return this.historyOrders;
    }

    /**
     * getIntInput method is used to get the user input for menu options,
     * this is a helper method for input validation.
     * which will be used in the run method to determine which function to run.
     * The method will prompt the user for the input
     * and return the integer value entered by the user.
     * If the input is not a valid integer,
     * it will throw a NumberFormatException,
     * If the input is not in the range of 1-4,
     * it will display a message to console and prompt user for input again.
     *
     * @param prompt the message displayed to user
     * @param min the minimum valid integer value
     * @param max the maximum valid integer value
     * @return the valid integer input entered by user
     */
    private int getIntInput(String prompt, int min, int max)
    {
        int userInput = -1;
        boolean isValid = false;

        do
        {
            try
            {
                userInput = console.getIntInput(prompt);

                if (userInput < min || userInput > max)
                {
                    console.display("Invalid input. " +
                            "Please enter a number between "
                            + min + " and " + max + ".");
                }
                else
                {
                    isValid = true;
                }
            }
            // when the input is not a valid integer,
            // cannot be parsed to integer
            catch (NumberFormatException e)
            {
                console.display("Invalid input. " +
                        "Please enter a valid integer.");
            }
        }
        while(!isValid);

        return userInput;
    }

    /**
     * getter method for orders arraylist
     */
    public ArrayList<Order> getOrders()
    {
        return this.orders;
    }

    /**
     * getStringInput input validation helper method,
     * which will be used to get the user input for
     * customer's name, contact number and delivery address
     * when adding a new order. The method will prompt the user for the input
     * and return the string value entered by the user.
     * If the input is empty, it will display a message to console
     * and prompt user for input again.
     */
    private String getStringInput(String prompt)
    {
        String userInput;
        boolean isValid = false;

        do
        {
            userInput = console.getStringInput(prompt);

            if (userInput.trim().equals(""))
            {
                console.display("Input cannot be empty. " +
                        "Please enter a valid input.");
            }
            else
            {
                isValid = true;
            }

        }
        while(!isValid);

        return userInput;
    }

    /**
     * handling the delivery order, prioritise the longest time order and
     * display the order information to console
     * <p>
     * In arraylist orders, the longest time order is the first one,
     * so we can directly get the first order and display the information.
     * </p>
     *
     * <p>
     * And then, the delivered order will be added to history arraylist,
     * which is used to store the delivered orders, in case we need to
     * check the history orders in the future.
     * </p>
     *
     * <p>
     * Also, we need to remove the delivered order from the list.
     * If there is no order in the list, we will display a message to console.
     * </p>
     */
    public void handleDelivery()
    {
        if (orders.size() == 0)
        {
            console.display("No orders to deliver.");
            return;
        }

        Order longestTimeOrder = orders.get(0);

        console.display("Delivering the following order: ");
        console.display(longestTimeOrder.toString());

        historyOrders.add(longestTimeOrder);
        // Remove the delivered order from the list
        orders.remove(longestTimeOrder);
    }

    /**
     * Check whether the customer's name is valid
     * A valid customer's name cannot be empty and cannot contain digits
     *
     * @param customerName the customer's name to validate
     * @return true if the customer's name is valid, false otherwise
     */
    private boolean isValidCustomerName(String customerName)
    {
        boolean isValid = true;

        customerName = customerName.trim();

        if (customerName.equals(""))
        {
            isValid = false;
        }
        else
        {
            for (int i = 0; i < customerName.length(); i++)
            {
                char currentChar = customerName.charAt(i);

                if (currentChar >= '0' && currentChar <= '9')
                {
                    isValid = false;
                }
            }
        }

        return isValid;
    }

    /**
     *  Check whether the customer's contact number is valid,
     *  A valid contact number can contain digits
     *  and may start with a plus sign. And followed by 8-15 digits.
     *
     * @param customerNumber the contact number to validate
     * @return true if the contact number is valid, false otherwise
     */
    private boolean isValidCustomerNumber(String customerNumber)
    {
        boolean isValid = true;
        int digitCount = 0;

        customerNumber = customerNumber.trim();

        if (customerNumber.equals(""))
        {
            isValid = false;
        }
        else
        {
            for (int i = 0; i < customerNumber.length(); i++)
            {
                char currentChar = customerNumber.charAt(i);

                if (currentChar == '+')
                {
                    if (i != 0)
                    {
                        isValid = false;
                    }
                }
                else if (!(currentChar >= '0' && currentChar <= '9'))
                {
                    isValid = false;
                }
                else
                {
                    digitCount += 1;
                }
            }
            if (digitCount < 8 || digitCount > 15)
            {
                isValid = false;
            }
        }

        return isValid;
    }

    /**
     * using displayOrdersList helper method to display
     * the information of all orders in the system,
     * including the current orders and history orders.
     * If there is no order in the list, we will display a message to console.
     * Otherwise, we will display the information of each order,using the order
     * toString method to get the information of the order
     * and display it to console.
     */
    public void printAllOrders()
    {
        console.display("All orders in the system: " + "\n");

        displayOrdersList(orders, "Current orders in the system: ");
        displayOrdersList(historyOrders, "History orders in the system: ");
    }

    /**
     *  run the system, which will display a menu to user
     *  and prompt user for input to choose the function to run
     *  The menu will be displayed until the user choose to exit the system.
     *  The menu will include the following options:
     *  1. Add a new order
     *  2. Handle delivery
     *  3. Print all orders
     *  4. Display statistics
     *  5. Display orders by customer information
     *  6. Exit
     */
    public void run()
    {
        displayWelcomeMessage();

        int userInput;
        final int MAXIMUM_OPTIONS = 6;

        do
        {
            displayMenu();

            userInput = getIntInput("Please choose an option(1-6): ",
            1, MAXIMUM_OPTIONS);

            switch (userInput)
            {
                case 1:
                    addNewOrder();
                    break;
                case 2:
                    handleDelivery();
                    break;
                case 3:
                    printAllOrders();
                    break;
                case 4:
                    displayStatistics();
                    break;
                case 5:
                    displayOrdersByCustomerInformation();
                    break;
                case 6:
                    console.display("Exiting the system. Goodbye!");
                    break;
            }
        }
        while(userInput != 6);
    }

    /**
     * search for orders based on the customer's name,
     * customer's contact number or delivery address
     * and return details of a list of orders.
     *
     * <p>
     *      The method will traverse the orders list
     *      and check if the customer's name,
     *      customer's contact number or delivery address
     *      matches the input name. If there is a match,
     *      the order information will be added
     *      to the result string.
     * </p>
     *
     * @param keyWord the information of the customer to search for
     * @return a string containing the details of
     * the orders found for the customer
     */
    public String searchOrdersByCustomerInformation(String keyWord)
    {
        String result = "";

        for (int i = 0; i < this.orders.size(); i++)
        {
            Order order = this.orders.get(i);

            if (order.getCustomer().getCustomerName().equals(keyWord) ||
                order.getCustomer().getCustomerNumber().equals(keyWord) ||
            order.getDeliveryAddress().equals(keyWord))
            {
                result = result + order + "(existing orders)" + "\n";
            }
        }

        for (int i = 0; i < this.historyOrders.size(); i++)
        {
            Order order = this.historyOrders.get(i);

            if (order.getCustomer().getCustomerName().equals(keyWord) ||
                    order.getCustomer().getCustomerNumber().equals(keyWord) ||
                    order.getDeliveryAddress().equals(keyWord))
            {
                result = result + order + "(delivered orders)" + "\n";
            }
        }

        if (!result.equals(""))
        {
            console.display("Orders found for customer: " + keyWord);
        }
        else
        {
            console.display("No orders found for customer: " + keyWord);
        }
        return result;
    }

    /**
     * setter method for console
     */
    public void setConsole(ConsoleIO console)
    {
        if (console != null)
        {
            this.console = console;
        }
    }

    /**
     * setter method for historyOrders arraylist
     */
    public void setHistoryOrders(ArrayList<Order> historyOrders)
    {
        if (historyOrders != null)
        {
            this.historyOrders = historyOrders;
        }
    }

    /**
     * setter method for orders arraylist
     */
    public void setOrders(ArrayList<Order> orders)
    {
        if (orders != null)
        {
            this.orders = orders;
        }
    }

    /**
     * Override the toString method to provide
     * a string representation of the system,
     * which includes the details of each order in the system.
     *
     */
    @Override
    public String toString()
    {
        String result = "Drone Dispatch System: " + "\n";

        result = result + generateOrdersListString(this.orders,
                "Current orders in the system: ") + "\n";

        result = result + generateOrdersListString(this.historyOrders,
                "History orders in the system: ") + "\n";

        return result;
    }
}
