package fr.urn.mastersime.bean;

import fr.urn.mastersime.model.Task;
import fr.urn.mastersime.model.TaskRepository;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

// Backing bean de form.xhtml : reçoit la saisie puis crée la tâche
@Named("newTask")
@RequestScoped
public class NewTaskBean {

    @Inject
    private TaskRepository repository;

    // Contraintes Bean Validation, vérifiées par Faces avant d'appeler create()
    @NotBlank(message = "The task name is required")
    @Size(max = 50, message = "The task name must not exceed 50 characters")
    @Pattern(regexp = "[^,]*", message = "The task name must not contain a comma")
    private String name;

    @NotBlank(message = "The task description is required")
    @Size(max = 500, message = "The task description must not exceed 500 characters")
    private String description;

    private Task.Status status = Task.Status.TODO;

    // Action du bouton "Create Task" : renvoie la vue suivante
    public String create() {
        Task task = new Task();
        task.setName(name.trim());
        task.setDescription(description.trim());
        task.setStatus(status);
        repository.add(task);
        return "tasks?faces-redirect=true";
    }

    public Task.Status[] getStatuses() {
        return Task.Status.values();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Task.Status getStatus() {
        return status;
    }

    public void setStatus(Task.Status status) {
        this.status = status;
    }
}