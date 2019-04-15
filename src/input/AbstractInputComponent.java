package input;

import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.stream.IntStream;

import model.DynamicObject;
import physics.Direction;

/**
 * This is an Abstract Input Component's implementation.
 *  It summarizes the behavior of all Input Component, generating a new command and adding it to the command queue.
 */
public abstract class AbstractInputComponent implements InputComponent {

    private static final int QUEUE_LIMIT = 1000;

    private final Queue<Command> commandQueue;
    private final DynamicObject entity;

    /**
     * Builds a generic Input Component.
     * @param entity : entity that receives the new generated command.
     */
    public AbstractInputComponent(final DynamicObject entity) {
        this.entity = entity;
        this.commandQueue = new ArrayBlockingQueue<Command>(QUEUE_LIMIT);
    }

    /**
     * {@inheritDoc}.
     */
    @Override
    public void createCommand(final Direction direction, final double distance) {
        switch (direction) {
            case UP:
                this.commandQueue.add(() -> {
                     entity.getPhysics().getVelocity().setSpaceX(0);
                     entity.getPhysics().getVelocity().setSpaceY(-distance);
                });
                break;
            case DOWN:
                this.commandQueue.add(() -> {
                     entity.getPhysics().getVelocity().setSpaceX(0);
                     entity.getPhysics().getVelocity().setSpaceY(+distance);
                });
                break;
            case LEFT:
                this.commandQueue.add(() -> {
                     entity.getPhysics().getVelocity().setSpaceX(-distance);
                     entity.getPhysics().getVelocity().setSpaceY(0);
                });
                break;
            case RIGHT:
                this.commandQueue.add(() -> {
                     entity.getPhysics().getVelocity().setSpaceX(+distance);
                     entity.getPhysics().getVelocity().setSpaceY(0);
                });
                break;
            default:
                this.commandQueue.add(() -> {
                     entity.getPhysics().getVelocity().setSpaceX(0);
                     entity.getPhysics().getVelocity().setSpaceY(0);
                });
                break;
        }
        this.getEntity().getPhysics().getVelocity().setDirection(direction);
    }

    /**
     * Entity getter.
     * @return the entity
     */
    public DynamicObject getEntity() {
        return this.entity;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void processInput() {
        IntStream.range(0, this.commandQueue.size())
                 .mapToObj(c -> this.commandQueue.poll())
                 .forEach(command -> command.execute());
    }
}
