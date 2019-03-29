package input;

import model.AbstractEntity;

/**
 *
 * ciao.
 *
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
