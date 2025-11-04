/*
* Class: CMSC203
* Instructor: Gary Thai
* Description: keeps the information about the property of the city, owner, rent, and name
* Due: 11/03/2025
 * Platform/compiler: IntelliJ IDEA CE
 * I pledge that I have completed the programming
assignment independently.
 * I have not copied the code from a student or any source.
 * I have not given my code to any student.
* Print your Name here: David Sandoval
*/


public class Property {
    private String propertyName, city, owner;
    private double rentAmount;
    private Plot plot;

    /**
     * the constructor of the plot
     *
     * @param propertyName name of the property
     * @param city of any named city
     * @param rentAmount rent ammount
     * @param owner the name of the owner
     */

    public Property(String propertyName, String city, double rentAmount, String owner) {
        this(propertyName, city, rentAmount, owner, 0, 0, 1, 1);
    }

    /**
     * the consturctor of plot that gets into specfics
     *
     * @param propertyName name of the property
     * @param city location of property
     * @param rentAmount total rent of the month
     * @param owner Owner of the property
     * @param x coordinate of the plot
     * @param y coordinate of the plot
     * @param width width of the plot
     * @param depth depth of the plot
     */

    public Property(String propertyName, String city, double rentAmount, String owner,
                    int x, int y, int width, int depth) {
        this.propertyName = propertyName;
        this.city = city;
        this.rentAmount = rentAmount;
        this.owner = owner;
        this.plot = new Plot(x, y, width, depth);
    }


    public String getPropertyName() { return propertyName; }
    public String getCity() { return city; }
    public String getOwner() { return owner; }
    public double getRentAmount() { return rentAmount; }
    public Plot getPlot() { return plot; }

    @Override
    public String toString() {
        return propertyName + "," + city + "," + owner + "," + rentAmount;
    }
}


