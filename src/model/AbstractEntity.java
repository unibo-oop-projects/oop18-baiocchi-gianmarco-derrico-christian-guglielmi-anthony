package model;

import java.awt.geom.Rectangle2D;
import java.util.Collections;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import game.engine.GameEngineImpl;
import graphics.SpriteSheet;
import input.Command;
import physics.Direction;
import utilities.FrameSizeUtils;
import utilities.Pair;
import utilities.Position;

/**
 * This class is an abstract implementation of {@link DynamicObject}.
 * It defines a generic dynamic game entity.
 */
public abstract class AbstractEntity extends AbstractGameObject implements DynamicObject {

    private static final double MILLISECONDS_TO_SECONDS = 0.001;
    private static final int UPPER_BOUND = FrameSizeUtils.getEdgeLength() - (2 * SpriteSheet.SPRITE_SIZE_IN_GAME);
    private static final int LOWER_BOUND = 0 + SpriteSheet.SPRITE_SIZE_IN_GAME;
//    private static final int UPPER_BOUND = FrameSizeUtils.getEdgeLength() - (0 * SpriteSheet.SPRITE_SIZE_IN_GAME);
//    private static final int LOWER_BOUND = 0 + SpriteSheet.SPRITE_SIZE_IN_GAME;
    private final Queue<Command> commandQueue;
//    private Position previousPos;
    private Direction direction;
    private double spaceX;
    private double spaceY;
    private final World world;

    /**
     * Creates AbstractEntity.
     * @param position : initial entity position.
     * @param solid : a boolean value that says if entity is solid or not.
     * @param breakable : a boolean value that says if entity is breakable or not.
     * @param world : the reference to the world.
     */
    public AbstractEntity(final Position position, final boolean solid, final boolean breakable, final World world) {
        super(solid, breakable, position);
        this.direction = Direction.STOP;
        this.commandQueue = new ArrayBlockingQueue<Command>(1000);
        this.world = world;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public abstract Rectangle2D getBounds();

    /**
     * {@inheritDoc}
     */
    @Override
    public void setSpaceX(final double nValue) {
        this.spaceX = nValue;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void setSpaceY(final double spaceY) {
        this.spaceY = spaceY;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public double getSpaceX() {
        return this.spaceX;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public double getSpaceY() {
        return this.spaceY;
    }

    private Pair<Double, Double> getDeltas(final Pair<Double, Double> velocity, final double time) {
        final double deltaX = (velocity.getFirst() / GameEngineImpl.FPS) * time;
        final double deltaY = (velocity.getSecond() / GameEngineImpl.FPS) * time;
//        if (this.previousPos.getX() + deltaX >= UPPER_BOUND) {
//            deltaX = UPPER_BOUND - previousPos.getX();
//        } else if (this.previousPos.getX() + deltaX <= LOWER_BOUND) {
//            deltaX = LOWER_BOUND - previousPos.getX();
//        }
//        if (this.previousPos.getY() + deltaY >= UPPER_BOUND) {
//            deltaY = UPPER_BOUND - this.previousPos.getY();
//        } else if (this.previousPos.getY() + deltaY <= LOWER_BOUND) {
//            deltaY = LOWER_BOUND - this.previousPos.getY();
//        }
        return new Pair<>(deltaX, deltaY);
    }

    /**
     * {@inheritDoc}.
     */
    @Override
    public void processInput() {
        IntStream.range(0, this.commandQueue.size())
                 .mapToObj(c -> this.commandQueue.poll())
                 .forEach(command -> command.execute());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void move(final long elapsedTime) {
        //this.previousPos = super.getPosition();
        //final Position previousPos = super.getPosition();
        final double time = elapsedTime * MILLISECONDS_TO_SECONDS;
        double velX = 0;
        double velY = 0;
        if (time > 0) {
            velX = spaceX / time;
            velY = spaceY / time;
        }
        final Pair<Double, Double> deltas = this.getDeltas(new Pair<>(velX, velY), time);
        super.getPosition().setX(super.getPosition().getX() + deltas.getFirst());
        super.getPosition().setY(super.getPosition().getY() + deltas.getSecond());
    }

    /**
     * Direction getter.
     * @return current direction
     */
    public Direction getDirection() {
        return this.direction;
    }

    /**
     * TO BE MODIFIED.
     * @param cmd : command to be added to command queue.
     */
    @Override
    public void addCommand(final Command cmd) {
        this.commandQueue.add(cmd);
    }

    /**
     * Gets the world.
     * @return world that contains {@code AbstractEntity}
     */
    public World getWorld() {
        return this.world;
    }

    /**
     * Gets command queue.
     * @return command queue.
     */
    public List<Command> getCommandQueue() {
        return Collections.unmodifiableList(this.commandQueue.stream().collect(Collectors.toList()));
    }

    /**
     * Direction setter.
     * @param way to set
     */
    public void setDirection(final Direction way) {
        this.direction = way;
    }

}
