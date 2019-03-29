package input;

import model.AbstractEntity;

/**
 * This is an Abstract Input Component's implementation.
 *  It summarizes the behavior of all Input Component, generating a new command and adding it to the command queue.
 */
public class AbstractInputComponent implements InputComponent {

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

}
