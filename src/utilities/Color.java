package utilities;

/**
 * This defines the possible colors of a node during a Graph visit.
 *
 */
public enum Color {

    /**
     * White color indicates the node is not visited yet.
     */
    WHITE,
    /**
     * Grey color indicates the visit is started but not completed.
     */
    GREY,
    /**
     * Black color indicates the node has been visited yet.
     */
    BLACK;

}
