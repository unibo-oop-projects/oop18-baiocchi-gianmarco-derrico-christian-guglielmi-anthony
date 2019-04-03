package model;

import java.awt.geom.Rectangle2D;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.stream.Collectors;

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
    private static final int UPPER_BOUND = FrameSizeUtils.getEdgeLength() - SpriteSheet.SPRITE_SIZE_IN_GAME;
    private static final int LOWER_BOUND = 0 + SpriteSheet.SPRITE_SIZE_IN_GAME;
    private final Queue<Command> commandQueue;
    private Position previousPos;
    private Direction direction;
    private double spaceX;
    private double spaceY;

    /**
     * Creates AbstractEntity.
     * @param position : initial entity position.
     * @param solid : a boolean value that says if entity is solid or not.
     * @param breakable : a boolean value that says if entity is breakable or not.
     */
    public AbstractEntity(final Position position, final boolean solid, final boolean breakable) {
        super(solid, breakable, position);
        this.direction = Direction.STOP;
        this.commandQueue = new LinkedList<>();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Rectangle2D.Double getBounds() {
        // TODO Auto-generated method stub
        return null;
    }

    /**
     * to be added Dynamic Obj.
     * @param nValue : new value for spaceX.
     */
    public void setSpaceX(final double nValue) {
        this.spaceX = nValue;
    }

    /**
     * to be added to Dynamic Obj!!!!
     * @param spaceY : new value for spaceY.
     */
    public void setSpaceY(final double spaceY) {
        this.spaceY = spaceY;
    }

    /**
     * to be added to DynamicObj!!!!
     * @return spaceX.
     */
    public double getSpaceX() {
        return this.spaceX;
    }

    /**
     * to be added DynamicObj interface!!!!!
     * @return spaceY.
     */
    public double getSpaceY() {
        return this.spaceY;
    }

    private Pair<Double, Double> getDeltas(final Pair<Double, Double> velocity, final double time) {
        double deltaX = velocity.getFirst() * time;
        double deltaY = velocity.getSecond() * time;
        if (this.previousPos.getX() + deltaX >= UPPER_BOUND) {
            deltaX = UPPER_BOUND - previousPos.getX();
        } else if (this.previousPos.getX() + deltaX <= LOWER_BOUND) {
            deltaX = LOWER_BOUND - previousPos.getX();
        }
        if (this.previousPos.getY() + deltaY >= UPPER_BOUND) {
            deltaY = UPPER_BOUND - this.previousPos.getY();
        } else if (this.previousPos.getY() + deltaY <= LOWER_BOUND) {
            deltaY = LOWER_BOUND - this.previousPos.getY();
        }
        return new Pair<>(deltaX, deltaY);
    }

    /**
     * {@inheritDoc}.
     */
    @Override
    public void processInput() {
        if (!this.commandQueue.isEmpty()) {
            this.commandQueue.poll().execute();
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void move(final long elapsedTime) {
        this.previousPos = super.getPosition();
        final double time = elapsedTime * MILLISECONDS_TO_SECONDS;
        double velX = 0;
        double velY = 0;
        if (elapsedTime > 0) {
            velX = this.getSpaceX() / (elapsedTime * GameEngineImpl.FPS);
            velY = this.getSpaceY() / (elapsedTime * GameEngineImpl.FPS);
        }
        final Pair<Double, Double> deltas = this.getDeltas(new Pair<>(velX, velY), time);
        super.getPosition().setX(this.previousPos.getX() + deltas.getFirst());
        super.getPosition().setY(this.previousPos.getY() + deltas.getSecond());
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
    public void addCommand(final Command cmd) {
        this.commandQueue.add(cmd);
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
