import java.util.ArrayList;

/**
 * Represents a box parcel in the drone dispatch system.
 *
 * @author Xingyu Lin
 * @version 1.0 - created the basic scaffold for the Box class
 * <p>1.1 - added the addContent method to add content to the box
 * and also added the isFull method to check if the box is full</p>
 * <p>1.2 - added the determineFlightCategory method to
 * determine the flight category based on the contents of the box</p>
 * <p>1.3 - added the calculateCost method to
 * calculate the total cost of the box</p>
 */
public class Box extends Parcel
{
    private final int MAX_CONTENTS = 5;
    private ArrayList<BoxContent> contents;

    /**
     * default constructor that creates an empty box.
     *
     */
    public Box()
    {
        super();
        contents = new ArrayList<BoxContent>();
    }

    /**
     *Construct the box with specified list of contents
     *
     * <p>
     *     Each item is added using @link{ #addContent(BoxContent)}.
     *     This ensures that the item is valid and not exceeds the max capacity
     * </p>
     */
    public Box(ArrayList<BoxContent> contents, FlightCategory flightCategory,
               double totalCost)
    {
        super(flightCategory, totalCost);

        this.contents = new ArrayList<BoxContent>();

        if (contents != null)
        {
            for (int i = 0; i < contents.size(); i++)
            {
                addContent(contents.get(i));
            }
        }
    }

    /**
     * add the item into box
     * and check if the box is full or item is invalid.
     *
     * @param content the content that will be added into box
     * @return return true if the content is successfully added into box.
     * else, return false.
     */
    public boolean addContent(BoxContent content)
    {
        if (content == null || this.isFull(this.contents))
        {
            return false;
        }

        this.contents.add(content);
        return true;
    }

    /**
     * Traverse tha Box Arraylist and calculate the total cost of the box
     *
     */
    @Override
    public void calculateCost()
    {
        double totalCost = BASE_PRICE;

        for (int i = 0; i < this.contents.size(); i++)
        {
            BoxContent content = this.contents.get(i);

            if (content == BoxContent.LIQUIDS)
            {
                totalCost = totalCost + 2.50;
            }
            else if (content == BoxContent.ELECTRONICS)
            {
                totalCost = totalCost + 3.50;
            }
            else
            {
                totalCost = totalCost + 2.00;
            }

        }
        this.totalCost = totalCost;

    }

    /**
     * Based on the contents in box to determine the FlightCategory
     *
     */
    @Override
    public void determineFlightCategory()
    {
        FlightCategory category = FlightCategory.STANDARD;

        for (int i = 0; i < this.contents.size(); i++)
        {
            BoxContent content = this.contents.get(i);

            if (content == BoxContent.ELECTRONICS ||
                    content == BoxContent.LIQUIDS)
            {
                category = FlightCategory.HAZARDOUS;
            }
            else if ((content == BoxContent.GLASSWARE ||
                    content == BoxContent.PERISHABLES) &&
                    category != FlightCategory.HAZARDOUS)
            {
                category = FlightCategory.FRAGILE;
            }
        }

        this.flightCategory = category;
    }

    /**
     * getter method for contents
     */
    public ArrayList<BoxContent> getContents()
    {
        return this.contents;
    }

    /**
     * getter method for max capacity
     */
    public int getMaxContents()
    {
        return this.MAX_CONTENTS;
    }

    /**
     * check if the box is full
     *
     * @param contents the box arraylist
     * @return if it is full, return false. else, return true.
     */
    public boolean isFull(ArrayList<BoxContent> contents)
    {
        if (contents.size() >= MAX_CONTENTS)
        {
            return true;
        }
        return false;
    }

    /**
     * setter method for contents
     */
    public void setContents(ArrayList<BoxContent> contents)
    {
        if (contents != null)
        {
            this.contents = contents;
        }
    }

    /**
     * Override the toString method to provide a string representation
     * of the box.
     */
    @Override
    public String toString()
    {
        String result = "\n" + "Box: " + "\n"
                 + "Box Cost: $" + this.totalCost + "\n"
                + "Box Flight Category: " + this.flightCategory + "\n"
                + "Box Contents: ";

        for (int i = 0; i < this.contents.size(); i++)
        {
            if (i != 0)
            {
                result = result + ", ";
            }

            result  = result + this.contents.get(i);
        }
        return result;
    }
}
