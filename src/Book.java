import java.time.LocalDate;

public class Book {
    private Integer id;
    private String title;
    private Author author;
    private Boolean available;
    private LocalDate createdAt;
    private LocalDate updatedAt;

    public Book(Integer id, String title, Author author) {
        this.setId(id);
        this.setTitle(title);
        this.setAuthor(author);
        this.setAvailable(true);
        this.setCreatedAt(LocalDate.now());
        this.setUpdatedAt(LocalDate.now());
    }

    public String showInfo() {
        return "ID: " + this.getId() +
        "\nTitulo: " + this.getTitle() +
        "\nAuthor: " + this.getAuthor().getName() +
        "\nDisponivel: " + this.getAvailable();
    }

    public Integer getId() {
        return this.id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Author getAuthor() {
        return author;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }

    public Boolean getAvailable() {
        return available;
    }

    public void setAvailable(Boolean available) {
        this.available = available;
    }

    public LocalDate getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDate createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDate getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDate updatedAt) {
        this.updatedAt = updatedAt;
    }
}
