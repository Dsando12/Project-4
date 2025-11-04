/*
* Class: CMSC203
* Instructor: Gary Thai
* Description: This class keeps track of all of the plot and the additon to more properties,calulations and see the highest rent
* Due: 11/03/2025
 * Platform/compiler: IntelliJ IDEA CE
 * I pledge that I have completed the programming
assignment independently.
 * I have not copied the code from a student or any source.
 * I have not given my code to any student.
* Print your Name here: David Sandoval
*/



public class ManagementCompany {
    public static final int MAX_PROPERTY = 5;
    private String name, taxID;
    private double mgmFee;
    private Property[] properties;
    private Plot plot;
    /**
     * Constructor for the managemnt company .
     *
     * @param name of the company
     * @param taxID for the company
     * @param mgmFee Management fee %
     */

    public ManagementCompany(String name, String taxID, double mgmFee) {
        this.name = name;
        this.taxID = taxID;
        this.mgmFee = mgmFee;
        this.properties = new Property[MAX_PROPERTY];
        this.plot = new Plot(0, 0, 10, 10);
    }

    public String getName() { return name; }

    public int addProperty(Property p) {
        if (p == null) return -2;


        if (!plot.encompasses(p.getPlot())) return -3;


        for (Property existing : properties) {
            if (existing != null && existing.getPlot().overlaps(p.getPlot())) return -4;
        }


        for (int i = 0; i < MAX_PROPERTY; i++) {
            if (properties[i] == null) {
                properties[i] = p;
                return i;
            }
        }

        return -1;
    }

    public Property getHighestRentPropperty() {
        double maxRent = -1;
        Property highest = null;
        for (Property p : properties) {
            if (p != null && p.getRentAmount() > maxRent) {
                maxRent = p.getRentAmount();
                highest = p;
            }
        }
        return highest;
    }

    public double getTotalRent() {
        double total = 0;
        for (Property p : properties) {
            if (p != null) total += p.getRentAmount();
        }
        return total;
    }

    public int getPropertiesCount() {
        int count = 0;
        for (Property p : properties) {
            if (p != null) count++;
        }
        return count;
    }

    public Plot getPlot() { return plot; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("List of the properties for ").append(name)
                .append(", taxID: ").append(taxID).append("\n")
                .append("______________________________________________________\n");

        for (Property p : properties) {
            if (p != null) {
                sb.append(p.toString()).append("\n")
                        .append("______________________________________________________\n");
            }
        }

        sb.append("\n total management Fee: ").append(String.format("%.2f", getTotalRent() * mgmFee / 100));
        return sb.toString();
    }
}


