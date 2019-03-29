package input;

import model.AbstractEntity;
import physics.Direction;

/**
 * This is an Abstract Input Component's implementation.
 *  It summarizes the behavior of all Input Component, generating a new command and adding it to the command queue.
 */
public abstract class AbstractInputComponent implements InputComponent {

    private final AbstractEntity en;

    /**
     * Builds a generic Input Component.
     * @param e : entity that receives the new generated command.
     */
    public AbstractInputComponent(final AbstractEntity e) {
        this.en = e;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void addCommand(final Command newCommand) {
        en.getCommandQueue().add(newCommand);
    }

    /**
     * {@inheritDoc}.
     */
    @Override
    public void createCommand(final Direction direction, final double distance) {
        switch (direction) {
            case UP:
                this.en.getCommandQueue().add(() -> {
                    en.setSpaceX(0);
                    en.setSpaceY(-distance);
                });
            case DOWN:
                this.en.getCommandQueue().add(() -> {
                    en.setSpaceX(0);
                    en.setSpaceY(distance);
                });
            case LEFT:
                this.en.getCommandQueue().add(() -> {
                    en.setSpaceX(-distance);
                    en.setSpaceY(0);
                });
            case RIGHT:
                this.en.getCommandQueue().add(() -> {
                    en.setSpaceX(+distance);
                    en.setSpaceY(0);
                });
            default:
                this.en.getCommandQueue().add(() -> {
                    en.setSpaceX(0);
                    en.setSpaceY(0);
                });
        }
    }

}
