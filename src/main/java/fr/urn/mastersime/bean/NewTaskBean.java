package fr.urn.mastersime.bean;

import fr.urn.mastersime.model.Task;
import fr.urn.mastersime.model.TaskRepository;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import java.time.LocalDate;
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
    private LocalDate dueDate;

    // Action du bouton "Create Task" : renvoie la vue suivante
    public String create() {
        Task task = new Task();
        task.setName(name.trim());
        task.setDescription(description.trim());
        task.setStatus(status);
        task.setDueDate(dueDate);
        repository.add(task);
        return "tasks?faces-redirect=true";
    }
    // Validateur personnalisé refuse une date d'échéance déjà passée à la création
    public void validateDueDate(FacesContext context, UIComponent component, Object value) {
        if (value == null) {
            return;
        }
        LocalDate date = (LocalDate) value;
        if (date.isBefore(LocalDate.now())) {
            ((UIInput) component).setValid(false);
            FacesMessage message = new FacesMessage("The due date must not be in the past");
            context.addMessage(component.getClientId(context), message);
        }
    }

        public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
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