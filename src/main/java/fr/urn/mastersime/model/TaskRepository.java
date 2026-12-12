package fr.urn.mastersime.model;
import jakarta.annotation.PreDestroy;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.faces.context.FacesContext;
import jakarta.servlet.ServletContext;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
// Bean CDI unique, partagé par tous les utilisateurs
@ApplicationScoped
public class TaskRepository {

    private static final String TASKS_FILE = "/WEB-INF/tasks.txt";
    private List<Task> tasks = new ArrayList<>();
    private int nextId = 1;
    private String filePath;
    @PostConstruct
    public void init() {
        ServletContext context = (ServletContext) FacesContext.getCurrentInstance()
                .getExternalContext().getContext();
        filePath = context.getRealPath(TASKS_FILE);
        try {
            List<String> lines = Files.readAllLines(Path.of(filePath));
            for (String line : lines) {
                Task task = parseLine(line);
                if (task != null) {
                    tasks.add(task);
                    if (task.getId() >= nextId) {
                        nextId = task.getId() + 1;
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Impossible de lire " + TASKS_FILE + " : " + e.getMessage());
        }
        System.out.println("TaskRepository : " + tasks.size() + " taches chargees");
    }

    // Appelée par le conteneur avant la destruction du bean, à l'arrêt de l'application
    @PreDestroy
    public void save() {
        List<String> lines = new ArrayList<>();
        for (Task task : tasks) {
            String description = task.getDescription().replace("\r", " ").replace("\n", " ");
            String date = "";
            if (task.getDueDate() != null) {
                date = task.getDueDate().toString();
            }
            lines.add(task.getId() + "," + task.getName() + "," + date + "," + description + "," + task.getStatus());
        }
        try {
            Files.write(Path.of(filePath), lines);
            System.out.println("TaskRepository : " + tasks.size() + " taches sauvegardees");
        } catch (IOException e) {
            System.out.println("Impossible d'ecrire " + TASKS_FILE + " : " + e.getMessage());
        }
    }

        private Task parseLine(String line) {
        line = line.trim();
        int first = line.indexOf(',');
        int second = line.indexOf(',', first + 1);
        int third = line.indexOf(',', second + 1);
        int last = line.lastIndexOf(',');
        if (first < 0 || second < 0 || third < 0 || last <= third) {
            return null;
        }
        try {
            int id = Integer.parseInt(line.substring(0, first));
            String name = line.substring(first + 1, second);
            String date = line.substring(second + 1, third);
            String description = line.substring(third + 1, last);
            Task.Status status = Task.Status.valueOf(line.substring(last + 1).trim());
            Task task = new Task(id, name, description, status);
            if (!date.isEmpty()) {
                task.setDueDate(LocalDate.parse(date));
            }
            return task;
                } catch (IllegalArgumentException e) {
            return null;
        } catch (DateTimeParseException e) {
            return null;
        }
    }
    public void add(Task task) {
        task.setId(nextId);
        nextId++;
        tasks.add(task);
    }


    
    public Task findById(int id) {
        for (Task task : tasks) {
            if (task.getId() == id) {
                return task;
            }
        }
        return null;
    }

    public List<Task> findByStatus(Task.Status status) {
        List<Task> result = new ArrayList<>();
        for (Task task : tasks) {
            if (task.getStatus() == status) {
                result.add(task);
            }
        }
        return result;
    }

    public boolean update(Task updated) {
        Task task = findById(updated.getId());
        if (task == null) {
            return false;
        }
        task.setName(updated.getName());
        task.setDescription(updated.getDescription());
        task.setStatus(updated.getStatus());
        task.setDueDate(updated.getDueDate());
        return true;
    }

    public boolean delete(int id) {
        Task task = findById(id);
        if (task == null) {
            return false;
        }
        tasks.remove(task);
        return true;
    }
}