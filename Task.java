public class Task {
    private String title;
    private boolean completed;

    public Task(String title) {
        this.title = title;
    }

    public void complete() {
        completed = true;
    }

    public boolean isCompleted() {
        return completed;
    }

    public String getTitle() {
        return title;
    }
}
