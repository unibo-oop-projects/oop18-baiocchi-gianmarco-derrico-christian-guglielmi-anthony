package input;

/**
 * This interface models the IaInputComponent, that manages the Enemies' input.
 */
public interface InputComponent {

    /**
     * It adds a new command to the queue.
     * @param newCommand : new action to perform.
     */
    void addCommand(Command newCommand);
}
