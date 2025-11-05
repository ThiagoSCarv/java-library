import java.time.LocalDate;

public class Loan {
    private Integer id;
    private Book book;
    private String client;
    private LocalDate createdAt;
    private LocalDate closedAt;

    public Loan(Integer id, Book book, String client) {
        this.setId(id);
        this.setBook(book);
        this.setClientName(client);
        this.setCreatedAt(LocalDate.now());
        this.setClosedAt(null);
    }

    public String showLoan() {
        return "Id: " + this.getId()+ "\n" +
                "Livro: " + this.getBook().getTitle() + "\n" +
                "Usuário: " + this.getClientName()+ "\n" +
                "Data de emprestimo: " + this.getCreatedAt()+ "\n" +
                "Data de devolução: " + this.closedAt;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public String getClientName() {
        return client;
    }

    public void setClientName(String client) {
        this.client = client;
    }

    public LocalDate getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDate createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDate getClosedAt() {
        return closedAt;
    }

    public void setClosedAt(LocalDate closedAt) {
        this.closedAt = closedAt;
    }
}
