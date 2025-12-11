package patterns.command;

public interface Command {
    void execute();
    void undo();
    String getCommandDescription();
    String getCommandType();
}
