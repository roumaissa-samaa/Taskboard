package fr.urn.mastersime.bean;

import fr.urn.mastersime.model.Task;
import fr.urn.mastersime.model.TaskRepository;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.util.List;

// Backing bean de tasks.xhtml, accessible en EL sous le nom "taskList"
@Named("taskList")
@RequestScoped
public class TaskListBean {

    @Inject
    private TaskRepository repository;

    private List<Task> todoTasks;
    private List<Task> doingTasks;
    private List<Task> doneTasks;

    // Appelée après l'injection du repository : les listes sont calculées une fois par requête
    @PostConstruct
    public void init() {
        todoTasks = repository.findByStatus(Task.Status.TODO);
        doingTasks = repository.findByStatus(Task.Status.DOING);
        doneTasks = repository.findByStatus(Task.Status.DONE);
    }

    public List<Task> getTodoTasks() {
        return todoTasks;
    }

    public List<Task> getDoingTasks() {
        return doingTasks;
    }

    public List<Task> getDoneTasks() {
        return doneTasks;
    }
}