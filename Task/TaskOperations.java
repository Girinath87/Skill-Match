package Task;

import Exception.ClosedTaskEditException;
import Exception.InvalidTaskException;

public interface TaskOperations {
    void createTask();
    void viewTasks();
    void updateTask() throws ClosedTaskEditException, InvalidTaskException;
}