package model;

/**
 *  Interface for moving objects.
 */
public interface DynamicObject extends AliveObject {

    /**
     * Process input entity.
     */
    void processInput();

    /**
     * Sets the new x movement.
     * @param spaceX : distance to run along x
     */
    void setSpaceX(double spaceX);

    /**
     * Sets the new y movement.
     * @param spaceY : distance to run along y
     */
    void setSpaceY(double spaceY);

    /**
     * Gets the space x.
     * @return distance to run along x
     */
    double getSpaceX();

    /**
     * Gets the space y.
     * @return distance to run along y
     */
    double getSpaceY();

}
