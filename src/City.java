import java.util.Objects;

// -------------------------------------------------------------------------
/**
 * City class that creates implement th city name and the coordinates for each
 * city
 * 
 * @author groot
 * @version Oct 7, 2025
 */
public class City implements Comparable<City> {
    private String name;
    private int x;
    private int y;

    // ----------------------------------------------------------
    /**
     * Create a new City object with name
     * 
     * @param name
     *            city name
     */
    public City(String name) {
        this.name = name;
    }


    // ----------------------------------------------------------
    /**
     * Create a new City object with coordinates and name
     * 
     * @param name
     *            city name
     * @param x
     *            x-coord
     * @param y
     *            y-coord
     */
    public City(String name, int x, int y) {
        this.name = name;
        this.x = x;
        this.y = y;
    }


    // ----------------------------------------------------------
    /**
     * Create a new City object with just coords
     * 
     * @param x
     *            x-coord
     * @param y
     *            y-coord
     */
    public City(int x, int y) {
        this.x = x;
        this.y = y;
    }


    // ----------------------------------------------------------
    /**
     * returns city name
     * 
     * @return name
     */
    public String getName() {
        return name;
    }


    // ----------------------------------------------------------
    /**
     * returns x-coord
     * 
     * @return X-coord
     */
    public int getX() {
        return x;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        City other = (City)obj;
        return Objects.equals(name, other.name) && x == other.x && y == other.y;
    }


    // ----------------------------------------------------------
    /**
     * returns y-coord
     * 
     * @return Y-coord
     */
    public int getY() {
        return y;
    }


    @Override
    public int compareTo(City otherCity) {
        return this.name.compareTo(otherCity.name);
    }


    // ----------------------------------------------------------
    /**
     * COmpares two city objects based
     * 
     * @param otherCity
     *            city being compared
     * @return true if x-coord & y-coord are same; false otherwise
     */
    public boolean compareXY(City otherCity) {
        return this.getX() == otherCity.getX() && this.getY() == otherCity
            .getY();
    }


    @Override
    public String toString() {
        return name + " (" + x + ", " + y + ")";
    }

}
