package input;

import model.AbstractEntity;
import physics.Direction;

/**
 * This is an Abstract Input Component's implementation.
 *  It summarizes the behavior of all Input Component, generating a new command and adding it to the command queue.
 */
public abstract class AbstractInputComponent implements InputComponent {

    private final AbstractEntity entity;

    /**
     * Builds a generic Input Component.
     * @param entity : entity that receives the new generated command.
     */
    public AbstractInputComponent(final AbstractEntity entity) {
        this.entity = entity;
    }

    /**
     * {@inheritDoc}.
     */
    @Override
    public void createCommand(final Direction direction, final double distance) {
        switch (direction) {
            case UP:
                this.entity.addCommand(() -> {
                     entity.setSpaceX(0);
                     entity.setSpaceY(-distance);
                });
                break;
            case DOWN:
                this.entity.addCommand(() -> {
                     entity.setSpaceX(0);
                     entity.setSpaceY(+distance);
                });
                break;
            case LEFT:
                this.entity.addCommand(() -> {
                     entity.setSpaceX(-distance);
                     entity.setSpaceY(0);
                });
                break;
            case RIGHT:
                this.entity.addCommand(() -> {
                     entity.setSpaceX(+distance);
                     entity.setSpaceY(0);
                });
                break;
            default:
                this.entity.addCommand(() -> {
                     entity.setSpaceX(0);
                     entity.setSpaceY(0);
                });
                break;
        }
        this.getEntity().setDirection(direction);
    }

    /**
     * Entity getter.
     * @return the entity
     */
    public AbstractEntity getEntity() {
        return this.entity;
    }
}
