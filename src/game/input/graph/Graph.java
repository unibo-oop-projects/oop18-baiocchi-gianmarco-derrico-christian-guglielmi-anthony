package game.input.graph;

import java.util.List;

import game.physics.Direction;
import game.utilities.Position;

/**
 * This models an implementation of a Graph.
 */
public interface Graph {

    /**Indicates if a node is present or not in the Graph.
     * @param position : position of a tile.
     * @return a boolean that indicates if a node is present in the Graph.
     */
    boolean containsNode(Position position);

    /**
     * Gets a {@link Direction} path from a source node to a destination node.
     * @param s : source node position.
     * @param t : destination node position.
     * @return a direction list that links source to destination.
     */
    List<Direction> search(Position s, Position t);

    /**
     * Adds a node to the graph.
     * @param pos : position of the node that has to be added to the Graph.
     */
    void addNode(Position pos);

    /**
     * Adds an Edge from source node to destination node.
     * @param source : position of source node.
     * @param destination : position of destination node.
     * @param dir : direction of Edge.
     */
    void addEdge(Position source, Position destination, Direction dir);

}
