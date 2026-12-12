package fr.urn.mastersime.bean;

import fr.urn.mastersime.model.Task;
import fr.urn.mastersime.model.TaskRepository;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import java.time.LocalDate;
// Backing bean de details.xhtml ; @ViewScoped : même instance tant qu'on reste sur la page
@Named("detailedTask")
@ViewScoped
public class DetailTaskBean implements Serializable {

    private static final long serialVersionUID = 1L;

    @Inject
    private TaskRepository repository;

    private int id;
    private boolean found;

    @NotBlank(message = "The task name is required")
    @Size(max = 50, message = "The task name must not exceed 50 characters")
    @Pattern(regexp = "[^,]*", message = "The task name must not contain a comma")
    private String name;

    @NotBlank(message = "The task description is required")
    @Size(max = 500, message = "The task description must not exceed 500 characters")
    private String description;

    private Task.Status status;
    private LocalDate dueDate;
    // Appelée par f:viewAction avant l'affichage : charge la tâche dont l'id est dans l'URL
    public void onload() {
        Task task = repository.findById(id);
        if (task != null) {
            found = true;
            name = task.getName();
            description = task.getDescription();
            status = task.getStatus();
            dueDate = task.getDueDate();
        }
    }

    public String update() {
        Task updated = new Task(id, name.trim(), description.trim(), status);
        updated.setDueDate(dueDate);
        if (!repository.update(updated)) {
            addError("This task no longer exists");
            return null;
        }
        return "tasks?faces-redirect=true";
    }

    public String delete() {
        if (!repository.delete(id)) {
            addError("This task no longer exists");
            return null;
        }
        return "tasks?faces-redirect=true";
    }

    // Message d'erreur global, affiché par h:messages
    private void addError(String text) {
        FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_ERROR, text, null));
    }

    public Task.Status[] getStatuses() {
        return Task.Status.values();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public boolean isFound() {
        return found;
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
        public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }
}