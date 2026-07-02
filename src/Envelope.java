/**
 * represents a envelope parcel in drone dispatch system
 *
 * @author Xingyu Lin
 * @version 1.0 - created the basic scaffold for the Envelope class
 * <p>1.1 - added the determineFlightCategory method to
 * determine the flight category based on the feature of the envelope</p>
 * <p>1.2 - added the calculateCost method to
 * calculate the total cost of the envelope</p>
 */
public class Envelope extends Parcel
{
    private EnvelopeFeature feature;

    /**
     * default constructor that creates a standard envelope
     */
    public Envelope()
    {
        super();
        this.feature = EnvelopeFeature.STANDARD;
    }

    /**
     * Construct an envelope with a specific feature
     *
     * @param feature the feature of the envelope
     * @param flightCategory the flight category of the envelope
     * @param totalCost the total cost of the envelope，
     *                  which should be at least the base price
     */
    public Envelope(EnvelopeFeature feature, FlightCategory flightCategory,
                    double totalCost)
    {
        super(flightCategory, totalCost);

        if (feature == null)
        {
            this.feature = EnvelopeFeature.STANDARD;
        }
        else
        {
            this.feature = feature;
        }
    }

    /**
     * calculate the total cost of the envelope.
     *
     * @return the total cost of envelope
     */
    @Override
    public void calculateCost()
    {
        double totalCost = BASE_PRICE;

        if (this.feature == EnvelopeFeature.STANDARD)
        {
            totalCost += 4.00;
        }
        else if (this.feature == EnvelopeFeature.CONFIDENTIAL ||
                this.feature == EnvelopeFeature.WATERPROOF)
        {
            totalCost += 5.20;
        }
        else
        {
            totalCost += 6.80;
        }
        this.totalCost = totalCost;
    }

    /**
     * determine the FlightCategory of the envelope based on their feature.
     *
     * @return the FlightCategory of the envelope
     */
    @Override
    public void determineFlightCategory()
    {
        if (this.feature == EnvelopeFeature.TAMPER_EVIDENT ||
                this.feature == EnvelopeFeature.WATERPROOF)
        {
            this.flightCategory = FlightCategory.HAZARDOUS;
        }
        else if (this.feature == EnvelopeFeature.CONFIDENTIAL)
        {
            this.flightCategory = FlightCategory.FRAGILE;
        }
        else
        {
            this.flightCategory = FlightCategory.STANDARD;
        }
    }

    /**
     * gets the feature of the envelope
     *
     * @return the envelope feature
     */
    public EnvelopeFeature getFeature()
    {
        return this.feature;
    }

    /**
     * sets the feature of the envelope
     *
     * @param feature the new envelope feature
     */
    public void setFeature(EnvelopeFeature feature)
    {
        if (feature != null)
        {
            this.feature = feature;
        }
    }

    /**
     * Returns the envelope details as a string
     * @return the envelope details
     */
    @Override
    public String toString()
    {
        String result =  "\n" + "Envelope: " + "\n" +
                "Envelope Cost: $" + this.getTotalPrice() + "\n"
                + "Envelope Feature is: " + this.feature + "\n"
                + "Envelope Flight Category: " + this.getFlightCategory();

        return result;
    }
}
