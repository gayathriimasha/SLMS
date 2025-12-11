package patterns.command;

import java.util.ArrayList;
import java.util.List;

public class CommandHistory {
    
    private List<Command> commandHistory;
    private int maxHistorySize = 50;  // Keep last 50 commands
    
    public CommandHistory() {
        this.commandHistory = new ArrayList<>();
    }
    
    // Execute and log command
    public void executeCommand(Command command) {
        command.execute();
        addToHistory(command);
    }
    
    // Add command to history
    private void addToHistory(Command command) {
        commandHistory.add(command);
        
        // Keep only last 50 commands
        if (commandHistory.size() > maxHistorySize) {
            commandHistory.remove(0);
        }
    }
    
    // Undo last command
    public void undoLastCommand() {
        if (commandHistory.isEmpty()) {
            System.out.println("✗ No commands to undo!");
            return;
        }
        
        Command lastCommand = commandHistory.get(commandHistory.size() - 1);
        lastCommand.undo();
        commandHistory.remove(commandHistory.size() - 1);
    }
    
    // Get command history
    public List<Command> getCommandHistory() {
        return new ArrayList<>(commandHistory);
    }
    
    // Display command history
    public void displayHistory() {
        if (commandHistory.isEmpty()) {
            System.out.println("No command history available.");
            return;
        }
        
        System.out.println("\n========== COMMAND HISTORY ==========");
        for (int i = 0; i < commandHistory.size(); i++) {
            Command cmd = commandHistory.get(i);
            System.out.println((i + 1) + ". [" + cmd.getCommandType() + "] " + 
                             cmd.getCommandDescription());
        }
        System.out.println("====================================\n");
    }
    
    // Clear history
    public void clearHistory() {
        commandHistory.clear();
        System.out.println("✓ Command history cleared!");
    }
    
    // Get history size
    public int getHistorySize() {
        return commandHistory.size();
    }
}
